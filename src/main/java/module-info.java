module com.example.batallanavalproyectomn {

    requires javafx.controls;
    requires javafx.fxml;

    opens com.example.batallanavalproyectomn to javafx.fxml;
    opens com.example.batallanavalproyectomn.controller to javafx.fxml;

    exports com.example.batallanavalproyectomn;
    exports com.example.batallanavalproyectomn.controller;

}