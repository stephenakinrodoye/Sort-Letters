module com.example.sortlettersapp {
    requires javafx.controls;
    requires javafx.fxml;


    opens com.example.sortlettersapp to javafx.fxml;
    exports com.example.sortlettersapp;
}