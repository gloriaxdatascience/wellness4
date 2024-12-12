package com.example.wellness4;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import javafx.scene.control.Label;
import java.io.IOException;
import java.util.LinkedList;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.Button;

public class HelloController {


    public Button historyButton;
    public TextField inputFieldToday;
    // Declare and annotate the UI components using @FXML
    @FXML
    private TextField inputField;

    @FXML
    private Text targetedStepsText;

    @FXML
    private Text achievedStepsText;

    @FXML
    private Label status;

    @FXML
    private Label gapStepsLabel;

    private int targetedSteps;// Variable to store the monthly budget
    private int achievedSteps;// Variable to store the total monthly expenses


    private final LinkedList<String> inputHistory = new LinkedList<>();



    @FXML
    protected void onHelloButtonClick() { //The function of the first Button

        try {
            String userInput = inputField.getText(); //Get the data from the user input
            targetedSteps = Integer.parseInt(userInput); //Conversion from String to Double
            inputHistory.add("1");
            targetedStepsText.setText("Steps goal: " + targetedSteps);// Update the text to show the budget
        } catch(NumberFormatException e){// Handle invalid number input
            targetedStepsText.setText("Are you sure that's an integer? Let's try that again!");// Display error message
        }
    }


    // This method is triggered when the second button is clicked (for expenses)
    @FXML
    protected void onSecondButtonClick() {
        try {
            String userInput = inputFieldToday.getText();// Get the user input for the expense
            int oneExpense = Integer.parseInt(userInput);// Convert the input into a double

            achievedSteps += oneExpense;// Add the expense to the total monthly expenses
            achievedStepsText.setText("The grand total of the last walks: " + achievedSteps);// Display updated expenses

            int balanceDouble = targetedSteps - achievedSteps;// Calculate the remaining balance
            gapStepsLabel.setText("Steps to complete: "+ balanceDouble);// Display the remaining balance

            // Check if the user is financially responsible based on budget and expenses
            if (targetedSteps > achievedSteps) {
                status.setText("Step it up!");// Positive feedback
                status.setStyle("-fx-text-fill: #b20000; -fx-font-weight: bold;");// Green color for good performance
            } else if(targetedSteps == achievedSteps) {
                status.setText("You walked your way to victory!");
                status.setStyle("-fx-text-fill: #b20000; -fx-font-weight: bold;");
            } else {
                status.setText("You're a walking miracle! Keep up the great work!");
                status.setStyle("-fx-text-fill: #b20000; -fx-font-weight: bold;");
            }

            // Update input history after processing the expense input
            updateInputHistory(userInput);

        } catch (NumberFormatException e) {// Handle invalid number input
            achievedStepsText.setText("Are you sure that's an integer? Let's try that again!");
        }
    }

    // This method adds the user's input to the input history list, maintaining a limit of 10 items
    private void updateInputHistory(String input) {
        if (inputHistory.size() == 10) {// Check if the history size exceeds the limit
            inputHistory.removeFirst();// Remove the oldest input if limit is reached
        }
        inputHistory.add(input);// Add the new input to the history
    }

    // This method switches to the second screen when the button is clicked
    public void secondScreenButton() throws IOException {
        // Load the FXML for the second screen
        FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource("secondScreen-view.fxml"));
        Scene secondScene = new Scene(loader.load());// Create a new scene with the loaded FXML
        SecondScreenController mySecondScreenController = loader.getController();
        mySecondScreenController.setInputHistory(inputHistory);
        // Get the controller for the second screen
        //secondScreenController controller = loader.getController();
        //controller.setInputHistory(inputHistory);// Pass the input history to the second screen controller

        // Get the stage from the current scene
        Stage stage = (Stage) historyButton.getScene().getWindow();

        // Set the new scene .on the stage
        stage.setScene(secondScene);
        stage.show();
    }
}
