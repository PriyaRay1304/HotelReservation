package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.Map;

public class RulesAndRegulationsController {

    // Store booking details passed from the previous screen
    private String previousPath;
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


    // This initData is called from the ConfirmationController (16 arguments)
    public void initData(String previousPath, int numGuests, LocalDate checkinDate, LocalDate checkoutDate, Map<String, Integer> selectedRooms,
                         String firstName, String lastName, String phoneNumber, String emailAddress,
                         String streetName, String city, String state, String postalCode,
                         double price, double tax, double total) {

        this.previousPath = previousPath;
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
    }

    // This new, overloaded initData is called from the BookingCompleteController (1 argument)
    public void initData(String previousPath) {
        this.previousPath = previousPath;
    }

    @FXML
    public void handleAcceptRulesAndContinue(ActionEvent event) throws IOException {
        // Navigate back to the previous screen
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource(previousPath));
        Parent root = fxmlLoader.load();

        if (previousPath.contains("confirmation-view.fxml")) {
            // If coming from confirmation page, pass all data back
            ConfirmationController controller = fxmlLoader.getController();
            controller.initData(
                    numGuests,
                    checkinDate,
                    checkoutDate,
                    selectedRooms,
                    firstName,
                    lastName,
                    phoneNumber,
                    emailAddress,
                    streetName,
                    city,
                    state,
                    postalCode,
                    bookingPrice,
                    bookingTax,
                    bookingTotal
            );
        }

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void handleDeclineAndGoBack(ActionEvent event) throws IOException {
        // For simplicity, this also navigates back to the previous page
        handleAcceptRulesAndContinue(event);
    }
}