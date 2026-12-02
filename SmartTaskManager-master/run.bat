
@echo off
title Smart Task Manager
cd /d "D:\EXTRAS\Projects\STM"

echo Compiling Smart Task Manager...
echo.

javac --module-path "C:\javafx-sdk-27.0.1.1\lib" --add-modules javafx.controls Task.java TaskManagerGUI.java

if errorlevel 1 (
    echo.
    echo Compilation failed.
    pause
    exit /b 1
)

echo.
echo Starting Smart Task Manager...

java --module-path "C:\javafx-sdk-27.0.1.1\lib" --add-modules javafx.controls TaskManagerGUI

if errorlevel 1 pause
