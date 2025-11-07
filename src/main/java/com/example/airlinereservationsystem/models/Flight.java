package com.example.airlinereservationsystem.models;

import javafx.beans.property.IntegerProperty;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class Flight {
    private final StringProperty flightName;
    private final IntegerProperty flightCode;
    private final StringProperty classCode;
    private final IntegerProperty totalExeSeats;
    private final IntegerProperty totalEcoSeats;

    public Flight(String flightName, int flightCode, String classCode, int totalExeSeats, int totalEcoSeats) {
        this.flightName = new SimpleStringProperty(flightName);
        this.flightCode = new SimpleIntegerProperty(flightCode);
        this.classCode = new SimpleStringProperty(classCode);
        this.totalExeSeats = new SimpleIntegerProperty(totalExeSeats);
        this.totalEcoSeats = new SimpleIntegerProperty(totalEcoSeats);
    }

    public StringProperty flightNameProperty() { return flightName; }
    public IntegerProperty flightCodeProperty() { return flightCode; }
    public StringProperty classCodeProperty() { return classCode; }
    public IntegerProperty totalExeSeatsProperty() { return totalExeSeats; }
    public IntegerProperty totalEcoSeatsProperty() { return totalEcoSeats; }
}
