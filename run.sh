#!/bin/bash

# Airline Reservation System - Cross Platform Runner
# BIOP2210 - Object Oriented Programming II

echo "=== Airline Reservation System ==="
echo "Student: Relebohile Sekutlu"
echo "Course: BIOP2210"
echo "=================================="

# Check Java version
echo "Checking Java version..."
java -version

# Check if PostgreSQL is running (optional - will use embedded mode if not available)
echo "Checking PostgreSQL connection..."

# Set database URL based on availability
export DB_URL="jdbc:postgresql://localhost:5432/airline_reservation"
export DB_USER="relebohile"
export DB_PASSWORD="password1"

echo "Starting application..."
echo "Database URL: $DB_URL"

# Run the application
./mvnw clean javafx:run

echo "Application finished."