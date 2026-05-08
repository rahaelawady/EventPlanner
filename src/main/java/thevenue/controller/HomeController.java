package thevenue.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class HomeController {

    @FXML
    public void goToCreateEvent(ActionEvent event) throws Exception {

        Parent root =
                FXMLLoader.load(getClass().getResource("/thevenue/createEvent.fxml"));

        Stage stage =
                (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.show();
    }

    @FXML
    public void goToViewEvents(ActionEvent event) throws Exception {

        Parent root =
                FXMLLoader.load(getClass().getResource("/thevenue/viewEvents.fxml"));

        Stage stage =
                (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.show();
    }

    @FXML
    public void goToInvitations(ActionEvent event) throws Exception {

        Parent root =
                FXMLLoader.load(getClass().getResource("/thevenue/invitations.fxml"));

        Stage stage =
                (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.show();
    }
}