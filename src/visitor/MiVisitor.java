package visitor;

import generated.SqlEspParser;
import generated.SqlEspParserBaseVisitor;

import java.util.ArrayList;
import java.util.List;

/**
 * MiVisitor.java
 *
 * Construye una representación sintáctica personalizada del árbol
 * evitando la redundancia visual de Trees.toStringTree().
 */
public class MiVisitor extends SqlEspParserBaseVisitor<MiVisitor.NodoSintactico> {

    /**
     * Nodo simple del árbol sintáctico personalizado.
     */
    public static class NodoSintactico {
        private final String etiqueta;
        private final List<NodoSintactico> hijos = new ArrayList<>();

        public NodoSintactico(String etiqueta) {
            this.etiqueta = etiqueta;
        }

        public NodoSintactico agregar(NodoSintactico hijo) {
            if (hijo != null) {
                hijos.add(hijo);
            }
            return this;
        }

        public String getEtiqueta() {
            return etiqueta;
        }

        public List<NodoSintactico> getHijos() {
            return hijos;
        }
    }

    public String construirArbol(SqlEspParser.ProgramaContext contexto) {
        NodoSintactico raiz = visitPrograma(contexto);
        return renderizar(raiz);
    }

    @Override
    public NodoSintactico visitPrograma(SqlEspParser.ProgramaContext ctx) {
        NodoSintactico raiz = nodo("PROGRAMA");
        for (SqlEspParser.SentenciaContext sentencia : ctx.sentencia()) {
            raiz.agregar(visit(sentencia));
        }
        return raiz;
    }

    @Override
    public NodoSintactico visitSentencia(SqlEspParser.SentenciaContext ctx) {
        return visit(ctx.getChild(0));
    }

    @Override
    public NodoSintactico visitSeleccion(SqlEspParser.SeleccionContext ctx) {
        NodoSintactico consulta = nodo("CONSULTA");
        NodoSintactico seleccion = nodo("SELECCION");
        consulta.agregar(seleccion);

        seleccion.agregar(visit(ctx.listaCampos()));
        seleccion.agregar(visit(ctx.tabla()));

        for (SqlEspParser.UnionesContext union : ctx.uniones()) {
            seleccion.agregar(visit(union));
        }

        if (ctx.dondeClause() != null) {
            seleccion.agregar(visit(ctx.dondeClause()));
        }
        if (ctx.agruparClause() != null) {
            seleccion.agregar(visit(ctx.agruparClause()));
        }
        if (ctx.ordenarClause() != null) {
            seleccion.agregar(visit(ctx.ordenarClause()));
        }
        if (ctx.limitarClause() != null) {
            seleccion.agregar(visit(ctx.limitarClause()));
        }

        return consulta;
    }

    @Override
    public NodoSintactico visitListaCampos(SqlEspParser.ListaCamposContext ctx) {
        NodoSintactico campos = nodo("CAMPOS");
        for (SqlEspParser.CampoContext campo : ctx.campo()) {
            campos.agregar(visit(campo));
        }
        return campos;
    }

    @Override
    public NodoSintactico visitCampo(SqlEspParser.CampoContext ctx) {
        if (ctx.MULTIPLICAR() != null) {
            return nodo("CAMPOS").agregar(hoja("*"));
        }
        if (ctx.funcionAgregacion() != null) {
            return visit(ctx.funcionAgregacion());
        }

        NodoSintactico campo = nodo("CAMPO");
        if (!ctx.IDENTIFICADOR().isEmpty()) {
            campo.agregar(hoja(ctx.IDENTIFICADOR(0).getText()));
        }
        if (ctx.COMO_ALIAS() != null && ctx.IDENTIFICADOR().size() > 1) {
            NodoSintactico alias = nodo("ALIAS");
            alias.agregar(hoja(ctx.IDENTIFICADOR(1).getText()));
            campo.agregar(alias);
        }
        return campo;
    }

    @Override
    public NodoSintactico visitFuncionAgregacion(SqlEspParser.FuncionAgregacionContext ctx) {
        NodoSintactico funcion = nodo("FUNCION_AGREGACION");
        funcion.agregar(hoja(ctx.getChild(0).getText().toUpperCase()));
        funcion.agregar(hoja(ctx.IDENTIFICADOR().getText()));
        return funcion;
    }

    @Override
    public NodoSintactico visitTabla(SqlEspParser.TablaContext ctx) {
        NodoSintactico tabla = nodo("TABLA");
        if (!ctx.IDENTIFICADOR().isEmpty()) {
            tabla.agregar(hoja(ctx.IDENTIFICADOR(0).getText()));
        }
        if (ctx.COMO_ALIAS() != null && ctx.IDENTIFICADOR().size() > 1) {
            NodoSintactico alias = nodo("ALIAS");
            alias.agregar(hoja(ctx.IDENTIFICADOR(1).getText()));
            tabla.agregar(alias);
        }
        return tabla;
    }

    @Override
    public NodoSintactico visitUniones(SqlEspParser.UnionesContext ctx) {
        NodoSintactico union = nodo("UNION");
        union.agregar(hoja(ctx.getChild(0).getText().toUpperCase()));
        union.agregar(visit(ctx.tabla()));
        if (ctx.ES() != null && ctx.IDENTIFICADOR().size() == 2) {
            NodoSintactico condicion = nodo("CONDICION_JOIN");
            condicion.agregar(hoja(ctx.IDENTIFICADOR(0).getText()));
            condicion.agregar(hoja("="));
            condicion.agregar(hoja(ctx.IDENTIFICADOR(1).getText()));
            union.agregar(condicion);
        }
        return union;
    }

    @Override
    public NodoSintactico visitDondeClause(SqlEspParser.DondeClauseContext ctx) {
        NodoSintactico donde = nodo("DONDE");
        donde.agregar(visit(ctx.condicion()));
        return donde;
    }

    @Override
    public NodoSintactico visitCondicion(SqlEspParser.CondicionContext ctx) {
        NodoSintactico condicion = nodo("CONDICION");
        condicion.agregar(visit(ctx.condicionOr()));
        return condicion;
    }

    @Override
    public NodoSintactico visitCondicionOr(SqlEspParser.CondicionOrContext ctx) {
        if (ctx.condicionAnd().size() == 1) {
            return visit(ctx.condicionAnd(0));
        }

        NodoSintactico or = nodo("O");
        for (SqlEspParser.CondicionAndContext condicionAnd : ctx.condicionAnd()) {
            or.agregar(visit(condicionAnd));
        }
        return or;
    }

    @Override
    public NodoSintactico visitCondicionAnd(SqlEspParser.CondicionAndContext ctx) {
        if (ctx.condicionSimple().size() == 1) {
            return visit(ctx.condicionSimple(0));
        }

        NodoSintactico and = nodo("Y");
        for (SqlEspParser.CondicionSimpleContext condicionSimple : ctx.condicionSimple()) {
            and.agregar(visit(condicionSimple));
        }
        return and;
    }

    @Override
    public NodoSintactico visitCondicionSimple(SqlEspParser.CondicionSimpleContext ctx) {
        if (ctx.NO() != null) {
            NodoSintactico no = nodo("NO");
            no.agregar(visit(ctx.condicionBase()));
            return no;
        }
        return visit(ctx.condicionBase());
    }

    @Override
    public NodoSintactico visitCondicionBase(SqlEspParser.CondicionBaseContext ctx) {
        if (ctx.operador() != null) {
            NodoSintactico condicion = nodo("CONDICION");
            condicion.agregar(nodo("CAMPO").agregar(hoja(ctx.IDENTIFICADOR().getText())));
            condicion.agregar(visit(ctx.operador()));
            condicion.agregar(visit(ctx.valor(0)));
            return condicion;
        }

        if (ctx.ENTRE() != null) {
            NodoSintactico condicion = nodo("CONDICION_ENTRE");
            condicion.agregar(nodo("CAMPO").agregar(hoja(ctx.IDENTIFICADOR().getText())));
            NodoSintactico rango = nodo("RANGO");
            rango.agregar(visit(ctx.valor(0)));
            rango.agregar(visit(ctx.valor(1)));
            condicion.agregar(rango);
            return condicion;
        }

        if (ctx.EN() != null) {
            NodoSintactico condicion = nodo("CONDICION_EN");
            condicion.agregar(nodo("CAMPO").agregar(hoja(ctx.IDENTIFICADOR().getText())));
            condicion.agregar(visit(ctx.listaValores()));
            return condicion;
        }

        if (ctx.COMO() != null) {
            NodoSintactico condicion = nodo("CONDICION_COMO");
            condicion.agregar(nodo("CAMPO").agregar(hoja(ctx.IDENTIFICADOR().getText())));
            // FIX: la regla ahora acepta STRING (comillas dobles) o STRING_SIMPLE
            // (comillas simples); antes solo se leía ctx.STRING(), que devolvía
            // null y lanzaba NullPointerException si el patrón venía entre comillas simples.
            String patron = ctx.STRING() != null ? ctx.STRING().getText() : ctx.STRING_SIMPLE().getText();
            condicion.agregar(hoja(patron));
            return condicion;
        }

        if (ctx.ES() != null && ctx.NULO() != null && ctx.NO() == null) {
            NodoSintactico condicion = nodo("CONDICION_ES_NULO");
            condicion.agregar(nodo("CAMPO").agregar(hoja(ctx.IDENTIFICADOR().getText())));
            condicion.agregar(hoja("NULO"));
            return condicion;
        }

        if (ctx.NO() != null && ctx.ES() != null && ctx.NULO() != null) {
            NodoSintactico condicion = nodo("CONDICION_NO_ES_NULO");
            condicion.agregar(nodo("CAMPO").agregar(hoja(ctx.IDENTIFICADOR().getText())));
            condicion.agregar(hoja("NO ES NULO"));
            return condicion;
        }

        if (ctx.PARIZQ() != null) {
            NodoSintactico grupo = nodo("AGRUPACION");
            grupo.agregar(visit(ctx.condicion()));
            return grupo;
        }

        return nodo("CONDICION_INCOMPLETA");
    }

    @Override
    public NodoSintactico visitOperador(SqlEspParser.OperadorContext ctx) {
        NodoSintactico operador = nodo("OPERADOR");
        operador.agregar(hoja(ctx.getText()));
        return operador;
    }

    @Override
    public NodoSintactico visitValor(SqlEspParser.ValorContext ctx) {
        NodoSintactico valor = nodo("VALOR");
        valor.agregar(hoja(ctx.getText()));
        return valor;
    }

    @Override
    public NodoSintactico visitListaValores(SqlEspParser.ListaValoresContext ctx) {
        NodoSintactico valores = nodo("VALORES");
        for (SqlEspParser.ValorContext valor : ctx.valor()) {
            valores.agregar(visit(valor));
        }
        return valores;
    }

    @Override
    public NodoSintactico visitAgruparClause(SqlEspParser.AgruparClauseContext ctx) {
        NodoSintactico agrupar = nodo("AGRUPAR");
        agrupar.agregar(visit(ctx.listaAgrupacion()));
        if (ctx.condicion() != null) {
            agrupar.agregar(visit(ctx.condicion()));
        }
        return agrupar;
    }

    @Override
    public NodoSintactico visitListaAgrupacion(SqlEspParser.ListaAgrupacionContext ctx) {
        NodoSintactico grupo = nodo("AGRUPACION");
        for (var identificador : ctx.IDENTIFICADOR()) {
            grupo.agregar(hoja(identificador.getText()));
        }
        return grupo;
    }

    @Override
    public NodoSintactico visitOrdenarClause(SqlEspParser.OrdenarClauseContext ctx) {
        NodoSintactico ordenar = nodo("ORDENAR");
        ordenar.agregar(visit(ctx.listaOrdenamiento()));
        return ordenar;
    }

    @Override
    public NodoSintactico visitListaOrdenamiento(SqlEspParser.ListaOrdenamientoContext ctx) {
        NodoSintactico lista = nodo("ORDENAMIENTO");
        for (SqlEspParser.OrdenamientoContext ordenamiento : ctx.ordenamiento()) {
            lista.agregar(visit(ordenamiento));
        }
        return lista;
    }

    @Override
    public NodoSintactico visitOrdenamiento(SqlEspParser.OrdenamientoContext ctx) {
        NodoSintactico ordenamiento = nodo("CAMPO_ORDENADO");
        ordenamiento.agregar(hoja(ctx.IDENTIFICADOR().getText()));
        if (ctx.ASCENDENTE() != null) {
            ordenamiento.agregar(hoja("ASCENDENTE"));
        }
        if (ctx.DESCENDENTE() != null) {
            ordenamiento.agregar(hoja("DESCENDENTE"));
        }
        return ordenamiento;
    }

    @Override
    public NodoSintactico visitLimitarClause(SqlEspParser.LimitarClauseContext ctx) {
        NodoSintactico limitar = nodo("LIMITAR");
        limitar.agregar(hoja(ctx.NUMERO(0).getText()));
        if (ctx.NUMERO().size() > 1) {
            NodoSintactico salto = nodo("SALTAR");
            salto.agregar(hoja(ctx.NUMERO(1).getText()));
            limitar.agregar(salto);
        }
        return limitar;
    }

    @Override
    public NodoSintactico visitInsercion(SqlEspParser.InsercionContext ctx) {
        NodoSintactico insercion = nodo("INSERCION");
        insercion.agregar(visit(ctx.tabla()));
        if (ctx.listaColumnas() != null) {
            insercion.agregar(visit(ctx.listaColumnas()));
        }
        insercion.agregar(visit(ctx.listaValoresInsert()));
        return insercion;
    }

    @Override
    public NodoSintactico visitListaColumnas(SqlEspParser.ListaColumnasContext ctx) {
        NodoSintactico columnas = nodo("COLUMNAS");
        for (var identificador : ctx.IDENTIFICADOR()) {
            columnas.agregar(hoja(identificador.getText()));
        }
        return columnas;
    }

    @Override
    public NodoSintactico visitListaValoresInsert(SqlEspParser.ListaValoresInsertContext ctx) {
        NodoSintactico valores = nodo("VALORES_INSERTAR");
        for (SqlEspParser.ListaValoresIndividualesContext grupo : ctx.listaValoresIndividuales()) {
            valores.agregar(visit(grupo));
        }
        return valores;
    }

    @Override
    public NodoSintactico visitListaValoresIndividuales(SqlEspParser.ListaValoresIndividualesContext ctx) {
        NodoSintactico lista = nodo("LISTA_VALORES");
        for (SqlEspParser.ValorInsertContext valorInsert : ctx.valorInsert()) {
            lista.agregar(visit(valorInsert));
        }
        return lista;
    }

    @Override
    public NodoSintactico visitValorInsert(SqlEspParser.ValorInsertContext ctx) {
        return nodo("VALOR").agregar(hoja(ctx.getText()));
    }

    @Override
    public NodoSintactico visitActualizacion(SqlEspParser.ActualizacionContext ctx) {
        NodoSintactico actualizacion = nodo("ACTUALIZACION");
        actualizacion.agregar(visit(ctx.tabla()));
        actualizacion.agregar(visit(ctx.listaAsignaciones()));
        if (ctx.dondeClause() != null) {
            actualizacion.agregar(visit(ctx.dondeClause()));
        }
        return actualizacion;
    }

    @Override
    public NodoSintactico visitListaAsignaciones(SqlEspParser.ListaAsignacionesContext ctx) {
        NodoSintactico asignaciones = nodo("ASIGNACIONES");
        for (SqlEspParser.AsignacionContext asignacion : ctx.asignacion()) {
            asignaciones.agregar(visit(asignacion));
        }
        return asignaciones;
    }

    @Override
    public NodoSintactico visitAsignacion(SqlEspParser.AsignacionContext ctx) {
        NodoSintactico asignacion = nodo("ASIGNACION");
        asignacion.agregar(hoja(ctx.IDENTIFICADOR().getText()));
        asignacion.agregar(visit(ctx.valor()));
        return asignacion;
    }

    @Override
    public NodoSintactico visitEliminacion(SqlEspParser.EliminacionContext ctx) {
        NodoSintactico eliminacion = nodo("ELIMINACION");
        eliminacion.agregar(visit(ctx.tabla()));
        if (ctx.dondeClause() != null) {
            eliminacion.agregar(visit(ctx.dondeClause()));
        }
        return eliminacion;
    }

    @Override
    public NodoSintactico visitCreacion(SqlEspParser.CreacionContext ctx) {
        NodoSintactico creacion = nodo("CREACION_TABLA");
        creacion.agregar(visit(ctx.tabla()));
        creacion.agregar(visit(ctx.listaColumnasDefinicion()));
        return creacion;
    }

    @Override
    public NodoSintactico visitListaColumnasDefinicion(SqlEspParser.ListaColumnasDefinicionContext ctx) {
        NodoSintactico columnas = nodo("DEFINICION_COLUMNAS");
        for (SqlEspParser.DefinicionColumnaContext definicion : ctx.definicionColumna()) {
            columnas.agregar(visit(definicion));
        }
        return columnas;
    }

    @Override
    public NodoSintactico visitDefinicionColumna(SqlEspParser.DefinicionColumnaContext ctx) {
        NodoSintactico columna = nodo("COLUMNA");
        columna.agregar(hoja(ctx.IDENTIFICADOR().getText()));
        columna.agregar(visit(ctx.tipoData()));
        for (SqlEspParser.RestriccionesCampoContext restriccion : ctx.restriccionesCampo()) {
            columna.agregar(visit(restriccion));
        }
        return columna;
    }

    @Override
    public NodoSintactico visitTipoData(SqlEspParser.TipoDataContext ctx) {
        return nodo("TIPO_DATO").agregar(hoja(ctx.getText()));
    }

    @Override
    public NodoSintactico visitRestriccionesCampo(SqlEspParser.RestriccionesCampoContext ctx) {
        return nodo("RESTRICCION").agregar(hoja(ctx.getText().toUpperCase()));
    }

    @Override
    public NodoSintactico visitMostrarStmt(SqlEspParser.MostrarStmtContext ctx) {
        NodoSintactico mostrar = nodo("MOSTRAR");
        for (int i = 0; i < ctx.getChildCount(); i++) {
            String texto = ctx.getChild(i).getText();
            if (!"mostrar".equalsIgnoreCase(texto) && !"tablas".equalsIgnoreCase(texto)) {
                mostrar.agregar(hoja(texto));
            }
        }
        return mostrar;
    }

    public String renderizar(NodoSintactico raiz) {
        if (raiz == null) {
            return "(árbol vacío)";
        }

        StringBuilder sb = new StringBuilder();
        renderizarNodo(raiz, sb, "", true, true);
        return sb.toString();
    }

    private void renderizarNodo(NodoSintactico nodo, StringBuilder sb, String prefijo, boolean ultimo, boolean raiz) {
        if (raiz) {
            sb.append(nodo.getEtiqueta()).append(System.lineSeparator());
        } else {
            sb.append(prefijo)
              .append(ultimo ? "└── " : "├── ")
              .append(nodo.getEtiqueta())
              .append(System.lineSeparator());
        }

        String siguientePrefijo = raiz ? "" : prefijo + (ultimo ? "    " : "│   ");
        for (int i = 0; i < nodo.getHijos().size(); i++) {
            renderizarNodo(nodo.getHijos().get(i), sb, siguientePrefijo, i == nodo.getHijos().size() - 1, false);
        }
    }

    private NodoSintactico nodo(String etiqueta) {
        return new NodoSintactico(etiqueta);
    }

    private NodoSintactico hoja(String texto) {
        return new NodoSintactico(texto);
    }
}