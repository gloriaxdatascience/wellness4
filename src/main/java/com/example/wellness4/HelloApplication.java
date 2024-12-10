package com.example.wellness4; // Defines package name

import javafx.application.Application; // Imports Application class for JavaFX
import javafx.fxml.FXMLLoader; // Imports FXMLLoader for loading FXML files
import javafx.scene.Scene; // Imports Scene class for creating application scene
import javafx.stage.Stage; // Imports Stage class for creating application window

import java.io.IOException; // Imports IOException for handling potential exceptions

public class HelloApplication extends Application { // Main application class
    @Override
    public void start(Stage stage) throws IOException { // Override start method from Application
        FXMLLoader fxmlLoader = new FXMLLoader(HelloApplication.class.getResource("wellness-view.fxml")); // Load FXML file
        Scene scene = new Scene(fxmlLoader.load()); // Create scene from loaded FXML and set size
        stage.setTitle("Step It Like It’s Hot"); // Set application window title
        stage.setScene(scene);// Set the scene for the stage
        stage.show();// Show the application window
    }

    public static void main(String[] args) { // Main method, program entry point

        launch(); // Launch the JavaFX application

    }
}
