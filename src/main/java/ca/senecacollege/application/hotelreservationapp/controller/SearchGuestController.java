package ca.senecacollege.application.hotelreservationapp.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.stream.Collectors;

public class SearchGuestController {

    @FXML
    private TextField searchField;

    @FXML
    private TableView<Guest> guestTableView;

    @FXML
    private TableColumn<Guest, Integer> guestIdColumn;

    @FXML
    private TableColumn<Guest, String> nameColumn;

    @FXML
    private TableColumn<Guest, String> phoneColumn;

    @FXML
    private TableColumn<Guest, String> emailColumn;

    private ObservableList<Guest> allGuests;

    @FXML
    public void initialize() {
        // Sample data to simulate a booking database
        allGuests = FXCollections.observableArrayList(
                new Guest(1, "Priya Ray", "1234567890", "priya.ray@example.com"),
                new Guest(2, "Jane Doe", "0987654321", "jane.doe@example.com"),
                new Guest(3, "John Smith", "1122334455", "john.smith@example.com")
        );

        // Set up the table columns
        guestIdColumn.setCellValueFactory(new PropertyValueFactory<>("guestId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        emailColumn.setCellValueFactory(new PropertyValueFactory<>("email"));

        // Populate the table with all guests initially
        guestTableView.setItems(allGuests);
    }

    @FXML
    public void handleSearch(ActionEvent event) {
        String searchText = searchField.getText().toLowerCase();

        ObservableList<Guest> filteredGuests = allGuests.stream()
                .filter(guest -> guest.getName().toLowerCase().contains(searchText) || guest.getPhone().contains(searchText))
                .collect(Collectors.toCollection(FXCollections::observableArrayList));

        guestTableView.setItems(filteredGuests);
        System.out.println("Searching for: " + searchText);
    }

    @FXML
    public void handleViewGuestDetails(ActionEvent event) {
        // TODO: Implement logic to view details of the selected guest.
    }

    @FXML
    public void handleEditGuestInfo(ActionEvent event) {
        // TODO: Implement logic to edit the info of the selected guest.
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

    // A simple model class for a Guest
    public static class Guest {
        private final int guestId;
        private final String name;
        private final String phone;
        private final String email;

        public Guest(int guestId, String name, String phone, String email) {
            this.guestId = guestId;
            this.name = name;
            this.phone = phone;
            this.email = email;
        }

        // Getters for the TableView to work
        public int getGuestId() { return guestId; }
        public String getName() { return name; }
        public String getPhone() { return phone; }
        public String getEmail() { return email; }
    }
}