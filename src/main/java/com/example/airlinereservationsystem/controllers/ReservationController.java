package com.example.airlinereservationsystem.controllers;

import com.example.airlinereservationsystem.DatabaseConnection;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class ReservationController {

    @FXML
    private ComboBox<String> flightComboBox;
    @FXML
    private ComboBox<String> seatClassComboBox;
    @FXML
    private Button reserveButton;
    @FXML
    private ProgressBar reservationProgress;

    private ObservableList<String> flights = FXCollections.observableArrayList();
    private ObservableList<String> classes = FXCollections.observableArrayList("Economy", "Executive");

    @FXML
    public void initialize() {
        seatClassComboBox.setItems(classes);

        // Add DropShadow effect
        DropShadow shadow = new DropShadow();
        reserveButton.setEffect(shadow);

        loadFlights();
    }

    private void loadFlights() {
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement("SELECT flight_name FROM flights");
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                flights.add(rs.getString("flight_name"));
            }
            flightComboBox.setItems(flights);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FXML
    protected void onReserveClicked() {
        String selectedFlight = flightComboBox.getSelectionModel().getSelectedItem();
        String selectedClass = seatClassComboBox.getSelectionModel().getSelectedItem();

        if (selectedFlight == null || selectedClass == null) {
            Alert alert = new Alert(Alert.AlertType.WARNING, "Please select flight and class.");
            alert.show();
            return;
        }

        // Simulate reservation progress
        reservationProgress.setProgress(0.5);

        Alert alert = new Alert(Alert.AlertType.INFORMATION, "Flight " + selectedFlight + " reserved in " + selectedClass + " class!");
        alert.show();

        reservationProgress.setProgress(1.0);
    }
}
