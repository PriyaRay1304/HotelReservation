package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;

public class CancelBookingController {

    @FXML
    private TextField cancelReservationIdField;

    @FXML
    private VBox bookingDetailsContainer;

    @FXML
    private Label messageLabel;

    @FXML
    private Label reservationIdDisplayLabel;

    @FXML
    private Label guestNameLabel;

    @FXML
    private Label roomTypeLabel;

    @FXML
    private Label checkinDateLabel;

    @FXML
    private Label checkoutDateLabel;

    @FXML
    private Label confirmationMessageLabel;

    @FXML
    public void initialize() {
        // Hide the booking details container and confirmation message when the page loads
        bookingDetailsContainer.setVisible(false);
        confirmationMessageLabel.setVisible(false);
        messageLabel.setText("Enter a Reservation ID to load details.");
    }

    @FXML
    public void handleLoadBooking(ActionEvent event) {
        String reservationId = cancelReservationIdField.getText().trim();
        if (reservationId.isEmpty()) {
            messageLabel.setText("Please enter a valid Reservation ID.");
            bookingDetailsContainer.setVisible(false);
            confirmationMessageLabel.setVisible(false);
            return;
        }

        // --- Placeholder Logic ---
        // In a real application, you would query your database here.
        if ("ABC-123".equals(reservationId)) {
            // Populate the details for a successful load
            reservationIdDisplayLabel.setText("Reservation ID: ABC-123");
            guestNameLabel.setText("Guest Name: Jane Doe");
            roomTypeLabel.setText("Room Type: Double Room");
            checkinDateLabel.setText("Check-in Date: 2025-08-10");
            checkoutDateLabel.setText("Check-out Date: 2025-08-15");

            // Show the booking details and the confirmation message
            messageLabel.setText("Booking details loaded successfully. Click 'Confirm Cancellation' to proceed.");
            bookingDetailsContainer.setVisible(true);
            confirmationMessageLabel.setVisible(true);
        } else {
            // Handle case where reservation ID is not found
            messageLabel.setText("Reservation with ID '" + reservationId + "' was not found.");
            bookingDetailsContainer.setVisible(false);
            confirmationMessageLabel.setVisible(false);
        }
    }

    @FXML
    public void handleConfirmCancellation(ActionEvent event) {
        // --- Placeholder Logic ---
        // In a real application, you would update the booking status in your database here.
        System.out.println("Booking for ID " + reservationIdDisplayLabel.getText().replace("Reservation ID: ", "") + " has been cancelled.");

        // Update UI to show cancellation success and reset
        messageLabel.setText("Booking successfully cancelled!");
        bookingDetailsContainer.setVisible(false);
        confirmationMessageLabel.setVisible(false);
        cancelReservationIdField.clear();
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