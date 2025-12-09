module com.example.tp1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;
    requires mysql.connector.j;


    opens com.example.tp1 to javafx.fxml;
    exports com.example.tp1;
    exports com.example.tp1.controller;
    exports com.example.tp1.model.entities;
    opens com.example.tp1.model.entities to javafx.fxml;

    opens com.example.tp1.controller to javafx.fxml;
}