# ESPSQL — Decisiones de diseño

## Alcance
El compilador recibe un programa en ESPSQL y produce la consulta equivalente en SQL estándar, en texto plano.
Incluye análisis léxico, sintáctico y semántico y traducción dirigida por sintaxis. Por indicación del
profesor no hay optimización de código ni generación de código de bajo nivel.

## Herramientas
- **ANTLR4 4.13.0** genera el lexer, el parser (algoritmo ALL(*)) y las clases base del patrón Visitor.
- **Java** (JDK 11 o superior) para el código propio. No se usan otras dependencias.

## Manejo de errores
- Cada fase acumula todos sus errores y reporta línea, columna y descripción en español.
- El pipeline se detiene en la primera fase que falla.
- En el parser se aprovecha la recuperación de ANTLR (modo pánico y corrección a nivel de frase).

## Tabla de símbolos
- Catálogo en memoria: tablas, columnas, tipos y restricciones.
- El catálogo inicial (`data/esquema_semantico.json`) se carga una vez y no se modifica; cada programa
  trabaja sobre una copia, así sus `crear tabla` no afectan a otros programas.
- Los nombres se comparan sin distinguir mayúsculas.
- Si una tabla no existe se omiten las validaciones de sus columnas para no reportar falsos positivos.

## Validaciones semánticas
Tabla inexistente o duplicada, columna inexistente, duplicada o ambigua, tipo incompatible, número de valores
incorrecto en `insertar`, columna repetida en la lista de `insertar`, `nulo` en columna `no nulo` o clave
primaria, más de una clave primaria y `suma`/`promedio` sobre columnas no numéricas.

## Compatibilidad de tipos

| Columna | Acepta literales |
|---|---|
| entero, grande, pequeno, mediano, decimal, flotante, doble, dinero | números (incluidos hexadecimales) |
| texto, caracter, largo | cadenas |
| booleano | verdadero, falso |
| fecha, hora, marca_tiempo, datetime | cadenas |
| json, uuid | cadenas |
| binario | cadenas y números |
| cualquiera | nulo |

El operador `parecido` exige una columna de texto. Dos columnas son comparables si pertenecen a la misma
categoría, o si una es de texto y la otra de fecha, json, uuid o binario.

## Traducción
- Las cadenas se emiten con comillas simples; `!=` se traduce como `<>`.
- `texto` → `VARCHAR(255)`, `caracter` → `CHAR(1)`, `dinero` → `DECIMAL(19,4)`,
  `doble` → `DOUBLE PRECISION`, `mediano` → `INT`, `uuid` → `CHAR(36)`.
- En `insertar` se omite el alias de la tabla.
- `mostrar tabla x` se traduce como una consulta a `information_schema.columns`, porque `DESCRIBE` no es
  SQL estándar.

## Restricciones del lenguaje
- No se admiten nombres calificados (`tabla.columna`); en un `join` las columnas repetidas son ambiguas.
- No se verifica que las columnas de `seleccionar` y `tener` estén en `agrupar por`.
- `tener` solo admite condiciones sobre columnas, no funciones de agregación.
- `clave_extranjera` se traduce como `FOREIGN KEY` sin cláusula `REFERENCES`.
- Los literales hexadecimales se emiten sin cambios.
