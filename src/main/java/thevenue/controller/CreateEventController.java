package thevenue.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.input.MouseEvent;
import javafx.stage.Stage;
import thevenue.data.EventStorage;

public class CreateEventController {

    @FXML
    private TextField titleField;

    @FXML
    private TextField dateField;

    @FXML
    private TextField locationField;

    @FXML
    public void handleCreateEvent() {

        String title = titleField.getText();
        String date = dateField.getText();
        String location = locationField.getText();

        String event =
                title + " - " + date + " - " + location;

        EventStorage.addEvent(event);

        Alert alert = new Alert(AlertType.INFORMATION);

        alert.setTitle("Success");

        alert.setHeaderText(null);

        alert.setContentText("Event Created Successfully ✨");

        alert.showAndWait();

        System.out.println("Event Created!");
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

    @FXML
    public void buttonPressed(MouseEvent event) {

        Button button = (Button) event.getSource();

        button.setStyle(
                "-fx-background-color: #c96a94;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 25;" +
                        "-fx-padding: 12 35 8 35;"
        );
    }

    @FXML
    public void buttonReleased(MouseEvent event) {

        Button button = (Button) event.getSource();

        button.setStyle(
                "-fx-background-color: #d97ea8;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 25;" +
                        "-fx-padding: 10 35 10 35;"
        );
    }
}