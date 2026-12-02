package lexer;

import generated.SqlEspLexer;
import org.antlr.v4.runtime.*;

/**
 * LexerTest.java
 * 
 * Clase para probar el SqlEspLexer
 * Demuestra el análisis léxico de instrucciones SQL en español
 * 
 * @author ESPSQL Team
 * @version 2.0
 */

public class LexerTest {

    /**
     * Método principal
     * Ejecuta el lexer sobre una entrada de ejemplo
     */
    public static void main(String[] args) {
        
        // ========== EJEMPLO DE ENTRADA ==========
        String entrada = "seleccionar nombre, edad de usuarios donde edad > 18";
        
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║        COMPILADOR ACADÉMICO SQL EN ESPAÑOL             ║");
        System.out.println("║            Análisis Léxico con ANTLR4                  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        
        // Mostrar entrada
        System.out.println("═══ ENTRADA ═══");
        System.out.println("Texto: " + entrada);
        System.out.println();
        
        // ========== ANÁLISIS LÉXICO ==========
        ejecutarLexer(entrada);
        
        // ========== EJEMPLOS ADICIONALES ==========
        System.out.println("\n═══ EJEMPLOS ADICIONALES ═══\n");
        
        // Ejemplo 2: INSERT
        String ejemplo2 = "insertar en usuarios valores (\"Juan\", 25)";
        System.out.println("Ejemplo 2: " + ejemplo2);
        ejecutarLexer(ejemplo2);
        
        // Ejemplo 3: UPDATE
        String ejemplo3 = "actualizar usuarios donde edad >= 18 y nombre = \"Pedro\"";
        System.out.println("\nEjemplo 3: " + ejemplo3);
        ejecutarLexer(ejemplo3);
        
        // Ejemplo 4: Identificadores con acentos
        String ejemplo4 = "seleccionar año, última_actualización de información";
        System.out.println("\nEjemplo 4: " + ejemplo4);
        ejecutarLexer(ejemplo4);
    }

    /**
     * Método auxiliar para ejecutar el lexer
     * 
     * @param entrada Cadena de texto a analizar
     */
    public static void ejecutarLexer(String entrada) {
        
        // Crear input stream desde la cadena de entrada
        CharStream input = CharStreams.fromString(entrada);
        
        // Crear instancia del lexer
        SqlEspLexer lexer = new SqlEspLexer(input);
        
        // Obtener todos los tokens
        CommonTokenStream tokens = new CommonTokenStream(lexer);
        tokens.fill();
        
        // Imprimir resultados
        System.out.println("\n┌─────────────────────────────────────────────────────┐");
        System.out.println("│ TOKENS DETECTADOS                                     │");
        System.out.println("├─────────────────────────────────────────────────────┤");
        System.out.printf("│ %-8s │ %-10s │ %-8s │ %-10s │\n", 
                          "Tipo", "Token", "Línea:Col", "Texto");
        System.out.println("├─────────────────────────────────────────────────────┤");
        
        // Contador de tokens
        int contador = 0;
        
        // Recorrer todos los tokens
        for (Token token : tokens.getTokens()) {
            
            // Ignorar EOF y saltar espacios
            if (token.getType() == Token.EOF) {
                continue;
            }
            
            // Obtener información del token
            String tipoNombre = getTokenTypeName(token.getType(), lexer);
            String textoToken = token.getText();
            int linea = token.getLine();
            int columna = token.getCharPositionInLine() + 1;
            
            // Formatear output
            System.out.printf("│ %-8s │ %-10s │ %d:%d     │ \"%s\"\n",
                            tipoNombre,
                            formatoToken(textoToken),
                            linea,
                            columna,
                            textoToken);
            
            contador++;
        }
        
        System.out.println("└─────────────────────────────────────────────────────┘");
        System.out.printf("\nTotal de tokens: %d\n", contador);
    }

    /**
     * Obtiene el nombre del tipo de token
     * 
     * @param tipo Número del tipo de token
     * @param lexer Instancia del lexer
     * @return Nombre legible del tipo de token
     */
    private static String getTokenTypeName(int tipo, SqlEspLexer lexer) {
        
        switch (tipo) {
            // Palabras reservadas - Consultas
            case SqlEspLexer.SELECCIONAR:  return "SELECT";
            case SqlEspLexer.DE:           return "FROM";
            case SqlEspLexer.DONDE:        return "WHERE";
            
            // Palabras reservadas - Insercion
            case SqlEspLexer.INSERTAR:     return "INSERT";
            case SqlEspLexer.EN:           return "INTO";
            case SqlEspLexer.VALORES:      return "VALUES";
            
            // Palabras reservadas - Modificacion
            case SqlEspLexer.ACTUALIZAR:   return "UPDATE";
            case SqlEspLexer.ELIMINAR:     return "DELETE";
            
            // Palabras reservadas - DDL
            case SqlEspLexer.TABLA:        return "TABLE";
            case SqlEspLexer.CREAR:        return "CREATE";
            case SqlEspLexer.MOSTRAR:      return "SHOW";
            
            // Palabras reservadas - Logica
            case SqlEspLexer.Y:            return "AND";
            case SqlEspLexer.O:            return "OR";
            
            // Operadores de comparacion
            case SqlEspLexer.IGUAL:        return "IGUAL";
            case SqlEspLexer.MAYOR:        return "MAYOR";
            case SqlEspLexer.MENOR:        return "MENOR";
            case SqlEspLexer.MAYORIGUAL:   return "MAYORIGUAL";
            case SqlEspLexer.MENORIGUAL:   return "MENORIGUAL";
            case SqlEspLexer.DIFERENTE:    return "DIFERENTE";
            
            // Simbolos especiales
            case SqlEspLexer.COMA:         return "COMA";
            case SqlEspLexer.PARIZQ:       return "PARIZQ";
            case SqlEspLexer.PARDER:       return "PARDER";
            
            // Tokens complejos
            case SqlEspLexer.NUMERO:       return "NUMERO";
            case SqlEspLexer.STRING:       return "STRING";
            case SqlEspLexer.IDENTIFICADOR: return "IDENT";
            
            default:                       return "DESCONOCIDO";
        }
    }

    /**
     * Formatea el texto del token para mejor visualización
     * 
     * @param texto Texto del token
     * @return Texto formateado (máximo 10 caracteres)
     */
    private static String formatoToken(String texto) {
        if (texto.length() > 10) {
            return texto.substring(0, 7) + "...";
        }
        return texto;
    }
}
