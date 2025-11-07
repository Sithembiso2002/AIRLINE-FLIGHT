package com.example.airlinereservationsystem.controllers;

import com.example.airlinereservationsystem.DatabaseConnection;
import javafx.animation.FadeTransition;
import javafx.animation.Timeline;
import javafx.application.Platform;
import javafx.concurrent.Task;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.util.Duration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class DashboardController {
    @FXML private Label welcomeLabel;
    @FXML private Label statusLabel;
    @FXML private Label connectionLabel;
    @FXML private Label pageLabel;
    @FXML private ProgressBar dbProgressBar;
    @FXML private ProgressIndicator flightProgressIndicator;
    @FXML private Button fadeButton;
    @FXML private ScrollPane bookingsScrollPane;
    @FXML private VBox bookingsContainer;
    @FXML private Button firstPageBtn;
    @FXML private Button prevPageBtn;
    @FXML private Button nextPageBtn;
    @FXML private Button lastPageBtn;
    
    private List<String> bookingData = new ArrayList<>();
    private int currentPage = 1;
    private int itemsPerPage = 5;
    private int totalPages = 1;
    
    @FXML
    public void initialize() {
        try {
            setupProgressIndicators();
            setupFadeAnimation();
            loadBookingData();
            updatePagination();
            testDatabaseConnection();
        } catch (Exception e) {
            showError("Initialization Error", "Failed to initialize dashboard: " + e.getMessage());
        }
    }
    
    private void setupProgressIndicators() {
        // Simulate database connection progress
        Task<Void> dbTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                for (int i = 0; i <= 100; i++) {
                    Thread.sleep(20);
                    updateProgress(i, 100);
                }
                return null;
            }
        };
        
        dbProgressBar.progressProperty().bind(dbTask.progressProperty());
        
        // Simulate flight loading
        Task<Void> flightTask = new Task<Void>() {
            @Override
            protected Void call() throws Exception {
                for (int i = 0; i <= 100; i++) {
                    Thread.sleep(30);
                    updateProgress(i, 100);
                }
                return null;
            }
        };
        
        flightProgressIndicator.progressProperty().bind(flightTask.progressProperty());
        
        new Thread(dbTask).start();
        new Thread(flightTask).start();
    }
    
    private void setupFadeAnimation() {
        // Create fade transition for the fade button
        FadeTransition fadeTransition = new FadeTransition(Duration.seconds(2), fadeButton);
        fadeTransition.setFromValue(1.0);
        fadeTransition.setToValue(0.3);
        fadeTransition.setCycleCount(Timeline.INDEFINITE);
        fadeTransition.setAutoReverse(true);
        fadeTransition.play();
    }
    
    private void loadBookingData() {
        try {
            // Generate dummy booking data for demonstration
            bookingData.clear();
            for (int i = 1; i <= 25; i++) {
                bookingData.add(String.format("Booking #%03d - John Doe - Flight AI%03d - Economy Class", i, 100 + i));
            }
            
            totalPages = (int) Math.ceil((double) bookingData.size() / itemsPerPage);
            displayCurrentPage();
            
        } catch (Exception e) {
            showError("Data Loading Error", "Failed to load booking data: " + e.getMessage());
        }
    }
    
    private void displayCurrentPage() {
        try {
            bookingsContainer.getChildren().clear();
            
            int startIndex = (currentPage - 1) * itemsPerPage;
            int endIndex = Math.min(startIndex + itemsPerPage, bookingData.size());
            
            for (int i = startIndex; i < endIndex; i++) {
                HBox bookingRow = new HBox(10);
                bookingRow.setStyle("-fx-padding: 5; -fx-border-color: #ddd; -fx-border-width: 1;");
                
                Label bookingLabel = new Label(bookingData.get(i));
                Button viewBtn = new Button("View");
                Button editBtn = new Button("Edit");
                
                bookingRow.getChildren().addAll(bookingLabel, viewBtn, editBtn);
                bookingsContainer.getChildren().add(bookingRow);
            }
            
            updatePaginationControls();
            
        } catch (Exception e) {
            showError("Display Error", "Failed to display current page: " + e.getMessage());
        }
    }
    
    private void updatePagination() {
        pageLabel.setText(String.format("Page %d of %d", currentPage, totalPages));
    }
    
    private void updatePaginationControls() {
        firstPageBtn.setDisable(currentPage == 1);
        prevPageBtn.setDisable(currentPage == 1);
        nextPageBtn.setDisable(currentPage == totalPages);
        lastPageBtn.setDisable(currentPage == totalPages);
        updatePagination();
    }
    
    private void testDatabaseConnection() {
        Task<Boolean> connectionTask = new Task<Boolean>() {
            @Override
            protected Boolean call() throws Exception {
                try (Connection conn = DatabaseConnection.getConnection()) {
                    return conn != null && !conn.isClosed();
                } catch (SQLException e) {
                    throw new Exception("Database connection failed: " + e.getMessage());
                }
            }
        };
        
        connectionTask.setOnSucceeded(e -> {
            Boolean connected = connectionTask.getValue();
            Platform.runLater(() -> {
                connectionLabel.setText("Database: " + (connected ? "Connected" : "Disconnected"));
                statusLabel.setText(connected ? "System Ready" : "Database Error");
            });
        });
        
        connectionTask.setOnFailed(e -> {
            Platform.runLater(() -> {
                connectionLabel.setText("Database: Error");
                statusLabel.setText("Connection Failed");
                showError("Database Error", "Failed to connect to database");
            });
        });
        
        new Thread(connectionTask).start();
    }
    
    @FXML
    protected void onFirstPage(ActionEvent event) {
        try {
            currentPage = 1;
            displayCurrentPage();
        } catch (Exception e) {
            showError("Navigation Error", "Failed to navigate to first page: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onPreviousPage(ActionEvent event) {
        try {
            if (currentPage > 1) {
                currentPage--;
                displayCurrentPage();
            }
        } catch (Exception e) {
            showError("Navigation Error", "Failed to navigate to previous page: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onNextPage(ActionEvent event) {
        try {
            if (currentPage < totalPages) {
                currentPage++;
                displayCurrentPage();
            }
        } catch (Exception e) {
            showError("Navigation Error", "Failed to navigate to next page: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onLastPage(ActionEvent event) {
        try {
            currentPage = totalPages;
            displayCurrentPage();
        } catch (Exception e) {
            showError("Navigation Error", "Failed to navigate to last page: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onNewReservation(ActionEvent event) {
        try {
            statusLabel.setText("Opening reservation form...");
            // Implementation for new reservation
            showInfo("Feature", "Reservation form will open here");
        } catch (Exception e) {
            showError("Navigation Error", "Failed to open reservation form: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onViewFlights(ActionEvent event) {
        try {
            statusLabel.setText("Loading flight information...");
            // Implementation for viewing flights
            showInfo("Feature", "Flight information will be displayed here");
        } catch (Exception e) {
            showError("Navigation Error", "Failed to load flight information: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onManageReservations(ActionEvent event) {
        try {
            statusLabel.setText("Loading reservations...");
            showInfo("Feature", "Reservation management will open here");
        } catch (Exception e) {
            showError("Navigation Error", "Failed to open reservation management: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onManageCancellations(ActionEvent event) {
        try {
            statusLabel.setText("Loading cancellations...");
            showInfo("Feature", "Cancellation management will open here");
        } catch (Exception e) {
            showError("Navigation Error", "Failed to open cancellation management: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onAbout(ActionEvent event) {
        try {
            showInfo("About", "Airline Reservation System v1.0\nBuilt with JavaFX and PostgreSQL\nStudent Project - BIOP2210");
        } catch (Exception e) {
            showError("Dialog Error", "Failed to show about dialog: " + e.getMessage());
        }
    }
    
    @FXML
    protected void onExit(ActionEvent event) {
        try {
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Exit Application");
            alert.setHeaderText("Are you sure you want to exit?");
            alert.setContentText("This will close the application and database connections.");
            
            alert.showAndWait().ifPresent(response -> {
                if (response == ButtonType.OK) {
                    try {
                        DatabaseConnection.closeConnection();
                        Platform.exit();
                        System.exit(0);
                    } catch (Exception e) {
                        showError("Exit Error", "Error during application shutdown: " + e.getMessage());
                    }
                }
            });
        } catch (Exception e) {
            showError("Exit Error", "Failed to exit application: " + e.getMessage());
        }
    }
    
    private void showError(String title, String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle(title);
            alert.setHeaderText("An error occurred");
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
    
    private void showInfo(String title, String message) {
        Platform.runLater(() -> {
            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle(title);
            alert.setHeaderText(null);
            alert.setContentText(message);
            alert.showAndWait();
        });
    }
}
