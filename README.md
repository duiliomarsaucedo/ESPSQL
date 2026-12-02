# ESPSQL — Compilador Completo

Compilador educativo para **ESPSQL**, un lenguaje de consultas escrito en español. Incluye análisis léxico,
análisis sintáctico con árbol, análisis semántico y traducción a SQL estándar.

## Información del Curso

- **Materia:** Programación de Sistemas de Base 2
- **Institución:** Universidad Autónoma de Tamaulipas
- **Semestre:** 2026-2
- **Profesor:** Dante Adolfo Muñoz Quintero

## Integrantes

| Nombre | Matrícula |
|---|---|
| Frida Fernanda Segoviano Arbona | A2213332211 |
| Carolina Farrera Ramirez | A2213339022 |
| Duilio Alessandro Mar Saucedo | A2213332178 |

## Descripción del Lenguaje

ESPSQL permite consultar, insertar, actualizar, eliminar, crear y mostrar tablas con palabras reservadas en
español. Los programas son archivos `.txt` con una o varias sentencias, sin `;` entre ellas.

**Ejemplo:**

```
crear tabla alumnos (matricula entero clave_primaria, nombre texto no nulo, calificacion decimal)
insertar en alumnos valores (100, 'Carla', 9.2)
seleccionar nombre de alumnos donde calificacion >= 8
```

**Traducción:**

```sql
CREATE TABLE alumnos (
    matricula INT PRIMARY KEY,
    nombre VARCHAR(255) NOT NULL,
    calificacion DECIMAL
);
INSERT INTO alumnos
VALUES (100, 'Carla', 9.2);
SELECT nombre
FROM alumnos
WHERE calificacion >= 8;
```

## Fases del Compilador

1. **Léxico** — tokenización.
2. **Sintáctico** — validación de la gramática y árbol sintáctico.
3. **Semántico** — tabla de símbolos, tipos y referencias.
4. **Generación** — traducción dirigida por sintaxis a SQL estándar.

## Cómo Ejecutar

### Requisitos
- Windows.
- JDK 11 o superior, con `java` y `javac` en el `PATH`. ANTLR ya viene en la carpeta `antlr`.

### Compilar y ejecutar

Descargar el repositorio (**Code → Download ZIP**, y descomprimirlo) o clonarlo. Después, desde la carpeta del
proyecto:

```
REM Menú interactivo (también con doble clic)
.\ejecutar.bat

REM Procesar un archivo (ruta relativa a la carpeta del proyecto)
.\ejecutar.bat tests\semanticos_validos\06_consulta_compleja.txt

REM Ejecutar la suite de pruebas
.\probar.bat
```

### Menú

| Opción | Acción |
|---|---|
| 1 | Casos válidos básicos |
| 2 | Casos con errores léxicos y sintácticos |
| 3 | Consulta escrita por el usuario (una línea) |
| 4 | Casos semánticos válidos |
| 5 | Casos semánticos inválidos |
| 6 | Salir |

## Archivos de Entrada y Salida

| Carpeta | Contenido |
|---|---|
| `tests/validos`, `tests/semanticos_validos` | Entradas correctas |
| `tests/invalidos` | Entradas con errores léxicos y sintácticos |
| `tests/semanticos_invalidos` | Entradas con errores semánticos y de tipo |
| `tests/salidas/**/*.salida.txt` | Salida completa del compilador para cada entrada |
| `tests/salidas/**/*.sql.txt` | SQL estándar generado (solo entradas correctas) |
| `tests/salidas/resumen.txt` | Resultado de la suite |

## Estructura del Proyecto

```
├── README.md, LICENSE, .gitignore
├── ejecutar.bat, probar.bat
├── antlr/        Librería ANTLR 4.13.0
├── grammar/      Gramáticas SqlEspLexer.g4 y SqlEspParser.g4
├── generated/    Código generado por ANTLR (se regenera al ejecutar)
├── src/
│   ├── main/       Punto de entrada y menú
│   ├── utils/      Errores léxicos y sintácticos
│   ├── visitor/    Árbol sintáctico
│   ├── semantic/   Tabla de símbolos, analizador y traductor
│   ├── pruebas/    Suite de pruebas
│   └── lexer/, parser/   Programas de prueba por fase
├── data/         Catálogo semántico inicial
├── tests/        Entradas y salidas
├── examples/     Programas de ejemplo
└── docs/         Informe, diagramas y decisiones de diseño
```

## Tokens Reconocidos

- **Palabras reservadas:** `seleccionar`, `de`, `donde`, `insertar`, `en`, `valores`, `actualizar`, `asignar`,
  `eliminar`, `crear`, `tabla`, `mostrar`, `agrupar`, `por`, `tener`, `ordenar`, `limitar`, entre otras.
- **Operadores:** `=`, `>`, `<`, `>=`, `<=`, `!=`, `<>`, `y`, `o`, `no`, `entre`, `en`, `parecido`.
- **Delimitadores:** `,`, `(`, `)`.
- **Literales:** números, hexadecimales, cadenas, `verdadero`, `falso`, `nulo` e identificadores.

## Reportes de Error

Cada error indica línea, columna y descripción:

```
ERROR: la tabla 'clientes' no existe.
ERROR: tipo de dato incompatible en la columna 'activo' (se esperaba BOOLEANO).
```

## Documentación

En [docs](docs) están el informe de demostración funcional, los diagramas de
[arquitectura](docs/architecture.png) y [gramática](docs/grammar_diagram.png) y las
[decisiones de diseño](docs/design_decisions.md).
