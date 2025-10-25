@echo off
echo ========================================
echo Compilando TUKI - Gestor de Productos
echo ========================================
echo.

cd src

javac -encoding UTF-8 tuki/excepciones/*.java
javac -encoding UTF-8 tuki/productos/*.java
javac -encoding UTF-8 tuki/pedidos/*.java
javac -encoding UTF-8 tuki/servicios/*.java
javac -encoding UTF-8 tuki/Main.java

if %errorlevel% equ 0 (
    echo.
    echo ========================================
    echo Compilacion exitosa!
    echo ========================================
    echo.
    echo Para ejecutar el programa use: ejecutar.bat
) else (
    echo.
    echo ========================================
    echo ERROR en la compilacion
    echo ========================================
)

cd ..
pause
