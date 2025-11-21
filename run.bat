@echo off
REM Airline Reservation System - Windows Runner
REM BIOP2210 - Object Oriented Programming II

echo === Airline Reservation System ===
echo Student: Relebohile Sekutlu
echo Course: BIOP2210
echo ==================================

REM Check Java version
echo Checking Java version...
java -version

REM Set database connection
set DB_URL=jdbc:postgresql://localhost:5432/airline_reservation
set DB_USER=relebohile
set DB_PASSWORD=password1

echo Starting application...
echo Database URL: %DB_URL%

REM Run the application
mvnw.cmd clean javafx:run

echo Application finished.
pause