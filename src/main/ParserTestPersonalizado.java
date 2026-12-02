package main;

import generated.SqlEspLexer;
import generated.SqlEspParser;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * ParserTestPersonalizado.java
 * 
 * Permite al usuario ingresar una consulta SQL en español personalizada
 * y ver el análisis léxico, sintáctico y el árbol generado
 * 
 * @author ESPSQL Team
 * @version 2.0
 */

public class ParserTestPersonalizado {

    /**
     * Clase para almacenar información de errores
     */
    static class ErrorInfo {
        boolean tieneError = false;
        String tipoError = "";
        List<String> mensajes = new ArrayList<>();
    }

    /**
     * Listener personalizado para capturar errores
     */
    static class MiErrorListener extends BaseErrorListener {
        ErrorInfo errorInfo;
        
        MiErrorListener(ErrorInfo errorInfo) {
            this.errorInfo = errorInfo;
        }
        
        @Override
        public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                int line, int charPositionInLine, String msg,
                                RecognitionException e) {
            errorInfo.tieneError = true;
            String mensajeEspanol = traducirErrorAlEspanol(msg);
            errorInfo.mensajes.add("Línea " + line + ", Columna " + charPositionInLine + ": " + mensajeEspanol);
        }
    }

    /**
     * Traduce mensajes de error de ANTLR4 del inglés al español
     */
    static String traducirErrorAlEspanol(String msg) {
        msg = msg.replace("extraneous input", "entrada extraña");
        msg = msg.replace("mismatched input", "entrada no coincide");
        msg = msg.replace("expecting", "esperando");
        msg = msg.replace("no viable alternative", "no hay alternativa válida");
        msg = msg.replace("missing", "falta");
        
        msg = msg.replace("IDENTIFICADOR", "IDENTIFICADOR");
        msg = msg.replace("SELECCIONAR", "SELECCIONAR");
        msg = msg.replace("DE", "DE");
        msg = msg.replace("DONDE", "DONDE");
        msg = msg.replace("NUMERO", "NÚMERO");
        msg = msg.replace("STRING", "TEXTO");
        
        msg = msg.replace("<EOF>", "fin del archivo");
        msg = msg.replace("{", "[");
        msg = msg.replace("}", "]");
        
        return msg;
    }

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║        COMPILADOR ACADÉMICO SQL EN ESPAÑOL             ║");
        System.out.println("║       Prueba Tu Propio Ejemplo Personalizado            ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("EJEMPLOS DE CONSULTAS VÁLIDAS:");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println("✓ seleccionar nombre de usuarios");
        System.out.println("✓ seleccionar nombre, edad de usuarios");
        System.out.println("✓ seleccionar nombre de usuarios donde edad > 18");
        System.out.println("✓ seleccionar nombre, email de clientes donde edad > 18 y activo = 1");
        System.out.println("═══════════════════════════════════════════════════════");
        System.out.println();

        System.out.println("Modo de ejecución:");
        System.out.println("1) Escribir consulta manualmente");
        System.out.println("2) Cargar consultas desde archivo .txt");
        System.out.print("Selecciona opción [1-2]: ");
        String modo = scanner.nextLine().trim();

        if ("2".equals(modo)) {
            System.out.print("Ruta del archivo .txt (ej: examples\\01_tienda.txt): ");
            String ruta = scanner.nextLine().trim();
            scanner.close();
            ejecutarDesdeArchivo(ruta);
            return;
        }
        
        System.out.print("📝 Ingresa tu consulta SQL en español: ");
        String entrada = scanner.nextLine().trim();
        
        if (entrada.isEmpty()) {
            System.out.println("\n❌ Error: Debes ingresar una consulta.");
            scanner.close();
            return;
        }
        
        scanner.close();
        
        System.out.println();
        ejecutarParserPersonalizado(entrada);
    }

    /**
     * Ejecuta múltiples consultas desde un archivo de texto UTF-8.
     * Se ignoran líneas vacías y comentarios que comiencen con # o --.
     */
    public static void ejecutarDesdeArchivo(String rutaArchivo) {
        try {
            List<String> lineas = Files.readAllLines(Path.of(rutaArchivo), StandardCharsets.UTF_8);
            List<String> consultas = new ArrayList<>();

            for (String linea : lineas) {
                String limpia = linea.trim();
                if (limpia.isEmpty() || limpia.startsWith("#") || limpia.startsWith("--")) {
                    continue;
                }
                consultas.add(limpia);
            }

            if (consultas.isEmpty()) {
                System.out.println("❌ El archivo no contiene consultas válidas.");
                return;
            }

            System.out.println("\n═══ EJECUCIÓN DESDE ARCHIVO: " + rutaArchivo + " ═══\n");
            int indice = 1;
            for (String consulta : consultas) {
                System.out.println("\n==================== CONSULTA " + indice + " ====================");
                ejecutarParserPersonalizado(consulta);
                indice++;
            }
        } catch (IOException e) {
            System.out.println("❌ No se pudo leer el archivo: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("❌ Error procesando consultas desde archivo: " + e.getMessage());
        }
    }

    /**
     * Ejecuta el parser sobre la entrada del usuario
     */
    static void ejecutarParserPersonalizado(String entrada) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║              ANÁLISIS DE TU CONSULTA SQL               ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        
        System.out.println("┌────────────────────────────────────────────────────────┐");
        System.out.println("│ TU ENTRADA:");
        System.out.println("├────────────────────────────────────────────────────────┤");
        System.out.println("│ " + entrada);
        System.out.println("└────────────────────────────────────────────────────────┘");
        System.out.println();
        
        try {
            // ========== ANÁLISIS LÉXICO ==========
            System.out.println("┌────────────────────────────────────────────────────────┐");
            System.out.println("│ FASE 1: ANÁLISIS LÉXICO (Tokenización)");
            System.out.println("├────────────────────────────────────────────────────────┤");
            
            CharStream input = CharStreams.fromString(entrada);
            SqlEspLexer lexer = new SqlEspLexer(input);
            
            lexer.removeErrorListeners();
            
            ErrorInfo lexerErrors = new ErrorInfo();
            lexerErrors.tipoError = "LÉXICO";
            
            lexer.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                       int line, int charPositionInLine, String msg,
                                       RecognitionException e) {
                    lexerErrors.tieneError = true;
                    lexerErrors.mensajes.add("línea " + line + ", columna " + charPositionInLine);
                }
            });
            
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            tokens.fill();
            
            if (lexerErrors.tieneError) {
                System.out.println("│ ❌ ERRORES LÉXICOS DETECTADOS:");
                System.out.println("│");
                for (String err : lexerErrors.mensajes) {
                    System.out.println("│    ✗ " + err);
                }
                System.out.println("│");
                System.out.println("│ Nota: Algunos caracteres no están soportados en");
                System.out.println("│       la gramática actual (ej: ñ, á, é, ó, ú)");
                System.out.println("└────────────────────────────────────────────────────────┘");
            } else {
                System.out.println("│ ✅ TOKENIZACIÓN EXITOSA");
                System.out.println("│");
                System.out.println("│ Tokens detectados:");
                for (Token token : tokens.getTokens()) {
                    if (token.getType() != Token.EOF) {
                        String tipoToken = lexer.getVocabulary().getSymbolicName(token.getType());
                        if (tipoToken == null) tipoToken = "UNKNOWN";
                        System.out.println("│   • " + String.format("%-15s", tipoToken) + " = \"" + token.getText() + "\"");
                    }
                }
                System.out.println("└────────────────────────────────────────────────────────┘");
            }
            
            System.out.println();
            
            // ========== ANÁLISIS SINTÁCTICO ==========
            System.out.println("┌────────────────────────────────────────────────────────┐");
            System.out.println("│ FASE 2: ANÁLISIS SINTÁCTICO (Parser)");
            System.out.println("├────────────────────────────────────────────────────────┤");
            
            if (!lexerErrors.tieneError) {
                SqlEspParser parser = new SqlEspParser(tokens);
                
                parser.removeErrorListeners();
                ErrorInfo parserErrors = new ErrorInfo();
                parserErrors.tipoError = "PARSER";
                parser.addErrorListener(new MiErrorListener(parserErrors));
                
                SqlEspParser.ProgramaContext programa = parser.programa();
                
                if (parserErrors.tieneError) {
                    System.out.println("│ ❌ ERRORES DE SINTAXIS:");
                    System.out.println("│");
                    for (String err : parserErrors.mensajes) {
                        System.out.println("│    ✗ " + err);
                    }
                    System.out.println("│");
                    System.out.println("│ La estructura de la consulta no es válida");
                    System.out.println("└────────────────────────────────────────────────────────┘");
                } else {
                    System.out.println("│ ✅ SINTAXIS CORRECTA");
                    System.out.println("└────────────────────────────────────────────────────────┘");
                    
                    System.out.println();
                    
                    // ========== ÁRBOL SINTÁCTICO ==========
                    System.out.println("┌────────────────────────────────────────────────────────┐");
                    System.out.println("│ FASE 3: ÁRBOL SINTÁCTICO (AST)");
                    System.out.println("├────────────────────────────────────────────────────────┤");
                    
                    String tree = Trees.toStringTree(programa, parser);
                    imprimirArbolFormateado(tree);
                    
                    System.out.println("└────────────────────────────────────────────────────────┘");
                }
            } else {
                System.out.println("│ ⊗ NO SE EJECUTA (error léxico previo)");
                System.out.println("│");
                System.out.println("│ El parser no se ejecuta porque primero hay que");
                System.out.println("│ resolver los errores de tokenización.");
                System.out.println("└────────────────────────────────────────────────────────┘");
            }
            
            System.out.println();
            System.out.println("═══════════════════════════════════════════════════════");
            System.out.println("✅ ANÁLISIS COMPLETADO");
            System.out.println("═══════════════════════════════════════════════════════");
            
        } catch (Exception e) {
            System.out.println("│ ❌ EXCEPCIÓN: " + e.getMessage());
            System.out.println("└────────────────────────────────────────────────────────┘");
        }
    }

    /**
     * Imprime el árbol sintáctico formateado
     */
    static void imprimirArbolFormateado(String arbol) {
        int maxAncho = 54;
        
        if (arbol.length() > maxAncho) {
            int pos = 0;
            while (pos < arbol.length()) {
                int fin = Math.min(pos + maxAncho, arbol.length());
                
                if (fin < arbol.length()) {
                    while (fin > pos && arbol.charAt(fin) != ' ' && arbol.charAt(fin) != '(' && arbol.charAt(fin) != ')') {
                        fin--;
                    }
                    if (fin == pos) fin = Math.min(pos + maxAncho, arbol.length());
                }
                
                System.out.println("│ " + arbol.substring(pos, fin).trim());
                pos = fin;
            }
        } else {
            System.out.println("│ " + arbol);
        }
    }
}
