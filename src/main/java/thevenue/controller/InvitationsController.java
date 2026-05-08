package thevenue.controller;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ListView;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;

public class InvitationsController {

    @FXML
    private ListView<String> invitationList;

    @FXML
    public void initialize() {

        invitationList.setItems(
                FXCollections.observableArrayList(
                        "Wedding Invitation ✨",
                        "Birthday Party Invitation 🎉",
                        "Graduation Ceremony 🎓",
                        "Baby Shower Invitation 💖"
                )
        );
    }

    @FXML
    public void openInvitation(MouseEvent event) {

        String selectedInvitation =
                invitationList.getSelectionModel().getSelectedItem();

        if (selectedInvitation != null) {

            Alert alert =
                    new Alert(Alert.AlertType.CONFIRMATION);

            alert.setTitle("✨ Invitation ✨");

            alert.setHeaderText("You Have A New Invitation 💌");

            alert.setContentText(
                    "Event:\n" +
                            selectedInvitation +
                            "\n\nWould you like to accept it?"
            );

            alert.getDialogPane().setStyle(
                    "-fx-background-color: #fceef5;" +
                            "-fx-font-size: 14px;"
            );

            alert.showAndWait();
        }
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