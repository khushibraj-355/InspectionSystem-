@echo off
cd /d "%~dp0"
if not exist out mkdir out
javac -encoding UTF-8 -d out src\app\*.java src\exception\*.java src\model\*.java src\service\*.java
if errorlevel 1 exit /b 1
if "%1"=="test" (
  for %%f in (tests\test*.txt) do (
    echo === %%f ===
    java -cp out app.Main < %%f
  )
) else (
  java -cp out app.Main
)
