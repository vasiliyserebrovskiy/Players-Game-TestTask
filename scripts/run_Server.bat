@echo off
cd /d "%~dp0"
cd /d ..\

set MAVEN_OPTS=-Xmx64m


start "Server" cmd /k mvn clean compile exec:java -Dexec.mainClass=com.sitool.ServerApp

timeout /t 2
start "Player2" cmd /k mvn compile exec:java -Dexec.mainClass=com.sitool.Player2App

timeout /t 2
start "Player1" cmd /k mvn compile exec:java -Dexec.mainClass=com.sitool.Player1App

