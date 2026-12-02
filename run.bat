```bat
@echo off
cd /d "%~dp0"

java --module-path "C:\javafx-sdk-27.0.1.1\lib" --add-modules javafx.controls TaskManagerGUI

pause
```