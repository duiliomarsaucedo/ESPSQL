package semantic;

import generated.SqlEspParser;
import generated.SqlEspParser.*;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.tree.TerminalNode;
import semantic.CompatibilidadTipos.Literal;
import semantic.TablaSimbolos.Columna;
import semantic.TablaSimbolos.Tabla;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Analizador semántico de ESPSQL.
 *
 * Recorre el árbol de análisis (que ya es sintácticamente válido) en UNA
 * sola pasada y ACUMULA todos los errores semánticos independientes que
 * encuentra, sin detenerse en el primero. Si un error impide validar algo
 * derivado (p. ej. una tabla inexistente impide validar sus columnas), esas
 * validaciones derivadas se omiten para no inventar falsos positivos, pero
 * se sigue revisando el resto de la sentencia.
 *
 * Las sentencias se procesan EN ORDEN: un CREAR TABLA registra su tabla en el
 * catálogo de trabajo y las sentencias posteriores del mismo programa ya la
 * ven. El catálogo semilla recibido nunca se modifica (se trabaja en copia).
 *
 * Verificaciones: tabla inexistente / duplicada, columna inexistente /
 * duplicada / ambigua (JOIN), incompatibilidad de tipos (ver
 * CompatibilidadTipos), número de valores de INSERTAR, NULO en columna NO
 * NULO, más de una clave primaria, y SUMA/PROMEDIO sobre columnas no
 * numéricas.
 */
public class AnalizadorSemantico {

    private final TablaSimbolos catalogo;
    private final List<SemanticErrorInfo> errores = new ArrayList<>();

    /** @param semilla catálogo base; se copia, no se modifica. */
    public AnalizadorSemantico(TablaSimbolos semilla) {
        this.catalogo = semilla.copiar();
    }

    /** Catálogo de trabajo (semilla más las tablas creadas por el programa). */
    public TablaSimbolos getCatalogo() {
        return catalogo;
    }

    public List<SemanticErrorInfo> analizar(ProgramaContext programa) {
        for (SentenciaContext s : programa.sentencia()) {
            if (s.seleccion() != null) {
                seleccion(s.seleccion());
            } else if (s.insercion() != null) {
                insercion(s.insercion());
            } else if (s.actualizacion() != null) {
                actualizacion(s.actualizacion());
            } else if (s.eliminacion() != null) {
                eliminacion(s.eliminacion());
            } else if (s.creacion() != null) {
                creacion(s.creacion());
            } else if (s.mostrarStmt() != null) {
                tablaExiste(s.mostrarStmt().tabla());
            }
        }
        return errores;
    }

    // ------------------------------------------------------------------
    // Alcance (tablas visibles en una sentencia)
    // ------------------------------------------------------------------

    private static class Alcance {
        final List<Tabla> tablas = new ArrayList<>();
        boolean hayTablaFaltante = false;
        final Set<String> aliasesSelect = new HashSet<>();
    }

    private void agregarAlAlcance(Alcance alcance, TablaContext t) {
        Tabla tabla = tablaExiste(t);
        if (tabla == null) {
            alcance.hayTablaFaltante = true;
        } else {
            alcance.tablas.add(tabla);
        }
    }

    /** Verifica que la tabla exista; devuelve su definición o null (con error). */
    private Tabla tablaExiste(TablaContext t) {
        TerminalNode id = t.IDENTIFICADOR(0);
        Tabla tabla = catalogo.obtenerTabla(id.getText());
        if (tabla == null) {
            error(id.getSymbol(), "ERROR: la tabla '" + id.getText() + "' no existe.");
        }
        return tabla;
    }

    /**
     * Resuelve una columna dentro del alcance. Devuelve null si no se pudo
     * (con error reportado cuando corresponde).
     */
    private Columna resolver(Token tok, Alcance alcance) {
        String nombre = tok.getText();
        List<Tabla> con = new ArrayList<>();
        for (Tabla t : alcance.tablas) {
            if (t.getColumna(nombre) != null) {
                con.add(t);
            }
        }
        if (con.size() == 1) {
            return con.get(0).getColumna(nombre);
        }
        if (con.size() > 1) {
            error(tok, "ERROR: la columna '" + nombre + "' es ambigua (existe en las tablas "
                    + nombresTablas(con) + ").");
            return con.get(0).getColumna(nombre);
        }
        // 0 coincidencias
        if (alcance.aliasesSelect.contains(nombre.toLowerCase(Locale.ROOT)) || alcance.hayTablaFaltante) {
            return null; // alias de la lista de campos, o tabla ya reportada como inexistente
        }
        if (alcance.tablas.size() == 1) {
            error(tok, "ERROR: la columna '" + nombre + "' no existe en la tabla '"
                    + alcance.tablas.get(0).nombre + "'.");
        } else {
            error(tok, "ERROR: la columna '" + nombre + "' no existe en ninguna de las tablas "
                    + nombresTablas(alcance.tablas) + ".");
        }
        return null;
    }

    private static String nombresTablas(List<Tabla> ts) {
        List<String> n = new ArrayList<>();
        for (Tabla t : ts) {
            n.add("'" + t.nombre + "'");
        }
        return String.join(", ", n);
    }

    // ------------------------------------------------------------------
    // SELECCIONAR
    // ------------------------------------------------------------------

    private void seleccion(SeleccionContext ctx) {
        Alcance alcance = new Alcance();
        agregarAlAlcance(alcance, ctx.tabla());
        for (UnionesContext u : ctx.uniones()) {
            agregarAlAlcance(alcance, u.tabla());
        }

        // Alias de la lista de campos (se pueden usar en ORDENAR POR / TENER).
        for (CampoContext c : ctx.listaCampos().campo()) {
            if (c.COMO_ALIAS() != null) {
                alcance.aliasesSelect.add(c.IDENTIFICADOR(1).getText().toLowerCase(Locale.ROOT));
            }
        }

        // Condiciones de JOIN: a = b
        for (UnionesContext u : ctx.uniones()) {
            if (u.ES() != null) {
                Columna a = resolver(u.IDENTIFICADOR(0).getSymbol(), alcance);
                Columna b = resolver(u.IDENTIFICADOR(1).getSymbol(), alcance);
                if (a != null && b != null && !CompatibilidadTipos.compatibles(a.tipo, b.tipo)) {
                    error(u.IDENTIFICADOR(1).getSymbol(), tipoIncompatible(a));
                }
            }
        }

        for (CampoContext c : ctx.listaCampos().campo()) {
            if (c.funcionAgregacion() != null) {
                FuncionAgregacionContext f = c.funcionAgregacion();
                Columna col = resolver(f.IDENTIFICADOR().getSymbol(), alcance);
                int tf = f.getStart().getType();
                if (col != null && (tf == SqlEspParser.SUMA || tf == SqlEspParser.PROMEDIO)
                        && CompatibilidadTipos.categoria(col.tipo) != CompatibilidadTipos.Categoria.NUMERICO) {
                    error(f.IDENTIFICADOR().getSymbol(), "ERROR: tipo de dato incompatible en la columna '"
                            + col.nombre + "' (se esperaba un tipo numerico).");
                }
            } else if (c.MULTIPLICAR() == null) {
                resolver(c.IDENTIFICADOR(0).getSymbol(), alcance);
            }
        }

        if (ctx.dondeClause() != null) {
            condicion(ctx.dondeClause().condicion(), alcance);
        }
        if (ctx.agruparClause() != null) {
            for (TerminalNode id : ctx.agruparClause().listaAgrupacion().IDENTIFICADOR()) {
                resolver(id.getSymbol(), alcance);
            }
            if (ctx.agruparClause().condicion() != null) {
                condicion(ctx.agruparClause().condicion(), alcance);
            }
        }
        if (ctx.ordenarClause() != null) {
            for (OrdenamientoContext o : ctx.ordenarClause().listaOrdenamiento().ordenamiento()) {
                resolver(o.IDENTIFICADOR().getSymbol(), alcance);
            }
        }
    }

    // ------------------------------------------------------------------
    // Condiciones
    // ------------------------------------------------------------------

    private void condicion(CondicionContext ctx, Alcance alcance) {
        for (CondicionAndContext and : ctx.condicionOr().condicionAnd()) {
            for (CondicionSimpleContext simple : and.condicionSimple()) {
                base(simple.condicionBase(), alcance);
            }
        }
    }

    private void base(CondicionBaseContext ctx, Alcance alcance) {
        if (ctx.condicion() != null) { // ( condicion )
            condicion(ctx.condicion(), alcance);
            return;
        }
        Columna col = resolver(ctx.IDENTIFICADOR().getSymbol(), alcance);

        if (ctx.COMO() != null) { // LIKE: solo sobre texto
            if (col != null && CompatibilidadTipos.categoria(col.tipo) != CompatibilidadTipos.Categoria.TEXTO) {
                error(ctx.IDENTIFICADOR().getSymbol(), "ERROR: tipo de dato incompatible en la columna '"
                        + col.nombre + "' (se esperaba TEXTO).");
            }
            return;
        }
        if (ctx.ES() != null) { // IS [NOT] NULL: sin tipos que verificar
            return;
        }
        List<ValorContext> valores = new ArrayList<>(ctx.valor());
        if (ctx.listaValores() != null) {
            valores.addAll(ctx.listaValores().valor());
        }
        for (ValorContext v : valores) {
            valorContraColumna(col, v, alcance);
        }
    }

    private void valorContraColumna(Columna col, ValorContext v, Alcance alcance) {
        if (v.IDENTIFICADOR() != null) {
            Columna otra = resolver(v.IDENTIFICADOR().getSymbol(), alcance);
            if (col != null && otra != null && !CompatibilidadTipos.compatibles(col.tipo, otra.tipo)) {
                error(v.getStart(), tipoIncompatible(col));
            }
            return;
        }
        if (col != null && !CompatibilidadTipos.compatible(col.tipo, literalDe(v.getStart().getType()))) {
            error(v.getStart(), tipoIncompatible(col));
        }
    }

    private static Literal literalDe(int tokenType) {
        switch (tokenType) {
            case SqlEspParser.NUMERO:
            case SqlEspParser.NUMERO_HEX:
                return Literal.NUMERICO;
            case SqlEspParser.STRING:
            case SqlEspParser.STRING_SIMPLE:
                return Literal.TEXTO;
            case SqlEspParser.VERDADERO:
            case SqlEspParser.FALSO:
                return Literal.BOOLEANO;
            default:
                return Literal.NULO;
        }
    }

    private static String tipoIncompatible(Columna col) {
        return "ERROR: tipo de dato incompatible en la columna '" + col.nombre
                + "' (se esperaba " + col.tipo + ").";
    }

    private void verificarNulo(Columna col, Token valorTok) {
        if (col != null && valorTok.getType() == SqlEspParser.NULO && !col.admiteNulo()) {
            error(valorTok, "ERROR: la columna '" + col.nombre + "' no admite valores nulos.");
        }
    }

    // ------------------------------------------------------------------
    // INSERTAR / ACTUALIZAR / ELIMINAR
    // ------------------------------------------------------------------

    private void insercion(InsercionContext ctx) {
        Tabla tabla = tablaExiste(ctx.tabla());
        List<Columna> destino = new ArrayList<>(); // null = columna no resuelta
        int esperadas;

        if (ctx.listaColumnas() != null) {
            Set<String> vistas = new LinkedHashSet<>();
            for (TerminalNode id : ctx.listaColumnas().IDENTIFICADOR()) {
                String n = id.getText();
                Columna c = null;
                if (tabla != null) {
                    c = tabla.getColumna(n);
                    if (c == null) {
                        error(id.getSymbol(), "ERROR: la columna '" + n + "' no existe en la tabla '"
                                + tabla.nombre + "'.");
                    }
                }
                if (!vistas.add(n.toLowerCase(Locale.ROOT))) {
                    error(id.getSymbol(), "ERROR: la columna '" + n
                            + "' esta duplicada en la lista de columnas de INSERTAR.");
                }
                destino.add(c);
            }
            esperadas = destino.size();
        } else {
            if (tabla == null) {
                return; // sin tabla no se puede validar el numero ni los tipos
            }
            destino.addAll(tabla.getColumnas());
            esperadas = destino.size();
        }

        for (ListaValoresIndividualesContext fila : ctx.listaValoresInsert().listaValoresIndividuales()) {
            List<ValorInsertContext> vals = fila.valorInsert();
            if (vals.size() != esperadas) {
                // Sin lista de columnas se compara contra el total de la tabla;
                // con lista, contra las columnas indicadas.
                if (tabla != null) {
                    int total = ctx.listaColumnas() != null ? esperadas : tabla.getColumnas().size();
                    error(fila.getStart(), "ERROR: el numero de valores (" + vals.size()
                            + ") no coincide con el numero de columnas (" + total + ") de la tabla '"
                            + tabla.nombre + "'.");
                } else {
                    error(fila.getStart(), "ERROR: el numero de valores (" + vals.size()
                            + ") no coincide con el numero de columnas (" + esperadas + ") indicadas.");
                }
                continue;
            }
            for (int i = 0; i < vals.size(); i++) {
                Columna c = destino.get(i);
                Token vt = vals.get(i).getStart();
                if (c != null && !CompatibilidadTipos.compatible(c.tipo, literalDe(vt.getType()))) {
                    error(vt, tipoIncompatible(c));
                }
                verificarNulo(c, vt);
            }
        }
    }

    private void actualizacion(ActualizacionContext ctx) {
        Alcance alcance = new Alcance();
        agregarAlAlcance(alcance, ctx.tabla());
        for (AsignacionContext a : ctx.listaAsignaciones().asignacion()) {
            Columna c = resolver(a.IDENTIFICADOR().getSymbol(), alcance);
            valorContraColumna(c, a.valor(), alcance);
            verificarNulo(c, a.valor().getStart());
        }
        if (ctx.dondeClause() != null) {
            condicion(ctx.dondeClause().condicion(), alcance);
        }
    }

    private void eliminacion(EliminacionContext ctx) {
        Alcance alcance = new Alcance();
        agregarAlAlcance(alcance, ctx.tabla());
        if (ctx.dondeClause() != null) {
            condicion(ctx.dondeClause().condicion(), alcance);
        }
    }

    // ------------------------------------------------------------------
    // CREAR TABLA
    // ------------------------------------------------------------------

    private void creacion(CreacionContext ctx) {
        TerminalNode idTabla = ctx.tabla().IDENTIFICADOR(0);
        String nombreTabla = idTabla.getText();
        boolean duplicada = catalogo.existeTabla(nombreTabla);
        if (duplicada) {
            error(idTabla.getSymbol(), "ERROR: la tabla '" + nombreTabla + "' ya existe.");
        }

        List<Columna> columnas = new ArrayList<>();
        Set<String> vistas = new HashSet<>();
        int clavesPrimarias = 0;
        for (DefinicionColumnaContext d : ctx.listaColumnasDefinicion().definicionColumna()) {
            String n = d.IDENTIFICADOR().getText();
            if (!vistas.add(n.toLowerCase(Locale.ROOT))) {
                error(d.IDENTIFICADOR().getSymbol(), "ERROR: la columna '" + n
                        + "' esta duplicada en la definicion de la tabla '" + nombreTabla + "'.");
                continue; // se conserva la primera definicion
            }
            String tipo = SqlEspParser.VOCABULARY.getSymbolicName(d.tipoData().getStart().getType());
            Set<String> restr = new LinkedHashSet<>();
            for (RestriccionesCampoContext r : d.restriccionesCampo()) {
                switch (r.getStart().getType()) {
                    case SqlEspParser.NO: restr.add("NO_NULO"); break;
                    case SqlEspParser.UNICO: restr.add("UNICO"); break;
                    case SqlEspParser.CLAVE_PRIMARIA:
                        restr.add("CLAVE_PRIMARIA");
                        clavesPrimarias++;
                        break;
                    default: restr.add("CLAVE_EXTRANJERA");
                }
            }
            columnas.add(new Columna(n, tipo, restr));
        }
        if (clavesPrimarias > 1) {
            error(idTabla.getSymbol(), "ERROR: la tabla '" + nombreTabla
                    + "' define mas de una clave primaria.");
        }
        if (!duplicada) {
            catalogo.registrarTabla(nombreTabla, columnas);
        }
    }

    // ------------------------------------------------------------------

    private void error(Token tok, String descripcion) {
        errores.add(new SemanticErrorInfo(tok.getLine(), tok.getCharPositionInLine() + 1, descripcion));
    }
}
