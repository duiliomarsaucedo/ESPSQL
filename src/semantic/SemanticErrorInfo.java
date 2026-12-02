package semantic;

/**
 * Información de UN error semántico puntual (paralelo a
 * ParserErrorListener.SyntaxErrorInfo): posición en la entrada y la
 * descripción completa, ya redactada en español.
 */
public class SemanticErrorInfo {
    public final int line;
    public final int column;
    public final String descripcion;

    public SemanticErrorInfo(int line, int column, String descripcion) {
        this.line = line;
        this.column = column;
        this.descripcion = descripcion;
    }
}
