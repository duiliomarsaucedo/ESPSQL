package utils;

import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.Parser;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;
import org.antlr.v4.runtime.Vocabulary;
import org.antlr.v4.runtime.misc.IntervalSet;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/**
 * Listener personalizado para reportar errores sintácticos en español.
 *
 * RECUPERACIÓN DE ERRORES
 * ------------------------
 * ANTLR4 usa por defecto (DefaultErrorStrategy) una recuperación equivalente
 * a lo visto en clase:
 *   - "Modo pánico": ante un error, descarta tokens hasta encontrar uno que
 *     pertenezca al conjunto de sincronización (FOLLOW) de la regla activa,
 *     y continúa el análisis desde ahí.
 *   - "Corrección a nivel de frase": para errores de un solo token, intenta
 *     borrar el token sobrante o insertar el que falta antes de continuar.
 * Gracias a eso, el parser NO se detiene en el primer error: sigue
 * analizando el resto de la consulta y vuelve a llamar a syntaxError() por
 * cada problema adicional que encuentra. Este listener aprovecha eso
 * guardando CADA llamada en una lista, en vez de quedarse solo con la
 * primera (que es lo que hacía la versión anterior con el "return" al
 * inicio del método). Así se puede reportar la lista completa de errores
 * de una sola consulta, tal como pidió el profesor.
 *
 * Nota: no se implementa un analizador sintáctico predictivo (ASDP) manual
 * con conjuntos PRIMEROS/SIGUIENTES/PREDICCIÓN — ANTLR ya resuelve la
 * predicción internamente (algoritmo ALL(*), más general que LL(1)), así
 * que construir esas tablas a mano no aporta nada aquí.
 */
public class ParserErrorListener extends BaseErrorListener {

    /** Información de UN error sintáctico puntual. */
    public static class SyntaxErrorInfo {
        public boolean tieneError = true;
        public int line;
        public int column;
        public String tokenEncontrado = "";
        public String tokenEsperado = "";
        public String explicacion = "";
        public String mensajeCompleto = "";
    }

    private final List<SyntaxErrorInfo> errores;

    /**
     * @param errores Lista (mutable, normalmente vacía al inicio) donde se
     *                irá agregando un SyntaxErrorInfo por cada error que
     *                ANTLR reporte durante la recuperación.
     */
    public ParserErrorListener(List<SyntaxErrorInfo> errores) {
        this.errores = errores;
    }

    @Override
    public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                            int line, int charPositionInLine, String msg,
                            RecognitionException e) {
        SyntaxErrorInfo info = new SyntaxErrorInfo();
        info.line = line;
        info.column = charPositionInLine + 1;
        info.tokenEncontrado = formatearTokenEncontrado(offendingSymbol);
        info.tokenEsperado = formatearTokensEsperados(recognizer);
        info.explicacion = ErrorListener.traducirErrorAlEspanol(msg);
        info.mensajeCompleto = "Error sintáctico. Se encontró "
                + info.tokenEncontrado
                + ". Se esperaba: "
                + info.tokenEsperado
                + ". "
                + info.explicacion;

        // A diferencia de la versión anterior, NO se corta después del
        // primer error: se deja que ANTLR siga recuperándose y este
        // listener acumula todo lo que vaya reportando.
        errores.add(info);
    }

    private String formatearTokenEncontrado(Object offendingSymbol) {
        if (offendingSymbol instanceof Token) {
            Token token = (Token) offendingSymbol;
            if (token.getType() == Token.EOF) {
                return "fin de la entrada";
            }
            String texto = token.getText();
            return texto == null || texto.isEmpty() ? "símbolo desconocido" : "'" + texto + "'";
        }
        return "símbolo desconocido";
    }

    private String formatearTokensEsperados(Recognizer<?, ?> recognizer) {
        if (!(recognizer instanceof Parser)) {
            return "un símbolo válido";
        }

        Parser parser = (Parser) recognizer;
        IntervalSet expected = parser.getExpectedTokens();
        Vocabulary vocabulary = parser.getVocabulary();
        List<String> tokens = new ArrayList<>();

        for (Integer tipo : expected.toList()) {
            tokens.add(formatearTokenEsperado(vocabulary, tipo));
        }

        if (tokens.isEmpty()) {
            return "un símbolo válido";
        }
        if (tokens.size() == 1) {
            return tokens.get(0);
        }
        return String.join(", ", tokens);
    }

    private String formatearTokenEsperado(Vocabulary vocabulary, int tokenType) {
        if (tokenType == Token.EOF) {
            return "fin de la entrada";
        }

        String symbolic = vocabulary.getSymbolicName(tokenType);
        if (symbolic == null) {
            String literal = vocabulary.getLiteralName(tokenType);
            if (literal != null) {
                return literal.replace("'", "");
            }
            return "token desconocido";
        }

        switch (symbolic) {
            case "IDENTIFICADOR":
                return "identificador";
            case "IDENTIFICADOR_INVALIDO":
                return "identificador válido";
            case "NUMERO":
                return "número";
            case "STRING":
            case "STRING_SIMPLE":
                return "cadena de texto";
            case "SELECCIONAR":
                return "palabra reservada SELECCIONAR";
            case "DE":
                return "palabra reservada DE";
            case "PARDER":
                return "')'";
            case "PARIZQ":
                return "'('";
            case "COMA":
                return "','";
            case "DONDE":
                return "palabra reservada DONDE";
            default:
                return symbolic.toLowerCase(Locale.ROOT);
        }
    }
}