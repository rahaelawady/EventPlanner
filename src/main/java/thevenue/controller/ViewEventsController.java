package thevenue.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import thevenue.data.EventStorage;

public class ViewEventsController {

    @FXML
    private ListView<String> eventsList;

    @FXML
    private TextField searchField;

    @FXML
    public void initialize() {

        eventsList.setItems(EventStorage.events);
    }

    @FXML
    public void searchEvent() {

        String searchText =
                searchField.getText().toLowerCase();

        ObservableList<String> filteredList =
                FXCollections.observableArrayList();

        for (String event : EventStorage.events) {

            if (event.toLowerCase().contains(searchText)) {

                filteredList.add(event);
            }
        }

        eventsList.setItems(filteredList);
    }

    @FXML
    public void deleteEvent() {

        String selectedEvent =
                eventsList.getSelectionModel().getSelectedItem();

        EventStorage.removeEvent(selectedEvent);
    }

    @FXML
    public void goBack(ActionEvent event) throws Exception {

        Parent root =
                FXMLLoader.load(getClass().getResource("/thevenue/home.fxml"));

        Stage stage =
                (Stage) ((Node) event.getSource()).getScene().getWindow();

        stage.setScene(new Scene(root));

        stage.show();
    }
}