package com.example.airlinereservationsystem.controllers;

import javafx.fxml.FXML;
import javafx.scene.control.*;

public class CancellationController {

    @FXML
    private TextField pnrField;
    @FXML
    private Button cancelButton;
    @FXML
    private Label statusLabel;

    @FXML
    private void onCancelClicked() {
        String pnr = pnrField.getText();
        // TODO: Delete reservation from DB and show refund
        statusLabel.setText("Cancellation attempted for PNR: " + pnr);
    }
}
