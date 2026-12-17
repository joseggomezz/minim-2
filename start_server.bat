@echo off
REM Arranca Exam Rush en Windows (igual que start_server.sh)
cd /d "%~dp0backend"
if "%SERVER_PORT%"=="" set SERVER_PORT=8080
if "%DB_NAME%"=="" set DB_NAME=examrush
if "%DB_USER%"=="" set DB_USER=examrush
if "%DB_PASS%"=="" set DB_PASS=examrush
echo === Exam Rush Backend === Puerto %SERVER_PORT%
echo Web: http://localhost:%SERVER_PORT%/   Swagger: http://localhost:%SERVER_PORT%/swagger/
mvn clean compile exec:java
