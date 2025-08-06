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
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;

public class GenerateReportController {

    @FXML
    private ComboBox<String> reportTypeComboBox;

    @FXML
    private DatePicker startDatePicker;

    @FXML
    private DatePicker endDatePicker;

    @FXML
    private Label reportStatusLabel;

    @FXML
    private VBox reportDisplayArea;

    @FXML
    private Label reportContentLabel;

    @FXML
    public void initialize() {
        ObservableList<String> reportTypes = FXCollections.observableArrayList(
                "Monthly Revenue",
                "Occupancy Rate",
                "Room Availability"
        );
        reportTypeComboBox.setItems(reportTypes);

        // Hide the report display area initially
        reportDisplayArea.setVisible(false);
    }

    @FXML
    public void handleGenerateReport(ActionEvent event) {
        String reportType = reportTypeComboBox.getValue();
        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (reportType == null || startDate == null || endDate == null) {
            reportStatusLabel.setText("Please select a report type and a date range.");
            reportDisplayArea.setVisible(false);
            return;
        }

        reportStatusLabel.setText("Generating " + reportType + " from " + startDate + " to " + endDate + "...");
        reportDisplayArea.setVisible(true);

        // --- Placeholder Logic ---
        // In a real application, you would query your database and process data here
        // based on the selected report type and date range.
        String reportContent = generatePlaceholderReport(reportType, startDate, endDate);
        reportContentLabel.setText(reportContent);
    }

    private String generatePlaceholderReport(String reportType, LocalDate startDate, LocalDate endDate) {
        switch (reportType) {
            case "Monthly Revenue":
                return "Monthly Revenue Report\n\nTotal revenue: $15,000.00\nAverage booking value: $300.00";
            case "Occupancy Rate":
                return "Occupancy Rate Report\n\nAverage occupancy: 85%\nPeak days: Aug 12-14";
            case "Room Availability":
                return "Room Availability Report\n\nRooms available for booking: 15";
            default:
                return "No content for this report type.";
        }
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