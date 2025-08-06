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

public class BookingCompleteController {

    @FXML
    private Label confirmationIdLabel;

    public void initData(String confirmationId) {
        confirmationIdLabel.setText("Your Confirmation ID: " + confirmationId);
    }


    // Inside your BookingCompleteController.java file

    // Inside your BookingCompleteController.java file

    @FXML
    public void handleRulesAndRegulations(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/rules-and-regulations-view.fxml"));
        Parent root = fxmlLoader.load();

        RulesAndRegulationsController controller = fxmlLoader.getController();
        controller.initData("/ca/senecacollege/application/hotelreservationapp/booking-complete-view.fxml"); // This line is causing a mismatch.

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

// Keep the rest of your BookingCompleteController.java code as is.

    @FXML
    public void handleReturnToWelcome(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/welcome-view.fxml"));
        Parent root = fxmlLoader.load();

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}