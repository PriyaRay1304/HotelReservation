package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.logging.Level;
import java.util.logging.Logger;

public class FeedbackController {

    private static final Logger logger = Logger.getLogger(FeedbackController.class.getName());

    @FXML
    private TextArea feedbackTextArea;

    @FXML
    private TextField emailField;

    @FXML
    private Label messageLabel;

    @FXML
    public void handleSubmitFeedback(ActionEvent event) {
        String feedbackText = feedbackTextArea.getText().trim();
        String email = emailField.getText().trim();
        messageLabel.setText(""); // Clear previous messages

        if (feedbackText.isEmpty()) {
            messageLabel.setText("Please enter your feedback before submitting.");
            return;
        }

        if (!email.isEmpty()) {
            Pattern emailPattern = Pattern.compile("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$");
            Matcher emailMatcher = emailPattern.matcher(email);
            if (!emailMatcher.matches()) {
                messageLabel.setText("Please enter a valid email address, or leave it blank.");
                return;
            }
        }

        // --- DATABASE INTEGRATION START ---
        // In a real application, you would save this feedback to your database.
        // For now, we'll just log it.
        logger.log(Level.INFO, "Feedback received: \"" + feedbackText + "\" from " + (email.isEmpty() ? "anonymous" : email));
        // --- DATABASE INTEGRATION END ---

        messageLabel.setText("Thank you for your feedback!");
        feedbackTextArea.clear();
        emailField.clear();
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