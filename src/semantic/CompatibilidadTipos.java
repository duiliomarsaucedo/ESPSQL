package semantic;

/**
 * Tabla de compatibilidad de tipos del analizador semántico.
 *
 * Cada tipo declarado (ENTERO, TEXTO, ...) pertenece a una CATEGORIA, y cada
 * literal del lenguaje pertenece a una categoría de literal. La regla:
 *
 * <pre>
 *  Tipo de la columna \ Literal | NUMERICO | TEXTO | BOOLEANO | NULO
 *  -----------------------------+----------+-------+----------+------
 *  NUMERICO (ENTERO, GRANDE,    |    si    |  no   |    no    |  si
 *   PEQUENO, MEDIANO, DECIMAL,  |          |       |          |
 *   FLOTANTE, DOBLE, DINERO)    |          |       |          |
 *  TEXTO (TEXTO, CARACTER,      |    no    |  si   |    no    |  si
 *   LARGO)                      |          |       |          |
 *  BOOLEANO                     |    no    |  no   |    si    |  si
 *  FECHA (FECHA, HORA,          |    no    |  si   |    no    |  si
 *   MARCA_TIEMPO, DATETIME)     |          |       |          |
 *  OTRO (JSON, UUID)            |    no    |  si   |    no    |  si
 *  OTRO (BINARIO)               |    si    |  si   |    no    |  si
 * </pre>
 *
 * Literales: NUMERO y NUMERO_HEX son NUMERICO; STRING y STRING_SIMPLE son
 * TEXTO; VERDADERO y FALSO son BOOLEANO (solo compatibles con BOOLEANO);
 * NULO es compatible con todo. Las fechas y los UUID/JSON se escriben como
 * cadenas, por eso aceptan literales TEXTO.
 *
 * Entre dos columnas son comparables las de la misma categoría, y además
 * FECHA/OTRO con TEXTO.
 */
public final class CompatibilidadTipos {

    private CompatibilidadTipos() {}

    public enum Categoria { NUMERICO, TEXTO, BOOLEANO, FECHA, OTRO }

    public enum Literal { NUMERICO, TEXTO, BOOLEANO, NULO }

    public static Categoria categoria(String tipo) {
        switch (tipo) {
            case "ENTERO": case "GRANDE": case "PEQUENO": case "MEDIANO":
            case "DECIMAL": case "FLOTANTE": case "DOBLE": case "DINERO":
                return Categoria.NUMERICO;
            case "TEXTO": case "CARACTER": case "LARGO":
                return Categoria.TEXTO;
            case "BOOLEANO":
                return Categoria.BOOLEANO;
            case "FECHA": case "HORA": case "MARCA_TIEMPO": case "DATETIME":
                return Categoria.FECHA;
            default:
                return Categoria.OTRO;
        }
    }

    public static boolean tipoValido(String tipo) {
        switch (tipo) {
            case "ENTERO": case "GRANDE": case "PEQUENO": case "MEDIANO":
            case "DECIMAL": case "FLOTANTE": case "DOBLE": case "DINERO":
            case "TEXTO": case "CARACTER": case "LARGO":
            case "FECHA": case "HORA": case "MARCA_TIEMPO": case "DATETIME":
            case "BOOLEANO": case "JSON": case "UUID": case "BINARIO":
                return true;
            default:
                return false;
        }
    }

    /** ¿Se puede usar un literal de esa clase con una columna del tipo dado? */
    public static boolean compatible(String tipoColumna, Literal literal) {
        if (literal == Literal.NULO) {
            return true;
        }
        switch (categoria(tipoColumna)) {
            case NUMERICO: return literal == Literal.NUMERICO;
            case TEXTO:
            case FECHA:    return literal == Literal.TEXTO;
            case BOOLEANO: return literal == Literal.BOOLEANO;
            default:
                if ("BINARIO".equals(tipoColumna)) {
                    return literal == Literal.TEXTO || literal == Literal.NUMERICO;
                }
                return literal == Literal.TEXTO;
        }
    }

    /** ¿Se pueden comparar/asignar dos columnas de estos tipos? */
    public static boolean compatibles(String tipoA, String tipoB) {
        Categoria a = categoria(tipoA);
        Categoria b = categoria(tipoB);
        if (a == b) {
            return true;
        }
        return (a == Categoria.TEXTO && (b == Categoria.FECHA || b == Categoria.OTRO))
                || (b == Categoria.TEXTO && (a == Categoria.FECHA || a == Categoria.OTRO));
    }
}
