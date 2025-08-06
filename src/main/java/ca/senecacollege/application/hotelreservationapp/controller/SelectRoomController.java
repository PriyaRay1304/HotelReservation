package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

public class SelectRoomController {

    @FXML
    private Label bookingSummaryLabel;

    @FXML
    private Label roomSuggestionLabel;

    @FXML
    private TextField singleRoomQuantityField;

    @FXML
    private TextField doubleRoomQuantityField;

    @FXML
    private TextField deluxeRoomQuantityField;

    @FXML
    private TextField penthouseSuiteQuantityField;

    @FXML
    private Label errorMessageLabel;

    private int numGuests;
    private LocalDate checkinDate;
    private LocalDate checkoutDate;

    public void initData(int numGuests, LocalDate checkinDate, LocalDate checkoutDate) {
        this.numGuests = numGuests;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;

        bookingSummaryLabel.setText(String.format("Booking for %d guests from %s to %s.", numGuests, checkinDate, checkoutDate));

        // Business Logic: Suggesting the number of rooms
        // Assuming single rooms have max 2 guests, and double/deluxe have 4, penthouse has 6
        int suggestedRooms = (int) Math.ceil((double) numGuests / 2);
        roomSuggestionLabel.setText(String.format("Based on your party size, we suggest you book at least %d rooms.", suggestedRooms));
    }

    @FXML
    public void handleProceedToGuestDetails(ActionEvent event) throws IOException {
        errorMessageLabel.setText("");
        int totalRooms = 0;
        int totalCapacity = 0;

        try {
            int singleRooms = singleRoomQuantityField.getText().isEmpty() ? 0 : Integer.parseInt(singleRoomQuantityField.getText());
            int doubleRooms = doubleRoomQuantityField.getText().isEmpty() ? 0 : Integer.parseInt(doubleRoomQuantityField.getText());
            int deluxeRooms = deluxeRoomQuantityField.getText().isEmpty() ? 0 : Integer.parseInt(deluxeRoomQuantityField.getText());
            int penthouseRooms = penthouseSuiteQuantityField.getText().isEmpty() ? 0 : Integer.parseInt(penthouseSuiteQuantityField.getText());

            totalRooms = singleRooms + doubleRooms + deluxeRooms + penthouseRooms;
            totalCapacity = (singleRooms * 2) + (doubleRooms * 4) + (deluxeRooms * 4) + (penthouseRooms * 6);

            if (totalRooms <= 0) {
                errorMessageLabel.setText("Please select at least one room.");
                return;
            }

            if (totalCapacity < numGuests) {
                errorMessageLabel.setText("The selected rooms do not accommodate all guests. Please select more rooms.");
                return;
            }

            Map<String, Integer> selectedRooms = new HashMap<>();
            if (singleRooms > 0) selectedRooms.put("Single Room", singleRooms);
            if (doubleRooms > 0) selectedRooms.put("Double Room", doubleRooms);
            if (deluxeRooms > 0) selectedRooms.put("Deluxe Room", deluxeRooms);
            if (penthouseRooms > 0) selectedRooms.put("Penthouse Suite", penthouseRooms);

            // Proceed to the next page
            FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/guest-details-view.fxml"));
            Parent root = fxmlLoader.load();

            GuestDetailsController guestDetailsController = fxmlLoader.getController();
            guestDetailsController.initData(numGuests, checkinDate, checkoutDate, selectedRooms);

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.show();

        } catch (NumberFormatException e) {
            errorMessageLabel.setText("Invalid input. Please enter a whole number for room quantities.");
        }
    }

    @FXML
    public void handleBackToDates(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/select-dates-view.fxml"));
        Parent root = fxmlLoader.load();

        SelectDatesController selectDatesController = fxmlLoader.getController();
        selectDatesController.initData(numGuests);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}