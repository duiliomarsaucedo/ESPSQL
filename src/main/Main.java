package main;

import generated.SqlEspLexer;
import generated.SqlEspParser;
import org.antlr.v4.runtime.BaseErrorListener;
import org.antlr.v4.runtime.CharStream;
import org.antlr.v4.runtime.CharStreams;
import org.antlr.v4.runtime.CommonTokenStream;
import org.antlr.v4.runtime.RecognitionException;
import org.antlr.v4.runtime.Recognizer;
import org.antlr.v4.runtime.Token;
import utils.ErrorListener;
import utils.ParserErrorListener;
import semantic.AnalizadorSemantico;
import semantic.SemanticErrorInfo;
import semantic.TablaSimbolos;
import semantic.TraductorSQL;
import visitor.MiVisitor;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

/**
 * Menú principal académico del proyecto ESPSQL.
 */
public class Main {

    private static final Pattern TOKEN_INVALIDO_PATTERN = Pattern.compile("'([^']*)'");
    private static final String RUTA_CATALOGO = "data/esquema_semantico.json";

    /** Catálogo semilla (solo lectura): cada programa analiza sobre una copia. */
    private static TablaSimbolos catalogoSemilla = new TablaSimbolos();

    static class LexError {
        int line;
        int col;
        String tokenEncontrado;
        String descripcion;
        String rawMessage;

        LexError(int line, int col, String tokenEncontrado, String descripcion, String rawMessage) {
            this.line = line;
            this.col = col;
            this.tokenEncontrado = tokenEncontrado;
            this.descripcion = descripcion;
            this.rawMessage = rawMessage;
        }
    }

    static class TokenInfo {
        String token;
        String lexema;
        int line;
        int col;

        TokenInfo(String token, String lexema, int line, int col) {
            this.token = token;
            this.lexema = lexema;
            this.line = line;
            this.col = col;
        }
    }

    static class SyntaxResult {
        boolean exito;
        List<ParserErrorListener.SyntaxErrorInfo> errores = new ArrayList<>();
        String arbol;
        List<SemanticErrorInfo> erroresSemanticos = new ArrayList<>();
        String sqlTraducido;
        String tablaSimbolos;
    }

    static class LexResult {
        List<TokenInfo> tokens = new ArrayList<>();
        List<LexError> errors = new ArrayList<>();
        CommonTokenStream tokenStream;
    }

    public static void main(String[] args) {
        if (args.length > 0) {
            ejecutarPorArgumentos(args[0]);
            return;
        }

        Scanner scanner = new Scanner(System.in);
        mostrarCabecera();
        cargarCatalogoSemilla();

        while (true) {
            mostrarMenu();
            System.out.print("Selecciona una opcion [1-6]: ");
            String entrada = scanner.nextLine().trim();

            switch (entrada) {
                case "1":
                    ejecutarEjemplosValidos();
                    pausa(scanner);
                    break;
                case "2":
                    ejecutarEjemplosInvalidos();
                    pausa(scanner);
                    break;
                case "3":
                    ejecutarConsultaPersonalizada(scanner);
                    pausa(scanner);
                    break;
                case "4":
                    ejecutarEjemplosSemanticos("tests/semanticos_validos", "EJEMPLOS SEMANTICOS VALIDOS");
                    pausa(scanner);
                    break;
                case "5":
                    ejecutarEjemplosSemanticos("tests/semanticos_invalidos", "EJEMPLOS SEMANTICOS INVALIDOS");
                    pausa(scanner);
                    break;
                case "6":
                    System.out.println("\nFinalizando ESPSQL.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Opcion invalida. Debe ser un numero del 1 al 6.");
            }
        }
    }

    /** Modo no interactivo: "--pruebas" o la ruta de un archivo .txt. */
    private static void ejecutarPorArgumentos(String argumento) {
        cargarCatalogoSemilla();
        if ("--pruebas".equals(argumento)) {
            if (!pruebas.TestRunner.ejecutar()) {
                System.exit(2);
            }
            return;
        }
        Path archivo = Path.of(argumento);
        if (!Files.isRegularFile(archivo)) {
            System.out.println("No se encontro el archivo: " + argumento);
            System.exit(1);
        }
        procesarArchivo(archivo);
    }

    private static void mostrarCabecera() {
        System.out.println("\n============================================================");
        System.out.println("ESPSQL - Compilador de SQL en Espanol a SQL estandar");
        System.out.println("ANTLR4 + Java | Arquitectura academica y modular");
        System.out.println("============================================================\n");
    }

    private static void mostrarMenu() {
        System.out.println("Menu Principal");
        System.out.println("1. Ejecutar ejemplos validos");
        System.out.println("2. Ejecutar ejemplos invalidos");
        System.out.println("3. Escribir consulta personalizada");
        System.out.println("4. Ejecutar ejemplos semanticos validos");
        System.out.println("5. Ejecutar ejemplos semanticos invalidos");
        System.out.println("6. Salir");
    }

    private static void pausa(Scanner scanner) {
        System.out.print("\nPresiona Enter para continuar...");
        scanner.nextLine();
        System.out.println();
    }

    private static void ejecutarEjemplosValidos() {
        System.out.println("\n=== EJEMPLOS VALIDOS ===");
        List<Path> archivos = listarTxt("tests/validos");
        if (archivos.isEmpty()) {
            System.out.println("No se encontraron archivos .txt en tests/validos");
            return;
        }

        for (Path archivo : archivos) {
            String consulta = leerConsulta(archivo);
            System.out.println("\nArchivo: " + archivo.toString());
            System.out.println("Entrada: " + consulta);

            LexResult resultado = analizarLexico(consulta);
            if (!resultado.errors.isEmpty()) {
                System.out.println("Resultado: ERROR lexico inesperado en ejemplo valido.");
                imprimirErroresLexicos(resultado.errors);
                continue;
            }

            imprimirTablaTokens(resultado.tokens);
            SyntaxResult sintactico = analizarSintaxis(resultado.tokenStream);
            imprimirResultadoSintactico(sintactico);
        }
    }

    private static void ejecutarEjemplosInvalidos() {
        System.out.println("\n=== EJEMPLOS INVALIDOS ===");
        List<Path> archivos = listarTxt("tests/invalidos");
        if (archivos.isEmpty()) {
            System.out.println("No se encontraron archivos .txt en tests/invalidos");
            return;
        }

        int indice = 1;
        for (Path archivo : archivos) {
            String consulta = leerConsulta(archivo);
            System.out.println("\nCaso " + indice + " - Archivo: " + archivo.getFileName());
            System.out.println("Entrada: " + consulta);

            LexResult lex = analizarLexico(consulta);
            if (!lex.tokens.isEmpty()) {
                System.out.println("Tokens validos detectados antes del error:");
                imprimirTablaTokens(lex.tokens);
            }

            if (!lex.errors.isEmpty()) {
                imprimirBloqueErroresLexicos(lex.errors);
            } else {
                SyntaxResult se = analizarSintaxis(lex.tokenStream);
                if (!se.exito) {
                    System.out.println("Tipo de error: Error sintactico");
                    imprimirErroresSintacticos(se.errores);
                } else {
                    System.out.println("Advertencia: el caso invalido no produjo error.");
                    System.out.println("Arbol sintactico personalizado:");
                    System.out.println(se.arbol);
                    imprimirResultadoSemantico(se);
                }
            }

            indice++;
        }
    }

    private static void imprimirBloqueErroresLexicos(List<LexError> errores) {
        System.out.println("Tipo de error: Error lexico");
        System.out.println("Total de errores lexicos encontrados: " + errores.size());
        int n = 1;
        for (LexError e : errores) {
            System.out.println("  Error lexico " + n + ":");
            System.out.println("    Linea: " + e.line);
            System.out.println("    Columna: " + e.col);
            System.out.println("    Token encontrado: " + e.tokenEncontrado);
            System.out.println("    Token esperado: identificador valido");
            System.out.println("    Descripcion del error: " + e.descripcion);
            n++;
        }
    }

    private static void ejecutarConsultaPersonalizada(Scanner scanner) {
        System.out.println("\n=== CONSULTA PERSONALIZADA ===");
        System.out.print("Ingresa una consulta SQL en espanol: ");
        String consulta = scanner.nextLine().trim();

        if (consulta.isEmpty()) {
            System.out.println("No se ingreso consulta.");
            return;
        }

        LexResult resultado = analizarLexico(consulta);
        System.out.println("Entrada: " + consulta);
        if (!resultado.tokens.isEmpty()) {
            imprimirTablaTokens(resultado.tokens);
        }

        if (!resultado.errors.isEmpty()) {
            System.out.println("Errores detectados:");
            imprimirErroresLexicos(resultado.errors);
            return;
        } else {
            SyntaxResult sintactico = analizarSintaxis(resultado.tokenStream);
            imprimirResultadoSintactico(sintactico);
        }
    }

    /**
     * Análisis léxico con recuperación de errores.
     *
     * El lexer generado por ANTLR ya hace "modo pánico" por su cuenta ante
     * un carácter no reconocido: reporta el error a través del listener y
     * descarta ese carácter para seguir tokenizando el resto de la entrada.
     * Por eso basta con NO cortar el recorrido del stream de tokens: se
     * revisa cada token una sola vez y se acumulan TODOS los identificadores
     * inválidos (IDENTIFICADOR_INVALIDO) que aparezcan, además de todos los
     * errores que reporte el listener del lexer.
     */
    private static LexResult analizarLexico(String consulta) {
        LexResult result = new LexResult();

        CharStream input = CharStreams.fromString(consulta);
        SqlEspLexer lexer = new SqlEspLexer(input);
        lexer.removeErrorListeners();
        lexer.addErrorListener(new BaseErrorListener() {
            @Override
            public void syntaxError(Recognizer<?, ?> recognizer, Object offendingSymbol,
                                    int line, int charPositionInLine, String msg,
                                    RecognitionException e) {
                String tokenEncontrado = extraerTokenInvalido(msg);
                String descripcion = ErrorListener.traducirErrorAlEspanol(msg);
                result.errors.add(new LexError(line, charPositionInLine + 1, tokenEncontrado, descripcion, msg));
                // No se corta aquí: el lexer de ANTLR ya descarta el
                // carácter problemático y sigue tokenizando por su cuenta.
            }
        });

        CommonTokenStream stream = new CommonTokenStream(lexer);
        stream.fill();
        result.tokenStream = stream;

        for (Token token : stream.getTokens()) {
            if (token.getType() == Token.EOF) {
                continue;
            }

            String symbolic = lexer.getVocabulary().getSymbolicName(token.getType());
            if (symbolic == null) {
                symbolic = "DESCONOCIDO";
            }

            if ("IDENTIFICADOR_INVALIDO".equals(symbolic)) {
                result.errors.add(new LexError(
                        token.getLine(),
                        token.getCharPositionInLine() + 1,
                        token.getText(),
                        "Un identificador no puede iniciar con números.",
                        "identificador inválido"
                ));
            }

            // Se listan todos los tokens reconocidos, incluidos los
            // inválidos, para que se vea exactamente dónde ocurrió cada uno.
            result.tokens.add(new TokenInfo(symbolic, token.getText(), token.getLine(), token.getCharPositionInLine() + 1));
        }

        return result;
    }

    /**
     * Análisis sintáctico con recuperación de errores y construcción del
     * árbol.
     *
     * Se apoya en la recuperación por defecto de ANTLR (DefaultErrorStrategy,
     * equivalente al "modo pánico" / "corrección a nivel de frase" vistos en
     * clase) para que, ante un error, el parser no se detenga: se resincroniza
     * y sigue analizando el resto de la consulta, reportando cada problema
     * adicional a través de ParserErrorListener. Solo si la lista de errores
     * queda vacía se manda a construir el árbol sintáctico con el visitor; si
     * hay uno o más errores, el árbol NO se genera (tal como corresponde:
     * una sentencia incorrecta no tiene árbol sintáctico), y en su lugar se
     * devuelve la lista completa de errores encontrados.
     */
    private static SyntaxResult analizarSintaxis(CommonTokenStream stream) {
        SyntaxResult resultado = new SyntaxResult();
        SqlEspParser parser = new SqlEspParser(stream);
        parser.removeErrorListeners();
        parser.addErrorListener(new ParserErrorListener(resultado.errores));

        SqlEspParser.ProgramaContext programa = parser.programa();

        if (!resultado.errores.isEmpty()) {
            resultado.exito = false;
            return resultado;
        }

        MiVisitor visitor = new MiVisitor();
        resultado.exito = true;
        resultado.arbol = visitor.construirArbol(programa);
        analizarSemantica(programa, resultado);
        return resultado;
    }

    /**
     * Análisis semántico + traducción. Solo se invoca cuando NO hubo errores
     * de sintaxis. Si hay errores semánticos no se traduce nada.
     */
    private static void analizarSemantica(SqlEspParser.ProgramaContext programa, SyntaxResult resultado) {
        AnalizadorSemantico analizador = new AnalizadorSemantico(catalogoSemilla);
        resultado.erroresSemanticos = analizador.analizar(programa);
        resultado.tablaSimbolos = analizador.getCatalogo().describir();
        if (resultado.erroresSemanticos.isEmpty()) {
            resultado.sqlTraducido = new TraductorSQL().traducir(programa);
        }
    }

    private static void cargarCatalogoSemilla() {
        try {
            catalogoSemilla = TablaSimbolos.cargarDesdeJson(Path.of(RUTA_CATALOGO));
            System.out.println("Catalogo semantico cargado (" + RUTA_CATALOGO + "): "
                    + String.join(", ", catalogoSemilla.nombresTablas()) + "\n");
        } catch (IOException | RuntimeException e) {
            System.out.println("Advertencia: no se pudo cargar " + RUTA_CATALOGO + " (" + e.getMessage()
                    + "). Se usa un catalogo vacio.\n");
        }
    }

    /** Resultado de procesar un archivo fuente completo. */
    public static class ResultadoArchivo {
        /** LEXICO, SINTACTICO, SEMANTICO (fase que falló) o TRADUCIDO. */
        public String fase;
        public int errores;
        public String sql;
    }

    /**
     * Pasa un archivo .txt por todas las fases (léxico, sintáctico, semántico
     * y traducción), imprimiendo cada una y deteniéndose en la primera que falle.
     */
    public static ResultadoArchivo procesarArchivo(Path archivo) {
        ResultadoArchivo r = new ResultadoArchivo();
        String consulta = leerScript(archivo);
        System.out.println("Entrada:\n" + consulta);

        LexResult lex = analizarLexico(consulta);
        if (!lex.tokens.isEmpty()) {
            imprimirTablaTokens(lex.tokens);
        }
        if (!lex.errors.isEmpty()) {
            imprimirBloqueErroresLexicos(lex.errors);
            r.fase = "LEXICO";
            r.errores = lex.errors.size();
            return r;
        }

        SyntaxResult s = analizarSintaxis(lex.tokenStream);
        imprimirResultadoSintactico(s);
        if (!s.exito) {
            r.fase = "SINTACTICO";
            r.errores = s.errores.size();
        } else if (!s.erroresSemanticos.isEmpty()) {
            r.fase = "SEMANTICO";
            r.errores = s.erroresSemanticos.size();
        } else {
            r.fase = "TRADUCIDO";
            r.sql = s.sqlTraducido;
        }
        return r;
    }

    /** Procesa todos los .txt de un directorio de pruebas semánticas. */
    private static void ejecutarEjemplosSemanticos(String dir, String titulo) {
        System.out.println("\n=== " + titulo + " ===");
        List<Path> archivos = listarTxt(dir);
        if (archivos.isEmpty()) {
            System.out.println("No se encontraron archivos .txt en " + dir);
            return;
        }
        int indice = 1;
        for (Path archivo : archivos) {
            System.out.println("\nCaso " + indice + " - Archivo: " + archivo.getFileName());
            procesarArchivo(archivo);
            indice++;
        }
    }

    /** Lee TODAS las líneas útiles del archivo (ignora vacías y comentarios con '#'). */
    private static String leerScript(Path archivo) {
        try {
            List<String> utiles = new ArrayList<>();
            for (String l : Files.readAllLines(archivo, StandardCharsets.UTF_8)) {
                String limpia = l.trim();
                if (!limpia.isEmpty() && !limpia.startsWith("#")) {
                    utiles.add(limpia);
                }
            }
            return String.join("\n", utiles);
        } catch (IOException ignored) {
            return "";
        }
    }

    private static void imprimirErroresSemanticos(List<SemanticErrorInfo> errores) {
        System.out.println("Total de errores semanticos encontrados: " + errores.size());
        int n = 1;
        for (SemanticErrorInfo e : errores) {
            System.out.println("  Error semantico " + n + ":");
            System.out.println("    Linea: " + e.line);
            System.out.println("    Columna: " + e.column);
            System.out.println("    Descripcion: " + e.descripcion);
            n++;
        }
        System.out.println("No se genero la traduccion: una consulta con errores semanticos no se traduce.");
    }

    private static void imprimirResultadoSemantico(SyntaxResult r) {
        System.out.println("\nResultado del analisis semantico:");
        if (!r.erroresSemanticos.isEmpty()) {
            imprimirErroresSemanticos(r.erroresSemanticos);
        } else {
            System.out.println("Analisis semantico exitoso.");
            System.out.println("Tabla de simbolos:");
            System.out.println(r.tablaSimbolos);
            System.out.println("SQL estandar traducido:");
            System.out.println(r.sqlTraducido);
        }
    }

    private static void imprimirTablaTokens(List<TokenInfo> tokens) {
        System.out.println("+----------------------+----------------------+--------+---------+------------------------------+");
        System.out.println("| TOKEN                | LEXEMA               | LINEA  | COLUMNA | DESCRIPCION                  |");
        System.out.println("+----------------------+----------------------+--------+---------+------------------------------+");

        for (TokenInfo t : tokens) {
            System.out.printf("| %-20s | %-20s | %-6d | %-7d | %-28s |%n",
                    recortar(t.token, 20),
                    recortar(t.lexema, 20),
                    t.line,
                    t.col,
                    recortar(descripcionToken(t.token), 28));
        }

        System.out.println("+----------------------+----------------------+--------+---------+------------------------------+");
    }

    private static String descripcionToken(String token) {
        switch (token) {
            case "SELECCIONAR": return "Palabra reservada SELECT";
            case "DE": return "Palabra reservada FROM";
            case "DONDE": return "Palabra reservada WHERE";
            case "IDENTIFICADOR": return "Nombre de tabla o campo";
            case "NUMERO": return "Literal numerico";
            case "COMA": return "Separador de lista";
            case "MAYOR": return "Operador mayor que";
            case "IGUAL": return "Operador de igualdad";
            default: return "Token reconocido por lexer";
        }
    }

    private static String recortar(String s, int max) {
        if (s == null) {
            return "";
        }
        if (s.length() <= max) {
            return s;
        }
        return s.substring(0, Math.max(0, max - 3)) + "...";
    }

    private static List<Path> listarTxt(String dir) {
        try {
            Path base = Path.of(dir);
            if (!Files.exists(base) || !Files.isDirectory(base)) {
                return new ArrayList<>();
            }
            return Files.list(base)
                    .filter(p -> p.getFileName().toString().toLowerCase().endsWith(".txt"))
                    .sorted(Comparator.comparing(p -> p.getFileName().toString()))
                    .collect(Collectors.toList());
        } catch (IOException e) {
            return new ArrayList<>();
        }
    }

    private static String leerConsulta(Path archivo) {
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            for (String l : lineas) {
                String limpia = l.trim();
                if (!limpia.isEmpty() && !limpia.startsWith("#") && !limpia.startsWith("--")) {
                    return limpia;
                }
            }
        } catch (IOException ignored) {
        }
        return "";
    }

    private static String extraerTokenInvalido(String raw) {
        Matcher m = TOKEN_INVALIDO_PATTERN.matcher(raw);
        if (m.find()) {
            return m.group(1);
        }
        return "(no identificado)";
    }

    private static void imprimirErroresLexicos(List<LexError> errores) {
        for (LexError e : errores) {
            System.out.println("- Línea " + e.line + ", Columna " + e.col + ": " + e.descripcion);
        }
    }

    private static void imprimirErroresSintacticos(List<ParserErrorListener.SyntaxErrorInfo> errores) {
        if (errores == null || errores.isEmpty()) {
            System.out.println("Error sintáctico no especificado.");
            return;
        }

        System.out.println("Total de errores sintacticos encontrados: " + errores.size());
        int n = 1;
        for (ParserErrorListener.SyntaxErrorInfo error : errores) {
            System.out.println("  Error sintactico " + n + ":");
            System.out.println("    Linea: " + error.line);
            System.out.println("    Columna: " + error.column);
            System.out.println("    Token encontrado: " + error.tokenEncontrado);
            System.out.println("    Token esperado: " + error.tokenEsperado);
            System.out.println("    Explicacion: " + error.explicacion);
            n++;
        }
        System.out.println("No se genero el arbol sintactico: una consulta con errores de sintaxis no tiene arbol valido.");
    }

    private static void imprimirResultadoSintactico(SyntaxResult sintactico) {
        System.out.println("Resultado del analisis sintactico:");
        if (sintactico == null) {
            System.out.println("Error: no se pudo ejecutar el analisis sintactico.");
            return;
        }

        if (sintactico.exito) {
            System.out.println("Análisis sintáctico exitoso.");
            System.out.println("Arbol sintactico personalizado:");
            System.out.println(sintactico.arbol);
            imprimirResultadoSemantico(sintactico);
        } else {
            System.out.println("Error sintactico.");
            imprimirErroresSintacticos(sintactico.errores);
        }
    }
}