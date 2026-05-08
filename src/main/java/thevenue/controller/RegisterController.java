package thevenue.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class RegisterController {

    @FXML
    public void handleRegister() {

        System.out.println("Registered!");
    }

    @FXML
    public void goHome(ActionEvent event) throws Exception {

        Parent root =
                FXMLLoader.load(getClass().getResource("/thevenue/home.fxml"));

        Stage stage =
                (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.show();
    }
}