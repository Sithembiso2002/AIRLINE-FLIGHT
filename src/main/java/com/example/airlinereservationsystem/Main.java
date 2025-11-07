package com.example.airlinereservationsystem;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Main extends Application {
    private static final Logger LOGGER = Logger.getLogger(Main.class.getName());
    
    @Override
    public void start(Stage stage) {
        try {
            // Create tables automatically with exception handling
            DatabaseConnection.setupDatabase();
            LOGGER.info("Database setup completed successfully");

            // Load the dashboard directly (skip login for demo)
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/airlinereservationsystem/dashboard.fxml"));
            Scene scene = new Scene(loader.load(), 1000, 700);
            
            stage.setTitle("Airline Reservation System - BIOP2210");
            stage.setScene(scene);
            stage.setResizable(true);
            stage.show();
            
            LOGGER.info("Application started successfully");
            
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to start application", e);
            showErrorDialog("Application Error", "Failed to start the application: " + e.getMessage());
            System.exit(1);
        }
    }
    
    private void showErrorDialog(String title, String message) {
        try {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(title);
            alert.setHeaderText("Application Startup Error");
            alert.setContentText(message);
            alert.showAndWait();
        } catch (Exception e) {
            LOGGER.log(Level.SEVERE, "Failed to show error dialog", e);
            System.err.println("Critical Error: " + message);
        }
    }

    public static void main(String[] args) {
        try {
            launch(args);
        } catch (Exception e) {
            Logger.getLogger(Main.class.getName()).log(Level.SEVERE, "Application launch failed", e);
            System.exit(1);
        }
    }
}
