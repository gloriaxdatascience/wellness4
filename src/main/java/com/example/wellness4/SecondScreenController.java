package com.example.wellness4;

import javafx.fxml.FXML;
import javafx.scene.control.Button; // Button to return to the main screen
import javafx.scene.control.TextArea;// TextArea to display the input history
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;


import java.io.IOException;
import java.util.List;

public class SecondScreenController {

    @FXML
    private Button historyButton;// Button to go back to the main screen

    @FXML
    private TextArea historyArea; // Use a TextArea to display the history

    private List<String> inputHistory;// List to store the input history passed from the main screen

    // This method is triggered when the user clicks the 'Go Back' button
    @FXML
    private void goBack() throws IOException {
        // Load the FXML for the first (main) screen (wellness-view.fxml)
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("wellness-view.fxml"));
        Scene firstScene = new Scene(loader.load());// Create a scene for the first screen

        // Get the current stage (window) and set the new scene (main screen)
        Stage stage = (Stage) historyButton.getScene().getWindow();
        stage.setScene(firstScene);// Switch to the main screen
    }

    // Setter method to receive the input history list from the main screen controller
    public void setInputHistory(List<String> inputHistory) {
        this.inputHistory = inputHistory;// Store the input history
        updateHistoryDisplay();// Update the TextArea with the input history
    }

    // This method updates the TextArea to display the input history
    private void updateHistoryDisplay() {
        // Check if the input history is not null and not empty
        if (inputHistory != null && !inputHistory.isEmpty()) {
            StringBuilder historyBuilder = new StringBuilder("The epic saga of your last 10 walks:\n");// Start the history text
            // Iterate through the input history and append each input to the history string
            for (String input : inputHistory) {
                historyBuilder.append(input).append("\n");// Add each input followed by a newline
            }
            historyArea.setText(historyBuilder.toString());// Display the formatted history in the TextArea
        }
    }
}
