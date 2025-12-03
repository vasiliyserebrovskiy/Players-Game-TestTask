@echo off
cd /d "%~dp0"
cd /d ..\
set MAVEN_OPTS=-Xmx128m
call mvn clean compile exec:java -Dexec.mainClass="com.sitool.Player1App"
pause