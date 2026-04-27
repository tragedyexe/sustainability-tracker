public class dashcontroller {

    // These connect to your UI elements
    @FXML private TextField amountInput;
    @FXML private ComboBox<String> activityType;
    @FXML private Label scoreLabel;

    private User currentUser = new User(); // Your User object

    // Connects to the "Log Activity" button in the FXML file. The @FXML annotation allows this method to be called when the button is clicked. 
    // Inside this method, we will handle the logic for logging an activity, updating the user's score, and refreshing the display.
    @FXML
    private void handleLogActivity() {
        // 1. Get data
        String type = activityType.getValue();
        int points = Integer.parseInt(amountInput.getText());

        // 2. Update logic
        currentUser.addPoints(points);

        // 3. Update the Screen
        scoreLabel.setText("Score: " + currentUser.getEcoScore());
    }
}