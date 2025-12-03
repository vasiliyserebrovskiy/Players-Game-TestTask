@echo off

REM Go to the root of the project, where lies pom.xml
cd /d ..\

REM check Maven
where mvn >nul 2>&1
IF %ERRORLEVEL% NEQ 0 (
    echo Maven has not been found! Make sure that it is installed and added to the PATH.
    pause
    exit /b 1
)

echo Compiling project...
mvn compile
IF %ERRORLEVEL% NEQ 0 (
    echo Compilation error.
    pause
    exit /b 1
)

echo Launching the app......
java -cp target\classes com.sitool.App > "%PROJECT_ROOT%\run.log" 2>&1
notepad "%PROJECT_ROOT%\run.log"
IF %ERRORLEVEL% NEQ 0 (
    echo Application launch error.
    pause
    exit /b 1
)


echo The program is completed.
pause