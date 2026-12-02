@echo off
setlocal
chcp 65001 >nul <nul

REM ================================================================
REM ESPSQL - Genera el lexer/parser, compila y ejecuta el menu.
REM Usa rutas relativas, asi funciona aunque la carpeta tenga espacios.
REM Las herramientas usan "<nul" para no consumir la entrada estandar.
REM   ejecutar.bat                    menu interactivo
REM   ejecutar.bat ruta\archivo.txt   procesa un archivo (ruta relativa al proyecto)
REM   ejecutar.bat --pruebas          corre la suite y escribe tests\salidas
REM ================================================================

cd /d "%~dp0"
set "ANTLR_JAR=antlr\antlr-4.13.0-complete.jar"

echo.
echo ===============================================================
echo   ESPSQL - Compilador Academico SQL en Espanol (ANTLR4)
echo ===============================================================
echo.

where java >nul 2>nul <nul
if errorlevel 1 goto sin_jdk
where javac >nul 2>nul <nul
if errorlevel 1 goto sin_jdk
if not exist "%ANTLR_JAR%" (
    echo [ERROR] No se encontro %ANTLR_JAR%
    goto fallo
)

echo [1/4] Limpiando carpetas generated y out...
if exist generated rmdir /s /q generated
if exist out rmdir /s /q out
mkdir generated
mkdir out

echo [2/4] Generando Lexer y Parser con ANTLR4...
pushd grammar
java -jar "..\%ANTLR_JAR%" -Dlanguage=Java -visitor -no-listener -package generated -o ..\generated SqlEspLexer.g4 SqlEspParser.g4 <nul
if errorlevel 1 (
    popd
    echo [ERROR] Fallo la generacion ANTLR.
    goto fallo
)
popd

echo [3/4] Compilando clases Java (UTF-8)...
javac -encoding UTF-8 -Xlint:none -cp "%ANTLR_JAR%" -d out generated\*.java src\lexer\*.java src\main\*.java src\parser\*.java src\pruebas\*.java src\semantic\*.java src\utils\*.java src\visitor\*.java <nul
if errorlevel 1 (
    echo [ERROR] Fallo la compilacion.
    goto fallo
)

echo [4/4] Ejecutando aplicacion principal...
echo.
java -Dfile.encoding=UTF-8 -cp "%ANTLR_JAR%;out" main.Main %*
if errorlevel 1 goto fallo

endlocal
exit /b 0

:sin_jdk
echo [ERROR] No se encontro "java" o "javac" en el PATH.
echo Instala un JDK 11 o superior y agrega su carpeta bin al PATH.

:fallo
echo.
pause
endlocal
exit /b 1
