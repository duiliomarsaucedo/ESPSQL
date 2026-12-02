/**
 * SqlEspParser.g4 - VERSIÓN 2.0 COMPLETA
 * 
 * Parser para SQL en español con soporte DML, DDL, operaciones avanzadas
 * Fase 8 & 9 de desarrollo
 */

parser grammar SqlEspParser;

options {
    tokenVocab = SqlEspLexer;
}

// ====== PUNTO DE ENTRADA ======
programa
    : sentencia* EOF
    ;

// ====== SENTENCIAS PRINCIPALES ======
sentencia
    : seleccion
    | insercion
    | actualizacion
    | eliminacion
    | creacion
    | mostrarStmt
    ;

// ====== SELECT ======
seleccion
    : SELECCIONAR (DISTINTO)? listaCampos
      DE tabla
      (uniones)*
      (dondeClause)?
      (agruparClause)?
      (ordenarClause)?
      (limitarClause)?
    ;

listaCampos
    : campo (COMA campo)*
    ;

campo
    : MULTIPLICAR
    | IDENTIFICADOR (COMO_ALIAS IDENTIFICADOR)?
    | funcionAgregacion
    ;

funcionAgregacion
    : (SUMA | CONTAR | PROMEDIO | MINIMO | MAXIMO | CONCA | LONGITUD | SUPERIOR | INFERIOR | REDONDEAR | ABSOLUTO)
      PARIZQ IDENTIFICADOR PARDER
    ;

tabla
    : IDENTIFICADOR (COMO_ALIAS IDENTIFICADOR)?
    ;

uniones
    : (UNIR_INTERNO | UNIR_IZQUIERDA | UNIR_DERECHA | UNIR_EXTERNO | UNIR_CRUZADO | UNIR)
      tabla
      (ES IDENTIFICADOR IGUAL IDENTIFICADOR)?
    ;

dondeClause
    : DONDE condicion
    ;

condicion
    : condicionOr
    ;

condicionOr
    : condicionAnd (O condicionAnd)*
    ;

condicionAnd
    : condicionSimple (Y condicionSimple)*
    ;

condicionSimple
    : NO? condicionBase
    ;

condicionBase
    : IDENTIFICADOR operador valor
    | IDENTIFICADOR ENTRE valor Y valor
    | IDENTIFICADOR EN PARIZQ listaValores PARDER
    | IDENTIFICADOR COMO (STRING | STRING_SIMPLE)
    | IDENTIFICADOR ES NULO
    | IDENTIFICADOR NO ES NULO
    | PARIZQ condicion PARDER
    ;

operador
    : IGUAL | MAYOR | MENOR | MAYORIGUAL | MENORIGUAL | DIFERENTE
    ;

valor
    : NUMERO | STRING | STRING_SIMPLE | NUMERO_HEX | IDENTIFICADOR | NULO | VERDADERO | FALSO
    ;

listaValores
    : valor (COMA valor)*
    ;

agruparClause
    : AGRUPAR POR listaAgrupacion (TENER condicion)?
    ;

listaAgrupacion
    : IDENTIFICADOR (COMA IDENTIFICADOR)*
    ;

ordenarClause
    : ORDENAR POR listaOrdenamiento
    ;

listaOrdenamiento
    : ordenamiento (COMA ordenamiento)*
    ;

ordenamiento
    : IDENTIFICADOR (ASCENDENTE | DESCENDENTE)?
    ;

limitarClause
    : LIMITAR NUMERO (SALTAR NUMERO)?
    ;

// ====== INSERT ======
insercion
    : INSERTAR EN tabla (PARIZQ listaColumnas PARDER)?
      VALORES listaValoresInsert
    ;

listaColumnas
    : IDENTIFICADOR (COMA IDENTIFICADOR)*
    ;

listaValoresInsert
    : PARIZQ listaValoresIndividuales PARDER (COMA PARIZQ listaValoresIndividuales PARDER)*
    ;

listaValoresIndividuales
    : valorInsert (COMA valorInsert)*
    ;

valorInsert
    : NUMERO | STRING | STRING_SIMPLE | NUMERO_HEX | NULO | VERDADERO | FALSO
    ;

// ====== UPDATE ======
actualizacion
    : ACTUALIZAR tabla ASIGNAR listaAsignaciones (dondeClause)?
    ;

listaAsignaciones
    : asignacion (COMA asignacion)*
    ;

asignacion
    : IDENTIFICADOR IGUAL valor
    ;

// ====== DELETE ======
eliminacion
    : ELIMINAR DE tabla (dondeClause)?
    ;

// ====== CREATE TABLE ======
creacion
    : CREAR TABLA tabla PARIZQ listaColumnasDefinicion PARDER
    ;

listaColumnasDefinicion
    : definicionColumna (COMA definicionColumna)*
    ;

definicionColumna
    : IDENTIFICADOR tipoData (restriccionesCampo)*
    ;

tipoData
    : ENTERO | GRANDE | PEQUENO | MEDIANO | DECIMAL | FLOTANTE | DOBLE
    | DINERO | TEXTO | CARACTER | LARGO | FECHA | HORA | MARCA_TIEMPO
    | DATETIME | BOOLEANO | JSON | UUID | BINARIO
    ;

restriccionesCampo
    : NO NULO | UNICO | CLAVE_PRIMARIA | CLAVE_EXTRANJERA
    ;

// ====== SHOW ======
mostrarStmt
    : MOSTRAR TABLA tabla
    | MOSTRAR tabla
    ;
