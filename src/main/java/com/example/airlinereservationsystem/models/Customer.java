package com.example.airlinereservationsystem.models;

import javafx.beans.property.*;

import java.time.LocalDate;

public class Customer {
    private final IntegerProperty customerId;
    private final StringProperty name;
    private final StringProperty fatherName;
    private final StringProperty gender;
    private final ObjectProperty<LocalDate> dob;
    private final StringProperty address;
    private final StringProperty telNo;
    private final StringProperty profession;
    private final StringProperty securityNumber;
    private final StringProperty concession;
    private final ObjectProperty<LocalDate> travelDate;

    public Customer(int customerId, String name, String fatherName, String gender,
                    LocalDate dob, String address, String telNo, String profession,
                    String securityNumber, String concession, LocalDate travelDate) {
        this.customerId = new SimpleIntegerProperty(customerId);
        this.name = new SimpleStringProperty(name);
        this.fatherName = new SimpleStringProperty(fatherName);
        this.gender = new SimpleStringProperty(gender);
        this.dob = new SimpleObjectProperty<>(dob);
        this.address = new SimpleStringProperty(address);
        this.telNo = new SimpleStringProperty(telNo);
        this.profession = new SimpleStringProperty(profession);
        this.securityNumber = new SimpleStringProperty(securityNumber);
        this.concession = new SimpleStringProperty(concession);
        this.travelDate = new SimpleObjectProperty<>(travelDate);
    }

    // Getters & Setters
    public IntegerProperty customerIdProperty() { return customerId; }
    public StringProperty nameProperty() { return name; }
    public StringProperty fatherNameProperty() { return fatherName; }
    public StringProperty genderProperty() { return gender; }
    public ObjectProperty<LocalDate> dobProperty() { return dob; }
    public StringProperty addressProperty() { return address; }
    public StringProperty telNoProperty() { return telNo; }
    public StringProperty professionProperty() { return profession; }
    public StringProperty securityNumberProperty() { return securityNumber; }
    public StringProperty concessionProperty() { return concession; }
    public ObjectProperty<LocalDate> travelDateProperty() { return travelDate; }
}
