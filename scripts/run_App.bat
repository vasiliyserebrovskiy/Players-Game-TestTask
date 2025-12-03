@echo off
cd /d "%~dp0"
cd /d ..\

call mvn clean compile exec:java -Dexec.mainClass="com.sitool.App"
pause