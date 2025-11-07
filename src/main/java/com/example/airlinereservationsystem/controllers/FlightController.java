package com.example.airlinereservationsystem.controllers;

import com.example.airlinereservationsystem.DatabaseConnection;
import com.example.airlinereservationsystem.models.Flight;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

public class FlightController {

    @FXML
    private TableView<Flight> flightTable;
    @FXML
    private TableColumn<Flight, String> flightNameColumn;
    @FXML
    private TableColumn<Flight, Integer> ecoSeatsColumn;
    @FXML
    private TableColumn<Flight, Integer> exeSeatsColumn;

    private ObservableList<Flight> flightList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        flightNameColumn.setCellValueFactory(cellData -> cellData.getValue().flightNameProperty());
        ecoSeatsColumn.setCellValueFactory(cellData -> cellData.getValue().ecoSeatsProperty().asObject());
        exeSeatsColumn.setCellValueFactory(cellData -> cellData.getValue().exeSeatsProperty().asObject());

        loadFlights();
    }

    private void loadFlights() {
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT * FROM flights")) {

            while (rs.next()) {
                flightList.add(new Flight(
                        rs.getString("flight_name"),
                        rs.getInt("total_eco_seats"),
                        rs.getInt("total_exe_seats")
                ));
            }
            flightTable.setItems(flightList);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
