package parser;

import generated.SqlEspLexer;
import generated.SqlEspParser;
import utils.ErrorListener;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.tree.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ParserTestEspecial.java
 * 
 * Clase para probar casos especiales del SqlEspParser:
 * 1. ERROR LÉXICO: Token no reconocido (ñ)
 * 2. ERROR DE PARSER: Estructura sintáctica incorrecta
 * 3. ÉXITO: Estructura correcta y completa
 * 
 * @author ESPSQL Team
 * @version 2.0
 */

public class ParserTestEspecial {

    /**
     * Clase para almacenar información de errores
     */
    static class ErrorInfo {
        boolean tieneError = false;
        String tipoError = "";
        List<String> mensajes = new ArrayList<>();
    }

    public static void main(String[] args) {
        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║        COMPILADOR ACADÉMICO SQL EN ESPAÑOL             ║");
        System.out.println("║      Análisis Especial: Errores Léxicos y Sintácticos  ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();
        
        // ========== EJEMPLOS ESPECIALES ==========
        String[] ejemplos = {
            // EJEMPLO 1: ERROR LÉXICO - Carácter no soportado
            "seleccionar ñoño de usuarios",
            
            // EJEMPLO 2: ERROR DE PARSER - Estructura incompleta
            "seleccionar de usuarios",
            
            // EJEMPLO 3: ÉXITO COMPLETO - Estructura correcta
            "seleccionar nombre, edad de usuarios donde edad > 18"
        };
        
        String[] descripciones = {
            "ERROR LÉXICO: Token no existe (carácter 'ñ' no soportado)",
            "ERROR DE PARSER: Estructura incompleta (falta listaCampos)",
            "ÉXITO: Estructura correcta y completa"
        };
        
        // Ejecutar cada ejemplo
        for (int i = 0; i < ejemplos.length; i++) {
            ejecutarParserEspecial(ejemplos[i], i + 1, descripciones[i]);
            System.out.println();
        }
    }

    /**
     * Ejecuta el parser sobre una entrada especial
     */
    static void ejecutarParserEspecial(String entrada, int numero, String descripcion) {
        System.out.println("┌─────────────────────────────────────────────────────┐");
        System.out.println("│ EJEMPLO " + numero + ": " + String.format("%-39s", descripcion.substring(0, Math.min(39, descripcion.length()))) + "│");
        System.out.println("├─────────────────────────────────────────────────────┤");
        System.out.println("│ ENTRADA: " + String.format("%-42s", entrada.substring(0, Math.min(42, entrada.length()))) + "│");
        
        if (entrada.length() > 42) {
            System.out.println("│          " + entrada.substring(42) + "│");
        }
        
        System.out.println("├─────────────────────────────────────────────────────┤");
        
        try {
            // ========== ANÁLISIS LÉXICO ==========
            CharStream input = CharStreams.fromString(entrada);
            SqlEspLexer lexer = new SqlEspLexer(input);
            
            // Limpiar listeners de error por defecto
            lexer.removeErrorListeners();
            
            // ErrorInfo para capturar errores léxicos
            ErrorInfo lexerErrors = new ErrorInfo();
            lexerErrors.tipoError = "LÉXICO";
            
            // Listener para errores léxicos
            lexer.addErrorListener(new BaseErrorListener() {
                @Override
                public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                       int line, int charPositionInLine, String msg,
                                       RecognitionException e) {
                    lexerErrors.tieneError = true;
                    lexerErrors.mensajes.add("line " + line + ":" + charPositionInLine + " token recognition error");
                }
            });
            
            CommonTokenStream tokens = new CommonTokenStream(lexer);
            tokens.fill();
            
            // Mostrar tokens detectados
            System.out.print("│ Tokens léxicos: ");
            if (lexerErrors.tieneError) {
                System.out.println("❌ ERRORES DETECTADOS");
                for (String err : lexerErrors.mensajes) {
                    System.out.println("│   " + err);
                }
            } else {
                System.out.println("✅ OK");
            }
            System.out.println("│");
            
            // ========== ANÁLISIS SINTÁCTICO ==========
            System.out.print("│ Análisis sintáctico: ");
            
            // Solo intentar parser si no hay errores léxicos
            if (!lexerErrors.tieneError) {
                SqlEspParser parser = new SqlEspParser(tokens);
                
                // Limpiar y agregar listener de error
                parser.removeErrorListeners();
                ErrorListener.ErrorInfo parserErrors = new ErrorListener.ErrorInfo();
                parserErrors.tipoError = "PARSER";
                parser.addErrorListener(new ErrorListener(parserErrors));
                
                // Ejecutar parser
                SqlEspParser.ProgramaContext programa = parser.programa();
                
                if (parserErrors.tieneError) {
                    System.out.println("❌ ERROR DE ESTRUCTURA");
                    for (String err : parserErrors.mensajes) {
                        System.out.println("│   " + err);
                    }
                } else {
                    System.out.println("✅ ÉXITO");
                    
                    // Mostrar AST
                    String tree = Trees.toStringTree(programa, parser);
                    System.out.println("│");
                    System.out.println("│ ÁRBOL SINTÁCTICO:");
                    imprimirArbolFormateado(tree);
                }
            } else {
                System.out.println("⊗ NO SE EJECUTA (error léxico previo)");
            }
            
            System.out.println("│");
            System.out.println("└─────────────────────────────────────────────────────┘");
            
        } catch (Exception e) {
            System.out.println("❌ EXCEPCIÓN: " + e.getMessage());
            System.out.println("└─────────────────────────────────────────────────────┘");
        }
    }

    /**
     * Imprime el árbol sintáctico formateado
     */
    static void imprimirArbolFormateado(String arbol) {
        // Limitar ancho a 49 caracteres (para caber en la caja)
        int maxAncho = 49;
        
        // Si el árbol es muy largo, cortarlo en partes
        if (arbol.length() > maxAncho) {
            int pos = 0;
            while (pos < arbol.length()) {
                int fin = Math.min(pos + maxAncho, arbol.length());
                // Buscar una posición buena para cortar (espacio o paréntesis)
                if (fin < arbol.length()) {
                    while (fin > pos && arbol.charAt(fin) != ' ' && arbol.charAt(fin) != '(' && arbol.charAt(fin) != ')') {
                        fin--;
                    }
                    if (fin == pos) fin = Math.min(pos + maxAncho, arbol.length());
                }
                System.out.println("│   " + arbol.substring(pos, fin).trim());
                pos = fin;
            }
        } else {
            System.out.println("│   " + arbol);
        }
    }
}
