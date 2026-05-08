package thevenue.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class LoginController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    public void handleLogin(ActionEvent event) throws Exception {

        Parent root =
                FXMLLoader.load(getClass().getResource("/thevenue/home.fxml"));

        Stage stage =
                (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.show();
    }

    @FXML
    public void goToRegister(ActionEvent event) throws Exception {

        Parent root =
                FXMLLoader.load(getClass().getResource("/thevenue/register.fxml"));

        Stage stage =
                (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.show();
    }
}