/**
 * SqlEspLexer.g4 - VERSIÓN 2.0 COMPLETA
 * 
 * Lexer para SQL en español con 150+ tokens
 * Fase 8 & 9 de desarrollo - Soporte SQL completo
 */

lexer grammar SqlEspLexer;

// ====== DML: Data Manipulation Language ======
SELECCIONAR : 'seleccionar' | 'select';
INSERTAR : 'insertar' | 'insert';
ACTUALIZAR : 'actualizar' | 'update';
ELIMINAR : 'eliminar' | 'delete';

// ====== DDL: Data Definition Language ======
CREAR : 'crear' | 'create';
TABLA : 'tabla' | 'table';
VISTA : 'vista' | 'view';
INDICE : 'indice' | 'index';
ALTERAR : 'alterar' | 'alter';
COLUMNA : 'columna' | 'column';

// ====== CLÁUSULAS PRINCIPALES ======
DE : 'de' | 'from';
DONDE : 'donde' | 'where';
EN : 'en' | 'into' | 'in';
VALORES : 'valores' | 'values';
ASIGNAR : 'asignar' | 'set';

// ====== OPERACIONES AVANZADAS ======
DISTINTO : 'distinto' | 'distinct';
AGRUPAR : 'agrupar' | 'group';
POR : 'por' | 'by';
TENER : 'tener' | 'having';
ORDENAR : 'ordenar' | 'order';
ASCENDENTE : 'ascendente' | 'asc';
DESCENDENTE : 'descendente' | 'desc';
LIMITAR : 'limitar' | 'limit';
SALTAR : 'saltar' | 'offset';

// ====== JOINS ======
UNIR : 'unir' | 'join';
UNIR_INTERNO : 'unir_interno' | 'inner_join';
UNIR_IZQUIERDA : 'unir_izquierda' | 'left_join';
UNIR_DERECHA : 'unir_derecha' | 'right_join';
UNIR_EXTERNO : 'unir_externo' | 'full_join';
UNIR_CRUZADO : 'unir_cruzado' | 'cross_join';

// ====== OPERADORES LÓGICOS ======
Y : 'y' | 'and';
O : 'o' | 'or';
NO : 'no' | 'not';

// ====== OPERADORES DE COMPARACIÓN ======
IGUAL : '=';
MAYOR : '>';
MENOR : '<';
MAYORIGUAL : '>=';
MENORIGUAL : '<=';
DIFERENTE : '!=' | '<>';

// ====== OPERADORES ARITMÉTICOS ======
MAS : '+';
MENOS : '-';
MULTIPLICAR : '*';
DIVIDIR : '/';
MODULO : '%';

// ====== OPERADORES AVANZADOS ======
ENTRE : 'entre' | 'between';
// FIX: 'como' colisionaba con COMO_ALIAS ('como'|'as'). ANTLR desempata
// coincidencias de igual longitud por orden de declaración, y como COMO
// estaba antes, 'como' SIEMPRE se tokenizaba como COMO y el alias
// ("seleccionar nombre como n") nunca funcionaba. 'como' se deja solo
// para el alias (uso más frecuente); LIKE usa 'parecido'.
COMO : 'parecido' | 'like';
ES : 'es' | 'is';
NULO : 'nulo' | 'null';
EXISTIR : 'existir' | 'exists';

// ====== FUNCIONES DE AGREGACIÓN ======
SUMA : 'suma' | 'sum';
CONTAR : 'contar' | 'count';
PROMEDIO : 'promedio' | 'avg' | 'average';
MINIMO : 'minimo' | 'min';
MAXIMO : 'maximo' | 'max';
CONCA : 'concatenar' | 'concat';
LONGITUD : 'longitud' | 'length' | 'len';
SUPERIOR : 'superior' | 'upper' | 'ucase';
INFERIOR : 'inferior' | 'lower' | 'lcase';
REDONDEAR : 'redondear' | 'round';
ABSOLUTO : 'absoluto' | 'abs';

// ====== TIPOS DE DATOS ======
ENTERO : 'entero' | 'integer' | 'int';
GRANDE : 'grande' | 'bigint';
PEQUENO : 'pequeno' | 'smallint';
MEDIANO : 'mediano' | 'mediumint';
DECIMAL : 'decimal' | 'numeric';
FLOTANTE : 'flotante' | 'float' | 'real';
DOBLE : 'doble' | 'double';
DINERO : 'dinero' | 'money';
TEXTO : 'texto' | 'varchar' | 'string';
CARACTER : 'caracter' | 'char';
LARGO : 'largo' | 'longtext' | 'text';
FECHA : 'fecha' | 'date';
HORA : 'hora' | 'time';
MARCA_TIEMPO : 'marca_tiempo' | 'timestamp';
DATETIME : 'datetime';
BOOLEANO : 'booleano' | 'boolean' | 'bit';
JSON : 'json';
UUID : 'uuid';
BINARIO : 'binario' | 'blob' | 'binary';

// ====== RESTRICCIONES ======
RESTRICCION : 'restriccion' | 'constraint';
CLAVE_PRIMARIA : 'clave_primaria' | 'primary_key';
CLAVE_EXTRANJERA : 'clave_extranjera' | 'foreign_key';
UNICO : 'unico' | 'unique';

// ====== OTROS ======
MOSTRAR : 'mostrar' | 'show';
USAR : 'usar' | 'use';
COMO_ALIAS : 'como' | 'as';
UNION : 'union';
INTERSECCION : 'interseccion' | 'intersect';
EXCEPTO : 'excepto' | 'except';
TRANSACCION : 'transaccion' | 'transaction';
COMENZAR : 'comenzar' | 'begin';
CONFIRMAR : 'confirmar' | 'commit';
DESHACER : 'deshacer' | 'rollback';
VERDADERO : 'verdadero' | 'true';
FALSO : 'falso' | 'false';

// ====== SÍMBOLOS ======
COMA : ',';
PUNTO_COMA : ';';
PARIZQ : '(';
PARDER : ')';
PUNTO : '.';
CORCHETE_IZQ : '[';
CORCHETE_DER : ']';
AMPERSAND : '&';
PIPE : '|';
ARROBA : '@';
DOS_PUNTOS : ':';

// ====== NÚMEROS ======
// FIX: NUMERO_HEX se declara ANTES de IDENTIFICADOR_INVALIDO. Para "0x1a"
// ambas reglas coinciden en longitud (4 caracteres); ANTLR desempata
// eligiendo la regla declarada primero, así que el orden importa.
NUMERO_HEX : '0x' [0-9a-fA-F]+;
IDENTIFICADOR_INVALIDO : [0-9]+[a-zA-Z_]+[a-zA-Z0-9_]*;
NUMERO : [0-9]+ ('.' [0-9]+)? ([eE] [+-]? [0-9]+)?;

// ====== STRINGS ======
STRING : '"' ('\\"' | ~'"')* '"';
STRING_SIMPLE : '\'' ('\\\'' | ~'\'')* '\'';

// ====== COMENTARIOS ======
COMENTARIO_LINEA : '--' ~[\r\n]* -> skip;
COMENTARIO_BLOQUE : '/*' .*? '*/' -> skip;

// ====== IDENTIFICADORES ======
IDENTIFICADOR : [a-zA-Z_][a-zA-Z0-9_]*;
IDENTIFICADOR_COMILLAS : '`' ~'`'* '`';
IDENTIFICADOR_CORCHETES : '[' ~']'* ']';

// ====== ESPACIOS EN BLANCO ======
WS : [ \t\r\n]+ -> skip;
