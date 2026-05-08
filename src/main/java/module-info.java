module com.example.demo1 {

    requires javafx.controls;
    requires javafx.fxml;

    opens thevenue to javafx.fxml;
    opens thevenue.controller to javafx.fxml;

    exports thevenue;
    exports thevenue.controller;
}