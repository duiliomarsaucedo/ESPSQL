package pruebas;

import main.Main;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * Suite de pruebas: procesa cada archivo de entrada de tests/ y escribe en
 * tests/salidas/ la salida completa (.salida.txt) y, cuando la consulta se
 * traduce, el SQL estándar resultante (.sql.txt).
 */
public final class TestRunner {

    private TestRunner() {}

    /** Carpeta de entrada y fases en las que se espera que termine cada caso. */
    private static final String[][] SUITES = {
        {"validos", "TRADUCIDO"},
        {"invalidos", "LEXICO,SINTACTICO"},
        {"semanticos_validos", "TRADUCIDO"},
        {"semanticos_invalidos", "SEMANTICO"},
    };

    /** @return true si todos los casos terminaron en la fase esperada. */
    public static boolean ejecutar() {
        List<String> resumen = new ArrayList<>();
        int total = 0;
        int aprobadas = 0;
        try {
            for (String[] suite : SUITES) {
                Path entrada = Path.of("tests", suite[0]);
                Path salida = Path.of("tests", "salidas", suite[0]);
                Files.createDirectories(salida);
                List<Path> archivos;
                try (Stream<Path> s = Files.list(entrada)) {
                    archivos = s.filter(p -> p.toString().endsWith(".txt")).sorted()
                            .collect(Collectors.toList());
                }
                for (Path archivo : archivos) {
                    String base = archivo.getFileName().toString().replaceFirst("\\.txt$", "");
                    PrintStream consola = System.out;
                    ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                    Main.ResultadoArchivo r;
                    try {
                        System.setOut(new PrintStream(buffer, true, "UTF-8"));
                        r = Main.procesarArchivo(archivo);
                    } finally {
                        System.setOut(consola);
                    }
                    Files.write(salida.resolve(base + ".salida.txt"), buffer.toByteArray());
                    if (r.sql != null) {
                        Files.write(salida.resolve(base + ".sql.txt"),
                                (r.sql + "\n").getBytes(StandardCharsets.UTF_8));
                    }
                    boolean ok = List.of(suite[1].split(",")).contains(r.fase);
                    total++;
                    if (ok) {
                        aprobadas++;
                    }
                    String detalle = r.sql != null ? "traducido"
                            : r.errores + " error(es) en fase " + r.fase;
                    resumen.add((ok ? "[OK]    " : "[FALLA] ") + suite[0] + "/" + base + " -> " + detalle);
                }
            }
            resumen.add("");
            resumen.add("Pruebas aprobadas: " + aprobadas + " de " + total);
            Files.write(Path.of("tests", "salidas", "resumen.txt"), resumen, StandardCharsets.UTF_8);
        } catch (IOException e) {
            System.out.println("No se pudo ejecutar la suite de pruebas: " + e.getMessage());
            return false;
        }
        resumen.forEach(System.out::println);
        return total > 0 && aprobadas == total;
    }
}
