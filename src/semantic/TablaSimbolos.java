package semantic;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/**
 * Tabla de símbolos / catálogo del analizador semántico.
 *
 * DECISIÓN DE DISEÑO: como no hay una base de datos real, el catálogo es una
 * estructura en memoria: tablas -> columnas (tipo + restricciones). Los
 * nombres se comparan sin distinguir mayúsculas (como hace SQL con los
 * identificadores sin comillas) pero se conserva la escritura original para
 * mostrarla en los mensajes.
 *
 * El catálogo SEMILLA se carga una sola vez desde data/esquema_semantico.json
 * y NO se modifica nunca. Cada programa analizado trabaja sobre una COPIA
 * (copiar()), de modo que los CREAR TABLA de un programa no "contaminan" el
 * análisis de los siguientes (si no, correr dos veces el mismo ejemplo
 * daría "tabla duplicada").
 */
public class TablaSimbolos {

    public static class Columna {
        public final String nombre;
        /** Nombre canónico del tipo en español: ENTERO, TEXTO, BOOLEANO, ... */
        public final String tipo;
        /** Subconjunto de: NO_NULO, UNICO, CLAVE_PRIMARIA, CLAVE_EXTRANJERA. */
        public final Set<String> restricciones;

        public Columna(String nombre, String tipo, Set<String> restricciones) {
            this.nombre = nombre;
            this.tipo = tipo;
            this.restricciones = restricciones;
        }

        public boolean admiteNulo() {
            return !restricciones.contains("NO_NULO") && !restricciones.contains("CLAVE_PRIMARIA");
        }
    }

    public static class Tabla {
        public final String nombre;
        private final Map<String, Columna> columnas = new LinkedHashMap<>();

        Tabla(String nombre) {
            this.nombre = nombre;
        }

        public List<Columna> getColumnas() {
            return new ArrayList<>(columnas.values());
        }

        public Columna getColumna(String nombreColumna) {
            return columnas.get(clave(nombreColumna));
        }
    }

    private final Map<String, Tabla> tablas = new LinkedHashMap<>();

    private static String clave(String nombre) {
        return nombre.toLowerCase(Locale.ROOT);
    }

    public boolean existeTabla(String nombre) {
        return tablas.containsKey(clave(nombre));
    }

    public Tabla obtenerTabla(String nombre) {
        return tablas.get(clave(nombre));
    }

    public boolean existeColumna(String tabla, String columna) {
        Tabla t = obtenerTabla(tabla);
        return t != null && t.getColumna(columna) != null;
    }

    /** @return el tipo canónico (ENTERO, TEXTO, ...) o null si no existe. */
    public String obtenerTipoColumna(String tabla, String columna) {
        Tabla t = obtenerTabla(tabla);
        if (t == null) {
            return null;
        }
        Columna c = t.getColumna(columna);
        return c == null ? null : c.tipo;
    }

    /**
     * Registra una tabla. Si ya existe NO se sobreescribe y devuelve false.
     * Las columnas repetidas dentro de la lista se ignoran (se queda la
     * primera): el analizador ya reporta ese error por su cuenta.
     */
    public boolean registrarTabla(String nombre, List<Columna> columnas) {
        if (existeTabla(nombre)) {
            return false;
        }
        Tabla t = new Tabla(nombre);
        for (Columna c : columnas) {
            t.columnas.putIfAbsent(clave(c.nombre), c);
        }
        tablas.put(clave(nombre), t);
        return true;
    }

    public TablaSimbolos copiar() {
        TablaSimbolos copia = new TablaSimbolos();
        for (Tabla t : tablas.values()) {
            copia.registrarTabla(t.nombre, t.getColumnas());
        }
        return copia;
    }

    public List<String> nombresTablas() {
        List<String> r = new ArrayList<>();
        for (Tabla t : tablas.values()) {
            r.add(t.nombre);
        }
        return Collections.unmodifiableList(r);
    }

    /** Texto de la tabla de símbolos: una tabla por renglón. */
    public String describir() {
        List<String> filas = new ArrayList<>();
        for (Tabla t : tablas.values()) {
            List<String> cols = new ArrayList<>();
            for (Columna c : t.getColumnas()) {
                cols.add(c.nombre + ":" + c.tipo);
            }
            filas.add("  - " + t.nombre + " (" + String.join(", ", cols) + ")");
        }
        return String.join("\n", filas);
    }

    /**
     * Carga el catálogo semilla. Formato:
     * {"tablas":[{"nombre":"usuarios","columnas":[
     *    {"nombre":"id","tipo":"ENTERO","restricciones":["CLAVE_PRIMARIA"]}]}]}
     */
    @SuppressWarnings("unchecked")
    public static TablaSimbolos cargarDesdeJson(Path archivo) throws IOException {
        String texto = new String(Files.readAllBytes(archivo), StandardCharsets.UTF_8);
        Object raiz = new JsonMinimo(texto).parsear();
        TablaSimbolos catalogo = new TablaSimbolos();
        if (!(raiz instanceof Map)) {
            throw new IOException("El catalogo debe ser un objeto JSON.");
        }
        Object lista = ((Map<String, Object>) raiz).get("tablas");
        if (!(lista instanceof List)) {
            throw new IOException("Falta la lista 'tablas' en el catalogo.");
        }
        for (Object o : (List<Object>) lista) {
            Map<String, Object> t = (Map<String, Object>) o;
            List<Columna> columnas = new ArrayList<>();
            for (Object oc : (List<Object>) t.get("columnas")) {
                Map<String, Object> c = (Map<String, Object>) oc;
                String tipo = String.valueOf(c.get("tipo")).toUpperCase(Locale.ROOT);
                if (!CompatibilidadTipos.tipoValido(tipo)) {
                    throw new IOException("Tipo desconocido en el catalogo: " + tipo);
                }
                Set<String> restr = new LinkedHashSet<>();
                Object lr = c.get("restricciones");
                if (lr instanceof List) {
                    for (Object r : (List<Object>) lr) {
                        restr.add(String.valueOf(r).toUpperCase(Locale.ROOT));
                    }
                }
                columnas.add(new Columna(String.valueOf(c.get("nombre")), tipo, restr));
            }
            catalogo.registrarTabla(String.valueOf(t.get("nombre")), columnas);
        }
        return catalogo;
    }

    /** Parser JSON mínimo (objetos, listas, cadenas, números, booleanos, null). */
    private static class JsonMinimo {
        private final String s;
        private int i = 0;

        JsonMinimo(String s) {
            this.s = s;
        }

        Object parsear() throws IOException {
            Object v = valor();
            espacios();
            if (i != s.length()) {
                throw error("contenido sobrante");
            }
            return v;
        }

        private IOException error(String msg) {
            return new IOException("JSON invalido en la posicion " + i + ": " + msg);
        }

        private void espacios() {
            while (i < s.length() && Character.isWhitespace(s.charAt(i))) {
                i++;
            }
        }

        private Object valor() throws IOException {
            espacios();
            if (i >= s.length()) {
                throw error("fin inesperado");
            }
            char c = s.charAt(i);
            if (c == '{') {
                return objeto();
            }
            if (c == '[') {
                return lista();
            }
            if (c == '"') {
                return cadena();
            }
            if (s.startsWith("true", i)) {
                i += 4;
                return Boolean.TRUE;
            }
            if (s.startsWith("false", i)) {
                i += 5;
                return Boolean.FALSE;
            }
            if (s.startsWith("null", i)) {
                i += 4;
                return null;
            }
            int ini = i;
            while (i < s.length() && "+-.eE0123456789".indexOf(s.charAt(i)) >= 0) {
                i++;
            }
            if (ini == i) {
                throw error("valor inesperado");
            }
            return Double.valueOf(s.substring(ini, i));
        }

        private Map<String, Object> objeto() throws IOException {
            Map<String, Object> m = new LinkedHashMap<>();
            i++;
            espacios();
            if (s.charAt(i) == '}') {
                i++;
                return m;
            }
            while (true) {
                espacios();
                String k = cadena();
                espacios();
                if (s.charAt(i++) != ':') {
                    throw error("se esperaba ':'");
                }
                m.put(k, valor());
                espacios();
                char c = s.charAt(i++);
                if (c == '}') {
                    return m;
                }
                if (c != ',') {
                    throw error("se esperaba ',' o '}'");
                }
            }
        }

        private List<Object> lista() throws IOException {
            List<Object> l = new ArrayList<>();
            i++;
            espacios();
            if (s.charAt(i) == ']') {
                i++;
                return l;
            }
            while (true) {
                l.add(valor());
                espacios();
                char c = s.charAt(i++);
                if (c == ']') {
                    return l;
                }
                if (c != ',') {
                    throw error("se esperaba ',' o ']'");
                }
            }
        }

        private String cadena() throws IOException {
            if (s.charAt(i) != '"') {
                throw error("se esperaba una cadena");
            }
            i++;
            StringBuilder sb = new StringBuilder();
            while (i < s.length() && s.charAt(i) != '"') {
                char c = s.charAt(i++);
                if (c == '\\' && i < s.length()) {
                    char n = s.charAt(i++);
                    switch (n) {
                        case 'n': sb.append('\n'); break;
                        case 't': sb.append('\t'); break;
                        default: sb.append(n);
                    }
                } else {
                    sb.append(c);
                }
            }
            if (i >= s.length()) {
                throw error("cadena sin cerrar");
            }
            i++;
            return sb.toString();
        }
    }
}
