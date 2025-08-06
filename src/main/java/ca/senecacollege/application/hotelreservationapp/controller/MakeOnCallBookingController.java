//package ca.senecacollege.application.hotelreservationapp.controller;
//
//import javafx.event.ActionEvent;
//import javafx.fxml.FXML;
//import javafx.fxml.FXMLLoader;
//import javafx.scene.Node;
//import javafx.scene.Parent;
//import javafx.scene.Scene;
//import javafx.scene.control.ComboBox;
//import javafx.scene.control.DatePicker;
//import javafx.scene.control.Label;
//import javafx.scene.control.TextField;
//import javafx.stage.Stage;
//import java.io.IOException;
//import java.util.Arrays;
//import java.util.List;
//import javafx.collections.FXCollections;
//
//import java.io.IOException;
//import java.time.LocalDate;
//
//public class MakeOnCallBookingController {
//
//    @FXML
//    private TextField guestNameField;
//
//    @FXML
//    private TextField guestPhoneField;
//
//    @FXML
//    private TextField numGuestsField;
//
//    @FXML
//    private DatePicker checkinDatePicker;
//
//    @FXML
//    private DatePicker checkoutDatePicker;
//
//    @FXML
//    private ComboBox<String> roomTypeComboBox;
//
//    @FXML
//    private TextField quantityField;
//
//    @FXML
//    private Label messageLabel;
//
//    @FXML
//    public void initialize() {
//        // Populate the ComboBox with sample room types
//        List<String> roomTypes = Arrays.asList("Single Room", "Double Room", "Suite");
//        roomTypeComboBox.setItems(FXCollections.observableArrayList(roomTypes));
//    }
//
//    @FXML
//    public void handleCheckAvailability(ActionEvent event) {
//        messageLabel.setText(""); // Clear previous messages
//
//        // Basic validation
//        if (guestNameField.getText().isEmpty() || checkinDatePicker.getValue() == null || checkoutDatePicker.getValue() == null) {
//            messageLabel.setText("Please fill out all required fields.");
//            messageLabel.setStyle("-fx-text-fill: red;");
//            return;
//        }
//
//        // TODO: Implement actual logic to check for room availability.
//        // For now, we'll just show a success message.
//        System.out.println("Checking availability for a booking...");
//        messageLabel.setText("Availability check successful! Rooms are available.");
//        messageLabel.setStyle("-fx-text-fill: green;");
//    }
//
//    @FXML
//    public void handleCreateBooking(ActionEvent event) {
//        messageLabel.setText(""); // Clear previous messages
//
//        // Basic validation
//        if (guestNameField.getText().isEmpty() || checkinDatePicker.getValue() == null || checkoutDatePicker.getValue() == null || roomTypeComboBox.getValue() == null || quantityField.getText().isEmpty()) {
//            messageLabel.setText("Please fill out all required fields before creating a booking.");
//            messageLabel.setStyle("-fx-text-fill: red;");
//            return;
//        }
//
//        // TODO: Implement logic to create a new booking in the system.
//        // This would involve database interaction.
//        System.out.println("Creating new booking...");
//        messageLabel.setText("Booking created successfully!");
//        messageLabel.setStyle("-fx-text-fill: green;");
//
//        // Clear fields after successful booking
//        guestNameField.clear();
//        guestPhoneField.clear();
//        numGuestsField.clear();
//        checkinDatePicker.setValue(null);
//        checkoutDatePicker.setValue(null);
//        roomTypeComboBox.getSelectionModel().clearSelection();
//        quantityField.clear();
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
import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class MakeOnCallBookingController {

    @FXML
    private TextField guestNameField;

    @FXML
    private TextField guestPhoneField;

    @FXML
    private TextField numGuestsField;

    @FXML
    private DatePicker checkinDatePicker;

    @FXML
    private DatePicker checkoutDatePicker;

    @FXML
    private ComboBox<Room> roomTypeComboBox;

    @FXML
    private TextField quantityField;

    @FXML
    private Label messageLabel;

    @FXML
    public void initialize() {
        List<Room> roomTypes = Arrays.asList(
                new Room("Single Room", 100.00),
                new Room("Double Room", 150.00),
                new Room("Deluxe Room", 180.00),
                new Room("Suite", 250.00)
        );
        ObservableList<Room> observableRoomTypes = FXCollections.observableArrayList(roomTypes);
        roomTypeComboBox.setItems(observableRoomTypes);
    }

    @FXML
    public void handleCheckAvailability(ActionEvent event) {
        messageLabel.setText("Checking availability...");
    }

    @FXML
    public void handleCreateBooking(ActionEvent event) throws IOException {
        String guestName = guestNameField.getText();
        String guestPhone = guestPhoneField.getText();
        int numGuests = Integer.parseInt(numGuestsField.getText());
        LocalDate checkinDate = checkinDatePicker.getValue();
        LocalDate checkoutDate = checkoutDatePicker.getValue();

        Room selectedRoom = roomTypeComboBox.getValue();
        if (selectedRoom != null) {
            String roomType = selectedRoom.getRoomType();
            double price = selectedRoom.getPrice();
            System.out.println("Selected Room: " + roomType + ", Price: $" + price);
        }

        int quantity = Integer.parseInt(quantityField.getText());

        System.out.println("Booking created for: " + guestName);
        messageLabel.setText("Booking created successfully!");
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