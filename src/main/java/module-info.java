// Module declaration for your JavaFX application.
// This file should be placed directly under src/main/java.
module ca.senecacollege.application.hotelreservationapp {
    // Requires javafx.controls and javafx.fxml for basic JavaFX UI and FXML loading.
    requires javafx.controls;
    requires javafx.fxml;
    requires java.logging; // Required for java.util.logging.Logger

    // Opens the controller package to javafx.fxml so that the FXML loader can access controllers.
    opens ca.senecacollege.application.hotelreservationapp.controller to javafx.fxml;
    // Opens the main package to javafx.fxml if any FXML directly references elements from it (less common).
    // Not strictly necessary for this setup, but good practice if FXML might reference main app.
    opens ca.senecacollege.application.hotelreservationapp.main to javafx.fxml;

    // Exports the main application package so that the JavaFX runtime can launch it.
    exports ca.senecacollege.application.hotelreservationapp.main;
    // Exports the controller package if other modules need to access its public classes.
    exports ca.senecacollege.application.hotelreservationapp.controller;
    // Exports the model package, preparing for your model classes.
}
