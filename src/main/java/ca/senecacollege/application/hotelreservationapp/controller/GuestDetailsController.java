package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class GuestDetailsController {

    @FXML
    private Label roomSelectionSummaryLabel;

    @FXML
    private TextField firstNameField;

    @FXML
    private TextField lastNameField;

    @FXML
    private TextField phoneNumberField;

    @FXML
    private TextField emailAddressField;

    @FXML
    private TextField streetNameField;

    @FXML
    private TextField cityField;

    @FXML
    private ComboBox<String> stateComboBox;

    @FXML
    private TextField postalCodeField;

    @FXML
    private Label errorMessageLabel;

    private int numGuests;
    private LocalDate checkinDate;
    private LocalDate checkoutDate;
    private Map<String, Integer> selectedRooms;

    @FXML
    public void initialize() {
        // Populate the ComboBox with Canadian provinces and US states
        ObservableList<String> statesAndProvinces = FXCollections.observableArrayList(
                "Alberta", "British Columbia", "Manitoba", "New Brunswick", "Newfoundland and Labrador",
                "Nova Scotia", "Ontario", "Prince Edward Island", "Quebec", "Saskatchewan",
                "Alabama", "Alaska", "Arizona", "Arkansas", "California", "Colorado", "Connecticut",
                "Delaware", "Florida", "Georgia", "Hawaii", "Idaho", "Illinois", "Indiana", "Iowa",
                "Kansas", "Kentucky", "Louisiana", "Maine", "Maryland", "Massachusetts", "Michigan",
                "Minnesota", "Mississippi", "Missouri", "Montana", "Nebraska", "Nevada", "New Hampshire",
                "New Jersey", "New Mexico", "New York", "North Carolina", "North Dakota", "Ohio",
                "Oklahoma", "Oregon", "Pennsylvania", "Rhode Island", "South Carolina", "South Dakota",
                "Tennessee", "Texas", "Utah", "Vermont", "Virginia", "Washington", "West Virginia",
                "Wisconsin", "Wyoming"
        );
        stateComboBox.setItems(statesAndProvinces);
    }

    public void initData(int numGuests, LocalDate checkinDate, LocalDate checkoutDate, Map<String, Integer> selectedRooms) {
        this.numGuests = numGuests;
        this.checkinDate = checkinDate;
        this.checkoutDate = checkoutDate;
        this.selectedRooms = selectedRooms;

        StringBuilder summary = new StringBuilder("You have selected ");
        boolean first = true;
        for (Map.Entry<String, Integer> entry : selectedRooms.entrySet()) {
            if (entry.getValue() > 0) {
                if (!first) {
                    summary.append(", ");
                }
                summary.append(entry.getValue()).append(" x ").append(entry.getKey());
                first = false;
            }
        }
        summary.append(".");
        roomSelectionSummaryLabel.setText(summary.toString());
    }

    @FXML
    public void handleProceedToConfirmation(ActionEvent event) throws IOException {
        errorMessageLabel.setText("");

        // Validation for required fields
        if (firstNameField.getText().trim().isEmpty() ||
                lastNameField.getText().trim().isEmpty() ||
                phoneNumberField.getText().trim().isEmpty() ||
                emailAddressField.getText().trim().isEmpty() ||
                streetNameField.getText().trim().isEmpty() ||
                cityField.getText().trim().isEmpty() ||
                stateComboBox.getValue() == null ||
                postalCodeField.getText().trim().isEmpty()) {
            errorMessageLabel.setText("Please fill in all the required fields.");
            return;
        }

        // Basic phone number validation (e.g., 10 digits)
        Pattern phonePattern = Pattern.compile("^\\d{10}$");
        Matcher phoneMatcher = phonePattern.matcher(phoneNumberField.getText().trim());
        if (!phoneMatcher.matches()) {
            errorMessageLabel.setText("Please enter a valid 10-digit phone number.");
            return;
        }

        // Basic email validation
        Pattern emailPattern = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");
        Matcher emailMatcher = emailPattern.matcher(emailAddressField.getText().trim());
        if (!emailMatcher.matches()) {
            errorMessageLabel.setText("Please enter a valid email address.");
            return;
        }

        // --- NAVIGATION LOGIC ---
        // Load the new FXML for the Confirmation page
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/confirmation-view.fxml"));
        Parent root = fxmlLoader.load();

        // Pass all the gathered data to the new controller
        ConfirmationController confirmationController = fxmlLoader.getController();
        confirmationController.initData(
                numGuests, checkinDate, checkoutDate, selectedRooms,
                firstNameField.getText(), lastNameField.getText(), phoneNumberField.getText(),
                emailAddressField.getText(), streetNameField.getText(), cityField.getText(),
                stateComboBox.getValue(), postalCodeField.getText()
        );

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void handleBackToRoomSelection(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/select-room-view.fxml"));
        Parent root = fxmlLoader.load();

        SelectRoomController selectRoomController = fxmlLoader.getController();
        selectRoomController.initData(numGuests, checkinDate, checkoutDate);

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void handleRulesAndRegulations(ActionEvent event) {
        // This is a placeholder for the rules and regulations logic.
        // You would typically open a new window or dialog box with the information.
        System.out.println("Displaying Rules and Regulations...");
    }
}