package parser;

import generated.SqlEspLexer;
import generated.SqlEspParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;

/**
 * ParserTest.java
 * 
 * Clase para probar el SqlEspParser
 * Demuestra el análisis sintáctico de consultas SELECT en español
 * 
 * @author ESPSQL Team
 * @version 2.0
 */

public class ParserTest {

    /**
     * Método principal
     * Ejecuta el parser sobre varios ejemplos
     */
    public static void main(String[] args) {
        
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║        COMPILADOR ACADÉMICO SQL EN ESPAÑOL             ║");
        System.out.println("║         Análisis Sintáctico (Parser) con ANTLR4         ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        
        // ========== EJEMPLOS DE PRUEBA ==========
        String[] ejemplos = {
            // Ejemplo 1: SELECT simple
            "seleccionar nombre de usuarios",
            
            // Ejemplo 2: SELECT múltiple
            "seleccionar nombre, edad de usuarios",
            
            // Ejemplo 3: SELECT con WHERE simple
            "seleccionar nombre de usuarios donde edad > 18",
            
            // Ejemplo 4: SELECT con WHERE complejo
            "seleccionar nombre, edad de usuarios donde edad > 18 y activo = 1",
            
            // Ejemplo 5: SELECT con STRING en WHERE
            "seleccionar nombre de usuarios donde ciudad = \"Madrid\"",
            
            // Ejemplo 6: Multiple AND
            "seleccionar nombre, email de clientes donde edad > 18 y activo = 1 y ciudad = \"Barcelona\""
        };
        
        // Ejecutar cada ejemplo
        for (int i = 0; i < ejemplos.length; i++) {
            ejecutarParser(ejemplos[i], i + 1);
            System.out.println();
        }
        
        System.out.println("═══ Análisis Completado ═══");
    }

    /**
     * Método auxiliar para ejecutar el parser
     * 
     * @param entrada Consulta SQL en español
     * @param numero Número de ejemplo
     */
    public static void ejecutarParser(String entrada, int numero) {
        
        System.out.println("┌─────────────────────────────────────────────────────┐");
        System.out.println(String.format("│ EJEMPLO %d                                              │", numero));
        System.out.println("├─────────────────────────────────────────────────────┤");
        
        // Mostrar entrada
        System.out.println(String.format("│ ENTRADA: %-44s │", entrada));
        System.out.println("├─────────────────────────────────────────────────────┤");
        
        try {
            // Crear input stream
            CharStream input = CharStreams.fromString(entrada);
            
            // Crear lexer
            SqlEspLexer lexer = new SqlEspLexer(input);
            
            // Crear token stream
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            
            // Crear parser
            SqlEspParser parser = new SqlEspParser(tokens);
            
            // Configurar manejador de errores para diagnósticos
            parser.removeErrorListeners();
            parser.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                      int line, int charPositionInLine, String msg,
                                      RecognitionException e) {
                    System.out.println(String.format("│ ❌ ERROR: línea %d:%d - %s                     │",
                            line, charPositionInLine, msg.substring(0, Math.min(30, msg.length()))));
                }
            });
            
            // Parsear programa
            SqlEspParser.ProgramaContext tree = parser.programa();
            
            // Verificar si hay errores
            if (parser.getNumberOfSyntaxErrors() == 0) {
                System.out.println("│ ✓ ANÁLISIS EXITOSO                                   │");
                System.out.println("├─────────────────────────────────────────────────────┤");
                System.out.println("│ ÁRBOL SINTÁCTICO:                                   │");
                System.out.println("├─────────────────────────────────────────────────────┤");
                
                // Mostrar árbol sintáctico
                String treeStr = Trees.toStringTree(tree, parser);
                imprimirArbol(treeStr);
                
            } else {
                System.out.println(String.format("│ ❌ ERRORES DE SINTAXIS: %d                          │",
                        parser.getNumberOfSyntaxErrors()));
            }
            
        } catch (Exception e) {
            System.out.println(String.format("│ ❌ EXCEPCIÓN: %s                 │",
                    e.getMessage().substring(0, Math.min(40, e.getMessage().length()))));
        }
        
        System.out.println("└─────────────────────────────────────────────────────┘");
    }

    /**
     * Imprime el árbol sintáctico formateado
     * 
     * @param treeStr Representación en string del árbol
     */
    private static void imprimirArbol(String treeStr) {
        
        // Dividir por espacios y formatear
        String[] partes = treeStr.split(" ");
        StringBuilder linea = new StringBuilder("│ ");
        int ancho = 0;
        
        for (String parte : partes) {
            if (ancho + parte.length() + 1 > 51) {
                // Nueva línea si excede ancho
                System.out.println(linea.toString() + String.format("%49s│", " ").substring(ancho));
                linea = new StringBuilder("│ ");
                ancho = 0;
            }
            
            linea.append(parte).append(" ");
            ancho += parte.length() + 1;
        }
        
        // Última línea
        if (ancho > 0) {
            System.out.println(linea.toString() + String.format("%49s│", " ").substring(ancho));
        }
    }
}
