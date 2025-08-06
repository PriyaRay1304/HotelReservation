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

public class SelectGuestsController {

    @FXML
    private TextField numGuestsField;

    @FXML
    private Label errorMessageLabel;

    @FXML
    public void handleProceedToDates(ActionEvent event) throws IOException {
        String guestsText = numGuestsField.getText();
        errorMessageLabel.setText(""); // Clear previous errors

        try {
            int numGuests = Integer.parseInt(guestsText);
            if (numGuests > 0) {
                // Load the next page FXML
                FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/select-dates-view.fxml"));
                Parent root = fxmlLoader.load();

                // Get the controller for the new scene and pass the data
                SelectDatesController selectDatesController = fxmlLoader.getController();
                selectDatesController.initData(numGuests);

                // Switch to the new scene
                Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
                Scene scene = new Scene(root);
                stage.setScene(scene);
                stage.show();

            } else {
                errorMessageLabel.setText("Please enter a positive number of guests.");
            }
        } catch (NumberFormatException e) {
            errorMessageLabel.setText("Invalid input. Please enter a whole number for guests.");
        }
    }

    @FXML
    public void handleBackToWelcome(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/welcome-view.fxml"));
        Parent root = fxmlLoader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}