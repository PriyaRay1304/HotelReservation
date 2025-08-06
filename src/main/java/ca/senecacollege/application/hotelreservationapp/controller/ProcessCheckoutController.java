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

public class ProcessCheckoutController {

    @FXML
    private TextField checkoutReservationIdField;

    @FXML
    private VBox reservationDetailsContainer;

    @FXML
    private Label messageLabel;

    @FXML
    private Label guestNameLabel;

    @FXML
    private Label roomDetailsLabel;

    @FXML
    private Label checkinDateLabel;

    @FXML
    private Label checkoutDateLabel;

    @FXML
    private Label subtotalLabel;

    @FXML
    private Label totalAmountLabel;

    @FXML
    public void initialize() {
        // Hide the details container when the page loads
        reservationDetailsContainer.setVisible(false);
    }

    @FXML
    public void handleLoadReservationForCheckout(ActionEvent event) {
        String reservationId = checkoutReservationIdField.getText().trim();
        if (reservationId.isEmpty()) {
            messageLabel.setText("Please enter a valid Reservation ID.");
            reservationDetailsContainer.setVisible(false);
            return;
        }

        // --- Placeholder Logic ---
        // In a real application, you would query your database here.
        if ("ABC-123".equals(reservationId)) {
            // Populate the details for a successful load
            guestNameLabel.setText("Guest Name: Jane Doe");
            roomDetailsLabel.setText("Room: Double Room (3 nights)");
            checkinDateLabel.setText("Check-in Date: 2025-08-10");
            checkoutDateLabel.setText("Check-out Date: 2025-08-13");
            subtotalLabel.setText("Subtotal: $450.00");
            totalAmountLabel.setText("Total Amount: $508.50");

            messageLabel.setText("Reservation details loaded. The guest is ready to checkout.");
            reservationDetailsContainer.setVisible(true);
        } else {
            // Handle case where reservation ID is not found
            messageLabel.setText("Reservation with ID '" + reservationId + "' was not found.");
            reservationDetailsContainer.setVisible(false);
        }
    }

    @FXML
    public void handleProcessCheckout(ActionEvent event) {
        // --- Placeholder Logic ---
        // In a real application, you would update the booking status in your database here.
        System.out.println("Checkout processed for reservation " + checkoutReservationIdField.getText());

        // Update UI to show checkout success and reset
        messageLabel.setText("Checkout processed successfully!");
        reservationDetailsContainer.setVisible(false);
        checkoutReservationIdField.clear();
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