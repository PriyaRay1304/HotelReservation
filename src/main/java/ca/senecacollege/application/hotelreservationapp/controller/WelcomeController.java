package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class WelcomeController {

    @FXML
    public void handleKioskBooking(ActionEvent event) throws IOException {
        // Your existing logic to navigate to the next booking step (e.g., select-dates-view.fxml)
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/select-dates-view.fxml"));
        Parent root = fxmlLoader.load();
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
        controller.initData("/ca/senecacollege/application/hotelreservationapp/welcome-view.fxml");

        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @FXML
    public void handleLeaveFeedback(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/feedback-view.fxml"));
        Parent root = fxmlLoader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }


    @FXML
    public void handleAdminLogin(ActionEvent event) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(getClass().getResource("/ca/senecacollege/application/hotelreservationapp/admin-login-view.fxml"));
        Parent root = fxmlLoader.load();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }
}