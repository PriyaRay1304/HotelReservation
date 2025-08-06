package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class SelectDatesController {

    @FXML
    private Label guestsInfoLabel;

    @FXML
    private DatePicker checkinDatePicker;

    @FXML
    private DatePicker checkoutDatePicker;

    @FXML
    private Label errorMessageLabel;

    private int numGuests;

    public void initData(int numGuests) {
        this.numGuests = numGuests;
        guestsInfoLabel.setText("Booking for " + numGuests + " guests.");
    }

    @FXML
    public void handleProceedToRoomSelection(ActionEvent event) throws IOException {
        LocalDate checkinDate = checkinDatePicker.getValue();
        LocalDate checkoutDate = checkoutDatePicker.getValue();
        errorMessageLabel.setText("");

        if (checkinDate == null || checkoutDate == null) {
            errorMessageLabel.setText("Please select both a check-in and check-out date.");
            return;
        }

        if (checkinDate.isBefore(LocalDate.now())) {
            errorMessageLabel.setText("Check-in date cannot be in the past.");
            return;
        }

        if (checkoutDate.isBefore(checkinDate) || checkoutDate.isEqual(checkinDate)) {
            errorMessageLabel.setText("Check-out date must be after the check-in date.");
            return;
        }

        // Dates are valid, proceed to the next step
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/select-room-view.fxml"));
        Parent root = fxmlLoader.load();

        // Pass the data to the new controller
        SelectRoomController selectRoomController = fxmlLoader.getController();
        selectRoomController.initData(numGuests, checkinDate, checkoutDate);

        // Switch to the new scene
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void handleBackToGuests(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/select-guests-view.fxml"));
        Parent root = fxmlLoader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}