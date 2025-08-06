//package ca.senecacollege.application.hotelreservationapp.controller;
//
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.FXMLLoader;
//import javafx.scene.Node;
//import javafx.scene.Parent;
//import javafx.scene.Scene;
//import javafx.scene.control.DatePicker;
//import javafx.scene.control.Label;
//import javafx.scene.control.TextField;
//import javafx.scene.control.ComboBox;
//import javafx.stage.Stage;
//
//import java.io.IOException;
//
//public class ModifyReservationController {
//
//    @FXML
//    private TextField reservationIdField;
//
//    @FXML
//    private Label currentGuestNameLabel;
//
//    @FXML
//    private Label currentRoomLabel;
//
//    @FXML
//    private Label currentCheckinLabel;
//
//    @FXML
//    private Label currentCheckoutLabel;
//
//    @FXML
//    private Label currentGuestsLabel;
//
//    @FXML
//    private Label currentStatusLabel;
//
//    @FXML
//    private DatePicker newCheckinDate;
//
//    @FXML
//    private DatePicker newCheckoutDate;
//
//    @FXML
//    private ComboBox newRoomType;
//
//    @FXML
//    private TextField newQuantityField;
//
//    @FXML
//    private TextField newNumGuestsField;
//
//    @FXML
//    public void initialize() {
//        // TODO: Populate the room type ComboBox with available room types
//        // Example: newRoomType.getItems().addAll("Single Room", "Double Room", "Suite");
//    }
//
//    @FXML
//    public void handleLoadReservation(ActionEvent event) {
//        String reservationId = reservationIdField.getText();
//        System.out.println("Loading reservation with ID: " + reservationId);
//        // TODO: Implement logic to fetch reservation details from a database
//        // and populate the current detail labels.
//    }
//
//    @FXML
//    public void handleUpdateReservation(ActionEvent event) {
//        // TODO: Implement logic to update the reservation in the database
//        // with the new dates, room type, etc.
//    }
//
//    @FXML
//    public void handleBackToDashboard(ActionEvent event) throws IOException {
//        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/admin-dashboard-view.fxml"));
//        Parent root = fxmlLoader.load();
//        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
//        Scene scene = new Scene(root);
//        stage.setScene(scene);
//        stage.show();
//    }
//}

package ca.senecacollege.application.hotelreservationapp.controller;
import ca.senecacollege.application.hotelreservationapp.model.Room;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

public class ModifyReservationController {

    @FXML
    private TextField reservationIdField;

    @FXML
    private Label currentGuestNameLabel;

    @FXML
    private Label currentRoomLabel;

    @FXML
    private Label currentCheckinLabel;

    @FXML
    private Label currentCheckoutLabel;

    @FXML
    private Label currentGuestsLabel;

    @FXML
    private Label currentStatusLabel;

    @FXML
    private DatePicker newCheckinDate;

    @FXML
    private DatePicker newCheckoutDate;

    @FXML
    private ComboBox<Room> newRoomType;

    @FXML
    private TextField newQuantityField;

    @FXML
    private TextField newNumGuestsField;

    @FXML
    public void initialize() {
        List<Room> roomTypes = Arrays.asList(
                new Room("Single Room", 100.00),
                new Room("Double Room", 150.00),
                new Room("Deluxe Room", 180.00),
                new Room("Suite", 250.00)
        );
        ObservableList<Room> observableRoomTypes = FXCollections.observableArrayList(roomTypes);
        newRoomType.setItems(observableRoomTypes);
    }

    @FXML
    public void handleLoadReservation(ActionEvent event) {
        String reservationId = reservationIdField.getText();
        System.out.println("Loading reservation with ID: " + reservationId);

        if ("123".equals(reservationId)) {
            currentGuestNameLabel.setText("Guest Name: John Doe");
            currentRoomLabel.setText("Current Room: Double Room - 101");
            currentCheckinLabel.setText("Current Check-in: 2025-08-10");
            currentCheckoutLabel.setText("Current Check-out: 2025-08-15");
            currentGuestsLabel.setText("Current Guests: 2");
            currentStatusLabel.setText("Current Status: Confirmed");
        } else {
            currentGuestNameLabel.setText("Guest Name: Not Found");
        }
    }

    @FXML
    public void handleUpdateReservation(ActionEvent event) {
        System.out.println("Updating reservation...");
    }

    @FXML
    public void handleBackToDashboard(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/admin-dashboard-view.fxml"));
        Parent root = fxmlLoader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}