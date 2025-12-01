module org.example.projetofinal {

    requires javafx.controls;
    requires javafx.fxml;
    requires com.google.gson;

    opens org.example.projetofinal.controller to javafx.fxml;

    opens org.example.projetofinal.model to com.google.gson;

    exports org.example.projetofinal;
    exports org.example.projetofinal.controller;
    exports org.example.projetofinal.model;
}