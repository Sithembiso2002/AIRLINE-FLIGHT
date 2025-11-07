module com.example.airlinereservationsystem {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    // Allow FXMLLoader to access your main package and controllers
    opens com.example.airlinereservationsystem to javafx.fxml;
    opens com.example.airlinereservationsystem.controllers to javafx.fxml;

    exports com.example.airlinereservationsystem;
}
