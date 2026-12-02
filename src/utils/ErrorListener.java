package utils;

import org.antlr.v4.runtime.*;
import java.util.ArrayList;
import java.util.List;

/**
 * ErrorListener.java
 * 
 * Clase personalizada para capturar y traducir errores de ANTLR4
 * Hereda de BaseErrorListener y proporciona traducciones al español
 * 
 * @author ESPSQL Team
 * @version 2.0
 */

public class ErrorListener extends BaseErrorListener {
    
    /**
     * Clase interna para almacenar información de errores
     */
    public static class ErrorInfo {
        public boolean tieneError = false;
        public String tipoError = "";
        public List<String> mensajes = new ArrayList<>();
    }
    
    private ErrorInfo errorInfo;
    
    /**
     * Constructor
     * @param errorInfo Objeto para almacenar información de errores
     */
    public ErrorListener(ErrorInfo errorInfo) {
        this.errorInfo = errorInfo;
    }
    
    /**
     * Maneja errores de sintaxis
     */
    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                           int line, int charPositionInLine, String msg,
                           RecognitionException e) {
        errorInfo.tieneError = true;
        String mensajeEspanol = traducirErrorAlEspanol(msg);
        errorInfo.mensajes.add("Línea " + line + ", Columna " + charPositionInLine + ": " + mensajeEspanol);
    }
    
    /**
     * Traduce mensajes de error de ANTLR4 del inglés al español
     * 
     * @param msg Mensaje de error en inglés
     * @return Mensaje de error traducido al español
     */
    public static String traducirErrorAlEspanol(String msg) {
        // Reemplazos de frases comunes
        msg = msg.replace("extraneous input", "entrada extraña");
        msg = msg.replace("mismatched input", "entrada no coincide");
        msg = msg.replace("expecting", "esperando");
        msg = msg.replace("no viable alternative", "no hay alternativa válida");
        msg = msg.replace("missing", "falta");
        msg = msg.replace(" at input ", " en la entrada ");
        msg = msg.replace(" at '", " en '");
        msg = msg.replace("token recognition error at", "error de reconocimiento de token en");
        
        // Traducciones de palabras clave comunes
        msg = msg.replace("IDENTIFICADOR", "IDENTIFICADOR");
        msg = msg.replace("SELECCIONAR", "SELECCIONAR");
        msg = msg.replace("DE", "DE");
        msg = msg.replace("DONDE", "DONDE");
        msg = msg.replace("NUMERO", "NÚMERO");
        msg = msg.replace("STRING", "TEXTO");
        msg = msg.replace("INSERTAR", "INSERTAR");
        msg = msg.replace("ACTUALIZAR", "ACTUALIZAR");
        msg = msg.replace("ELIMINAR", "ELIMINAR");
        
        // Caracteres especiales
        msg = msg.replace("<EOF>", "fin del archivo");
        msg = msg.replace("{", "[");
        msg = msg.replace("}", "]");
        msg = msg.replace("'", "'");
        msg = msg.replace("\\n", " ");
        
        return msg;
    }
}
