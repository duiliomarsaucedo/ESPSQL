package semantic;

import generated.SqlEspParser;
import generated.SqlEspParser.*;
import generated.SqlEspParserBaseVisitor;
import org.antlr.v4.runtime.tree.TerminalNode;

import java.util.ArrayList;
import java.util.List;

/**
 * Traducción dirigida por sintaxis: ESPSQL -> SQL estándar (texto plano).
 *
 * Cada regla de la gramática devuelve el fragmento SQL equivalente y las
 * reglas superiores lo componen (acciones semánticas). NO hay optimización
 * ni generación de código de bajo nivel: el resultado es solo texto.
 *
 * Decisiones:
 *  - Cada sentencia termina en ';' y va en su propio renglón.
 *  - Cadenas: se emiten con comillas simples ('...'), que es lo estándar
 *    (las comillas dobles son identificadores en SQL ANSI). Las comillas
 *    simples internas se duplican.
 *  - DIFERENTE ('!=' o '<>') se emite como '<>' (forma ANSI).
 *  - Tipos: TEXTO -> VARCHAR(255) (VARCHAR sin longitud no es válido en la
 *    mayoría de motores), CARACTER -> CHAR(1), DINERO -> DECIMAL(19,4),
 *    DOBLE -> DOUBLE PRECISION, MEDIANO -> INT, LARGO -> TEXT,
 *    UUID -> CHAR(36), BINARIO -> BLOB, DATETIME -> TIMESTAMP.
 *  - CLAVE_EXTRANJERA se traduce literalmente a FOREIGN KEY en la columna
 *    (la gramática no tiene REFERENCES, así que no se puede completar).
 *  - Literales hexadecimales (0x1A) se dejan tal cual.
 *  - MOSTRAR TABLA x -> consulta a INFORMATION_SCHEMA.COLUMNS, que es la
 *    forma estándar de listar las columnas de una tabla (DESCRIBE no es SQL
 *    estándar, es de MySQL/Oracle).
 */
public class TraductorSQL extends SqlEspParserBaseVisitor<String> {

    public String traducir(ProgramaContext programa) {
        return visitPrograma(programa);
    }

    @Override
    public String visitPrograma(ProgramaContext ctx) {
        List<String> sentencias = new ArrayList<>();
        for (SentenciaContext s : ctx.sentencia()) {
            sentencias.add(visit(s) + ";");
        }
        return String.join("\n", sentencias);
    }

    @Override
    public String visitSentencia(SentenciaContext ctx) {
        return visit(ctx.getChild(0));
    }

    // ---------------- SELECT ----------------

    @Override
    public String visitSeleccion(SeleccionContext ctx) {
        StringBuilder sb = new StringBuilder("SELECT ");
        if (ctx.DISTINTO() != null) {
            sb.append("DISTINCT ");
        }
        sb.append(visit(ctx.listaCampos()));
        sb.append("\nFROM ").append(visit(ctx.tabla()));
        for (UnionesContext u : ctx.uniones()) {
            sb.append("\n").append(visit(u));
        }
        if (ctx.dondeClause() != null) {
            sb.append("\n").append(visit(ctx.dondeClause()));
        }
        if (ctx.agruparClause() != null) {
            sb.append("\n").append(visit(ctx.agruparClause()));
        }
        if (ctx.ordenarClause() != null) {
            sb.append("\n").append(visit(ctx.ordenarClause()));
        }
        if (ctx.limitarClause() != null) {
            sb.append("\n").append(visit(ctx.limitarClause()));
        }
        return sb.toString();
    }

    @Override
    public String visitListaCampos(ListaCamposContext ctx) {
        List<String> r = new ArrayList<>();
        for (CampoContext c : ctx.campo()) {
            r.add(visit(c));
        }
        return String.join(", ", r);
    }

    @Override
    public String visitCampo(CampoContext ctx) {
        if (ctx.MULTIPLICAR() != null) {
            return "*";
        }
        if (ctx.funcionAgregacion() != null) {
            return visit(ctx.funcionAgregacion());
        }
        String s = ctx.IDENTIFICADOR(0).getText();
        if (ctx.COMO_ALIAS() != null) {
            s += " AS " + ctx.IDENTIFICADOR(1).getText();
        }
        return s;
    }

    @Override
    public String visitFuncionAgregacion(FuncionAgregacionContext ctx) {
        String f;
        switch (ctx.getStart().getType()) {
            case SqlEspParser.SUMA: f = "SUM"; break;
            case SqlEspParser.CONTAR: f = "COUNT"; break;
            case SqlEspParser.PROMEDIO: f = "AVG"; break;
            case SqlEspParser.MINIMO: f = "MIN"; break;
            case SqlEspParser.MAXIMO: f = "MAX"; break;
            case SqlEspParser.CONCA: f = "CONCAT"; break;
            case SqlEspParser.LONGITUD: f = "LENGTH"; break;
            case SqlEspParser.SUPERIOR: f = "UPPER"; break;
            case SqlEspParser.INFERIOR: f = "LOWER"; break;
            case SqlEspParser.REDONDEAR: f = "ROUND"; break;
            default: f = "ABS";
        }
        return f + "(" + ctx.IDENTIFICADOR().getText() + ")";
    }

    @Override
    public String visitTabla(TablaContext ctx) {
        String s = ctx.IDENTIFICADOR(0).getText();
        if (ctx.COMO_ALIAS() != null) {
            s += " AS " + ctx.IDENTIFICADOR(1).getText();
        }
        return s;
    }

    @Override
    public String visitUniones(UnionesContext ctx) {
        String tipo;
        switch (ctx.getStart().getType()) {
            case SqlEspParser.UNIR_INTERNO: tipo = "INNER JOIN"; break;
            case SqlEspParser.UNIR_IZQUIERDA: tipo = "LEFT JOIN"; break;
            case SqlEspParser.UNIR_DERECHA: tipo = "RIGHT JOIN"; break;
            case SqlEspParser.UNIR_EXTERNO: tipo = "FULL JOIN"; break;
            case SqlEspParser.UNIR_CRUZADO: tipo = "CROSS JOIN"; break;
            default: tipo = "JOIN";
        }
        String s = tipo + " " + visit(ctx.tabla());
        if (ctx.ES() != null) {
            s += " ON " + ctx.IDENTIFICADOR(0).getText() + " = " + ctx.IDENTIFICADOR(1).getText();
        }
        return s;
    }

    // ---------------- Condiciones ----------------

    @Override
    public String visitDondeClause(DondeClauseContext ctx) {
        return "WHERE " + visit(ctx.condicion());
    }

    @Override
    public String visitCondicion(CondicionContext ctx) {
        return visit(ctx.condicionOr());
    }

    @Override
    public String visitCondicionOr(CondicionOrContext ctx) {
        List<String> r = new ArrayList<>();
        for (CondicionAndContext c : ctx.condicionAnd()) {
            r.add(visit(c));
        }
        return String.join(" OR ", r);
    }

    @Override
    public String visitCondicionAnd(CondicionAndContext ctx) {
        List<String> r = new ArrayList<>();
        for (CondicionSimpleContext c : ctx.condicionSimple()) {
            r.add(visit(c));
        }
        return String.join(" AND ", r);
    }

    @Override
    public String visitCondicionSimple(CondicionSimpleContext ctx) {
        return (ctx.NO() != null ? "NOT " : "") + visit(ctx.condicionBase());
    }

    @Override
    public String visitCondicionBase(CondicionBaseContext ctx) {
        if (ctx.condicion() != null) {
            return "(" + visit(ctx.condicion()) + ")";
        }
        String col = ctx.IDENTIFICADOR().getText();
        if (ctx.ENTRE() != null) {
            return col + " BETWEEN " + visit(ctx.valor(0)) + " AND " + visit(ctx.valor(1));
        }
        if (ctx.EN() != null) {
            return col + " IN (" + visit(ctx.listaValores()) + ")";
        }
        if (ctx.COMO() != null) {
            TerminalNode lit = ctx.STRING() != null ? ctx.STRING() : ctx.STRING_SIMPLE();
            return col + " LIKE " + literalCadena(lit.getText());
        }
        if (ctx.ES() != null) {
            return col + (ctx.NO() != null ? " IS NOT NULL" : " IS NULL");
        }
        return col + " " + visit(ctx.operador()) + " " + visit(ctx.valor(0));
    }

    @Override
    public String visitOperador(OperadorContext ctx) {
        return ctx.getStart().getType() == SqlEspParser.DIFERENTE ? "<>" : ctx.getText();
    }

    @Override
    public String visitValor(ValorContext ctx) {
        return literal(ctx.getStart().getType(), ctx.getText());
    }

    @Override
    public String visitListaValores(ListaValoresContext ctx) {
        List<String> r = new ArrayList<>();
        for (ValorContext v : ctx.valor()) {
            r.add(visit(v));
        }
        return String.join(", ", r);
    }

    private static String literal(int tipo, String texto) {
        switch (tipo) {
            case SqlEspParser.STRING:
            case SqlEspParser.STRING_SIMPLE:
                return literalCadena(texto);
            case SqlEspParser.NULO: return "NULL";
            case SqlEspParser.VERDADERO: return "TRUE";
            case SqlEspParser.FALSO: return "FALSE";
            default: return texto; // numero, hex o identificador (columna)
        }
    }

    /** "abc" / 'abc' (con escapes \" y \') -> 'abc' estandar. */
    private static String literalCadena(String crudo) {
        String interno = crudo.substring(1, crudo.length() - 1);
        StringBuilder sb = new StringBuilder("'");
        for (int i = 0; i < interno.length(); i++) {
            char c = interno.charAt(i);
            if (c == '\\' && i + 1 < interno.length()
                    && (interno.charAt(i + 1) == '"' || interno.charAt(i + 1) == '\'')) {
                c = interno.charAt(++i);
            }
            sb.append(c == '\'' ? "''" : String.valueOf(c));
        }
        return sb.append("'").toString();
    }

    // ---------------- GROUP / ORDER / LIMIT ----------------

    @Override
    public String visitAgruparClause(AgruparClauseContext ctx) {
        String s = "GROUP BY " + visit(ctx.listaAgrupacion());
        if (ctx.TENER() != null) {
            s += "\nHAVING " + visit(ctx.condicion());
        }
        return s;
    }

    @Override
    public String visitListaAgrupacion(ListaAgrupacionContext ctx) {
        List<String> r = new ArrayList<>();
        for (TerminalNode id : ctx.IDENTIFICADOR()) {
            r.add(id.getText());
        }
        return String.join(", ", r);
    }

    @Override
    public String visitOrdenarClause(OrdenarClauseContext ctx) {
        List<String> r = new ArrayList<>();
        for (OrdenamientoContext o : ctx.listaOrdenamiento().ordenamiento()) {
            r.add(visit(o));
        }
        return "ORDER BY " + String.join(", ", r);
    }

    @Override
    public String visitOrdenamiento(OrdenamientoContext ctx) {
        String s = ctx.IDENTIFICADOR().getText();
        if (ctx.ASCENDENTE() != null) {
            s += " ASC";
        } else if (ctx.DESCENDENTE() != null) {
            s += " DESC";
        }
        return s;
    }

    @Override
    public String visitLimitarClause(LimitarClauseContext ctx) {
        String s = "LIMIT " + ctx.NUMERO(0).getText();
        if (ctx.SALTAR() != null) {
            s += " OFFSET " + ctx.NUMERO(1).getText();
        }
        return s;
    }

    // ---------------- INSERT / UPDATE / DELETE ----------------

    @Override
    public String visitInsercion(InsercionContext ctx) {
        // En INSERT no se emite el alias de la tabla (no es valido en ANSI).
        StringBuilder sb = new StringBuilder("INSERT INTO ").append(ctx.tabla().IDENTIFICADOR(0).getText());
        if (ctx.listaColumnas() != null) {
            List<String> cols = new ArrayList<>();
            for (TerminalNode id : ctx.listaColumnas().IDENTIFICADOR()) {
                cols.add(id.getText());
            }
            sb.append(" (").append(String.join(", ", cols)).append(")");
        }
        List<String> filas = new ArrayList<>();
        for (ListaValoresIndividualesContext f : ctx.listaValoresInsert().listaValoresIndividuales()) {
            List<String> vs = new ArrayList<>();
            for (ValorInsertContext v : f.valorInsert()) {
                vs.add(literal(v.getStart().getType(), v.getText()));
            }
            filas.add("(" + String.join(", ", vs) + ")");
        }
        return sb.append("\nVALUES ").append(String.join(", ", filas)).toString();
    }

    @Override
    public String visitActualizacion(ActualizacionContext ctx) {
        List<String> asig = new ArrayList<>();
        for (AsignacionContext a : ctx.listaAsignaciones().asignacion()) {
            asig.add(a.IDENTIFICADOR().getText() + " = " + visit(a.valor()));
        }
        String s = "UPDATE " + visit(ctx.tabla()) + "\nSET " + String.join(", ", asig);
        if (ctx.dondeClause() != null) {
            s += "\n" + visit(ctx.dondeClause());
        }
        return s;
    }

    @Override
    public String visitEliminacion(EliminacionContext ctx) {
        String s = "DELETE FROM " + visit(ctx.tabla());
        if (ctx.dondeClause() != null) {
            s += "\n" + visit(ctx.dondeClause());
        }
        return s;
    }

    // ---------------- CREATE TABLE ----------------

    @Override
    public String visitCreacion(CreacionContext ctx) {
        List<String> cols = new ArrayList<>();
        for (DefinicionColumnaContext d : ctx.listaColumnasDefinicion().definicionColumna()) {
            StringBuilder c = new StringBuilder("    ").append(d.IDENTIFICADOR().getText())
                    .append(" ").append(tipoSql(d.tipoData().getStart().getType()));
            for (RestriccionesCampoContext r : d.restriccionesCampo()) {
                c.append(" ").append(restriccionSql(r.getStart().getType()));
            }
            cols.add(c.toString());
        }
        return "CREATE TABLE " + ctx.tabla().IDENTIFICADOR(0).getText()
                + " (\n" + String.join(",\n", cols) + "\n)";
    }

    private static String tipoSql(int t) {
        switch (t) {
            case SqlEspParser.ENTERO: case SqlEspParser.MEDIANO: return "INT";
            case SqlEspParser.GRANDE: return "BIGINT";
            case SqlEspParser.PEQUENO: return "SMALLINT";
            case SqlEspParser.DECIMAL: return "DECIMAL";
            case SqlEspParser.FLOTANTE: return "FLOAT";
            case SqlEspParser.DOBLE: return "DOUBLE PRECISION";
            case SqlEspParser.DINERO: return "DECIMAL(19,4)";
            case SqlEspParser.TEXTO: return "VARCHAR(255)";
            case SqlEspParser.CARACTER: return "CHAR(1)";
            case SqlEspParser.LARGO: return "TEXT";
            case SqlEspParser.FECHA: return "DATE";
            case SqlEspParser.HORA: return "TIME";
            case SqlEspParser.MARCA_TIEMPO: case SqlEspParser.DATETIME: return "TIMESTAMP";
            case SqlEspParser.BOOLEANO: return "BOOLEAN";
            case SqlEspParser.JSON: return "JSON";
            case SqlEspParser.UUID: return "CHAR(36)";
            default: return "BLOB";
        }
    }

    private static String restriccionSql(int t) {
        switch (t) {
            case SqlEspParser.NO: return "NOT NULL";
            case SqlEspParser.UNICO: return "UNIQUE";
            case SqlEspParser.CLAVE_PRIMARIA: return "PRIMARY KEY";
            default: return "FOREIGN KEY";
        }
    }

    // ---------------- MOSTRAR ----------------

    @Override
    public String visitMostrarStmt(MostrarStmtContext ctx) {
        String nombre = ctx.tabla().IDENTIFICADOR(0).getText();
        return "SELECT column_name, data_type, is_nullable\n"
                + "FROM information_schema.columns\n"
                + "WHERE table_name = '" + nombre + "'";
    }
}
