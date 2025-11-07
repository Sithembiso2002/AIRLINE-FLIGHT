package com.example.airlinereservationsystem;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public final class DatabaseConnection {
    private static final Logger LOGGER = Logger.getLogger(DatabaseConnection.class.getName());
    private static final String URL = "jdbc:postgresql://localhost:5432/airline_reservation";
    private static final String USER = "relebohile";
    private static final String PASSWORD = "password1";

    private static Connection connection;

    private DatabaseConnection() { }

    public static Connection getConnection() throws SQLException {
        try {
            if (connection == null || connection.isClosed()) {
                Class.forName("org.postgresql.Driver");
                connection = DriverManager.getConnection(URL, USER, PASSWORD);
                LOGGER.info("Database connection established successfully");
            }
            return connection;
        } catch (ClassNotFoundException e) {
            LOGGER.log(Level.SEVERE, "PostgreSQL driver not found", e);
            throw new SQLException("Database driver not found: " + e.getMessage(), e);
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Failed to establish database connection", e);
            throw new SQLException("Database connection failed: " + e.getMessage(), e);
        }
    }
    
    public static void closeConnection() {
        try {
            if (connection != null && !connection.isClosed()) {
                connection.close();
                LOGGER.info("Database connection closed successfully");
            }
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Error closing database connection", e);
        }
    }

    public static void setupDatabase() throws SQLException {
        try (Connection conn = getConnection(); Statement stmt = conn.createStatement()) {
            
            LOGGER.info("Starting database setup...");
            
            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS customers (
                    cust_id SERIAL PRIMARY KEY,
                    cust_name TEXT NOT NULL,
                    father_name TEXT,
                    gender TEXT,
                    dob DATE,
                    address TEXT,
                    tel_no TEXT,
                    profession TEXT,
                    concession TEXT
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS fleet (
                    fleet_id SERIAL PRIMARY KEY,
                    no_aircraft TEXT,
                    club_pre_capacity INT,
                    eco_capacity INT,
                    engine_type TEXT,
                    cruise_speed TEXT,
                    air_length TEXT,
                    wing_span TEXT
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS flights (
                    flight_code SERIAL PRIMARY KEY,
                    flight_name TEXT NOT NULL,
                    class_code TEXT,
                    total_eco_seats INT,
                    total_exe_seats INT,
                    fleet_id INT REFERENCES fleet(fleet_id)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS fare (
                    fare_id SERIAL PRIMARY KEY,
                    route_code TEXT,
                    source_place TEXT,
                    via TEXT,
                    dest_place TEXT,
                    depart_time TIMESTAMP,
                    arrival_time TIMESTAMP,
                    flight_code INT REFERENCES flights(flight_code),
                    class_code TEXT,
                    fare NUMERIC(10,2)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS reservations (
                    res_id SERIAL PRIMARY KEY,
                    cust_id INT REFERENCES customers(cust_id),
                    flight_code INT REFERENCES flights(flight_code),
                    seat_class TEXT,
                    seat_no INT,
                    confirmed BOOLEAN
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS cancellations (
                    cancel_id SERIAL PRIMARY KEY,
                    res_id INT REFERENCES reservations(res_id),
                    seat_class TEXT,
                    refund_amount NUMERIC(10,2)
                )
            """);

            stmt.executeUpdate("""
                CREATE TABLE IF NOT EXISTS waiting_list (
                    wait_id SERIAL PRIMARY KEY,
                    flight_code INT REFERENCES flights(flight_code),
                    cust_id INT REFERENCES customers(cust_id),
                    seat_class TEXT,
                    waiting_no INT,
                    travel_date DATE
                )
            """);
            
            insertSampleData(conn);
            LOGGER.info("Database setup completed successfully!");
            
        } catch (SQLException e) {
            LOGGER.log(Level.SEVERE, "Database setup failed", e);
            throw new SQLException("Failed to setup database: " + e.getMessage(), e);
        }
    }
    
    private static void insertSampleData(Connection conn) {
        try {
            String checkFlights = "SELECT COUNT(*) FROM flights";
            try (PreparedStatement ps = conn.prepareStatement(checkFlights);
                 ResultSet rs = ps.executeQuery()) {
                
                if (rs.next() && rs.getInt(1) == 0) {
                    String insertFlight = "INSERT INTO flights (flight_name, class_code, total_eco_seats, total_exe_seats) VALUES (?, ?, ?, ?)";
                    try (PreparedStatement insertPs = conn.prepareStatement(insertFlight)) {
                        String[][] flights = {
                            {"AI101", "BOTH", "150", "30"},
                            {"AI102", "BOTH", "180", "20"},
                            {"AI103", "ECO", "200", "0"},
                            {"AI104", "BOTH", "160", "40"},
                            {"AI105", "BOTH", "140", "25"}
                        };
                        
                        for (String[] flight : flights) {
                            insertPs.setString(1, flight[0]);
                            insertPs.setString(2, flight[1]);
                            insertPs.setInt(3, Integer.parseInt(flight[2]));
                            insertPs.setInt(4, Integer.parseInt(flight[3]));
                            insertPs.executeUpdate();
                        }
                        LOGGER.info("Sample flight data inserted successfully");
                    }
                }
            }
        } catch (SQLException e) {
            LOGGER.log(Level.WARNING, "Failed to insert sample data", e);
        }
    }
}
