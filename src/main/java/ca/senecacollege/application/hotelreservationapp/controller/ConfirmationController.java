package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.Map;

public class ConfirmationController {

    @FXML
    private Label summaryGuestsLabel;

    @FXML
    private Label summaryDatesLabel;

    @FXML
    private Label summaryRoomLabel;

    @FXML
    private Label summaryNameLabel;

    @FXML
    private Label summaryPhoneLabel;

    @FXML
    private Label summaryEmailLabel;

    @FXML
    private Label summaryAddressLabel;

    @FXML
    private Label estimatedPriceLabel;

    @FXML
    private Label estimatedTaxLabel;

    @FXML
    private Label estimatedTotalLabel;

    @FXML
    private Label confirmationMessageLabel;

    // Data fields to hold the booking information
    private int numGuests;
    private LocalDate checkinDate;
    private LocalDate checkoutDate;
    private Map<String, Integer> selectedRooms;
    private String firstName;
    private String lastName;
    private String phoneNumber;
    private String emailAddress;
    private String streetName;
    private String city;
    private String state;
    private String postalCode;
    private double bookingPrice;
    private double bookingTax;
    private double bookingTotal;

    // A simple placeholder for room prices
    private static final Map<String, Double> ROOM_PRICES = Map.of(
            "Single Room", 100.0,
            "Double Room", 150.0,
            "Family Suite", 250.0
    );

    // Simple placeholder for a tax rate
    private static final double TAX_RATE = 0.13;

    public void initData(int numGuests, LocalDate checkinDate, LocalDate checkoutDate, Map<String, Integer> selectedRooms,
                         String firstName, String lastName, String phoneNumber, String emailAddress,
                         String streetName, String city, String state, String postalCode) {

        this.numGuests = numGuests;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
        this.selectedRooms = selectedRooms;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.streetName = streetName;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;

        populateSummary();
    }

    // An overloaded initData to handle navigation back from RulesAndRegulationsController
    public void initData(int numGuests, LocalDate checkinDate, LocalDate checkoutDate, Map<String, Integer> selectedRooms,
                         String firstName, String lastName, String phoneNumber, String emailAddress,
                         String streetName, String city, String state, String postalCode,
                         double price, double tax, double total) {

        this.numGuests = numGuests;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
        this.selectedRooms = selectedRooms;
        this.firstName = firstName;
        this.lastName = lastName;
        this.phoneNumber = phoneNumber;
        this.emailAddress = emailAddress;
        this.streetName = streetName;
        this.city = city;
        this.state = state;
        this.postalCode = postalCode;
        this.bookingPrice = price;
        this.bookingTax = tax;
        this.bookingTotal = total;

        populateSummaryWithCost();
    }


    private void populateSummary() {
        // Populate guest details
        summaryGuestsLabel.setText("Number of Guests: " + numGuests);
        summaryDatesLabel.setText("Check-in: " + checkinDate + "   Check-out: " + checkoutDate);

        StringBuilder roomSummary = new StringBuilder("Room Selection: ");
        selectedRooms.forEach((roomType, quantity) -> {
            if (quantity > 0) {
                roomSummary.append(quantity).append(" x ").append(roomType).append(", ");
            }
        });
        if (roomSummary.length() > "Room Selection: ".length()) {
            summaryRoomLabel.setText(roomSummary.substring(0, roomSummary.length() - 2));
        } else {
            summaryRoomLabel.setText("Room Selection: None");
        }


        // Populate guest details
        summaryNameLabel.setText("Name: " + firstName + " " + lastName);
        summaryPhoneLabel.setText("Phone: " + phoneNumber);
        summaryEmailLabel.setText("Email: " + emailAddress);
        summaryAddressLabel.setText("Address: " + streetName + ", " + city + ", " + state + ", " + postalCode);

        // Calculate and populate estimated cost
        long numberOfNights = ChronoUnit.DAYS.between(checkinDate, checkoutDate);
        double subtotal = 0.0;
        for (Map.Entry<String, Integer> entry : selectedRooms.entrySet()) {
            if (entry.getValue() > 0) {
                subtotal += entry.getValue() * ROOM_PRICES.getOrDefault(entry.getKey(), 0.0);
            }
        }
        subtotal *= numberOfNights;
        this.bookingTax = subtotal * TAX_RATE;
        this.bookingPrice = subtotal;
        this.bookingTotal = subtotal + bookingTax;

        estimatedPriceLabel.setText(String.format("Price: $%.2f", bookingPrice));
        estimatedTaxLabel.setText(String.format("Tax (%.0f%%): $%.2f", TAX_RATE * 100, bookingTax));
        estimatedTotalLabel.setText(String.format("Total: $%.2f", bookingTotal));
    }

    private void populateSummaryWithCost() {
        // Populate guest details
        summaryGuestsLabel.setText("Number of Guests: " + numGuests);
        summaryDatesLabel.setText("Check-in: " + checkinDate + "   Check-out: " + checkoutDate);

        StringBuilder roomSummary = new StringBuilder("Room Selection: ");
        selectedRooms.forEach((roomType, quantity) -> {
            if (quantity > 0) {
                roomSummary.append(quantity).append(" x ").append(roomType).append(", ");
            }
        });
        if (roomSummary.length() > "Room Selection: ".length()) {
            summaryRoomLabel.setText(roomSummary.substring(0, roomSummary.length() - 2));
        } else {
            summaryRoomLabel.setText("Room Selection: None");
        }


        // Populate guest details
        summaryNameLabel.setText("Name: " + firstName + " " + lastName);
        summaryPhoneLabel.setText("Phone: " + phoneNumber);
        summaryEmailLabel.setText("Email: " + emailAddress);
        summaryAddressLabel.setText("Address: " + streetName + ", " + city + ", " + state + ", " + postalCode);

        // Use the passed-in cost values
        estimatedPriceLabel.setText(String.format("Price: $%.2f", bookingPrice));
        estimatedTaxLabel.setText(String.format("Tax (%.0f%%): $%.2f", TAX_RATE * 100, bookingTax));
        estimatedTotalLabel.setText(String.format("Total: $%.2f", bookingTotal));
    }

    @FXML
    public void handleConfirmBooking(ActionEvent event) throws IOException {
        // TODO: Here you would save the booking to your database and get a real reservation ID.
        System.out.println("Booking confirmed! Saving reservation...");

        // For demonstration, we'll just generate a placeholder confirmation ID.
        String confirmationId = "ABC-" + (int)(Math.random() * 100000);

        // Load the new FXML for the Booking Complete page
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/booking-complete-view.fxml"));
        Parent root = fxmlLoader.load();

        // Pass the confirmation ID to the new controller
        BookingCompleteController bookingCompleteController = fxmlLoader.getController();
        bookingCompleteController.initData(confirmationId);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void handleRulesAndRegulations(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/rules-and-regulations-view.fxml"));
        Parent root = fxmlLoader.load();

        RulesAndRegulationsController controller = fxmlLoader.getController();
        controller.initData(
                "/ca/senecacollege/application/hotelreservationapp/confirmation-view.fxml",
                numGuests,
                checkinDate,
                checkoutDate,
                selectedRooms, // Pass the Map directly
                firstName,
                lastName,
                phoneNumber,
                emailAddress,
                streetName,
                city,
                state,
                postalCode,
                bookingPrice, // Pass the instance variables
                bookingTax,
                bookingTotal
        );

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    public void handleBackToGuestDetails(ActionEvent event) throws IOException {
        // Navigate back to the Guest Details page and pass the data back to repopulate fields
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/guest-details-view.fxml"));
        Parent root = fxmlLoader.load();

        GuestDetailsController controller = fxmlLoader.getController();
        controller.initData(numGuests, checkinDate, checkoutDate, selectedRooms);

        // TODO: You would also need a method in GuestDetailsController to set the text fields
        // with the guest's contact and address details passed back here.

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}