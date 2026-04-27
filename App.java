import java.awt.*;
import javax.swing.*;
/* This class represents the main application window. It launches the app and displays the main dashboard as well as manages the navigation between different screens. */
public class App extends JFrame {
    private CardLayout cardLayout;
    private JPanel mainContainer;
    // This variable tracks the logged-in user
    private User currentUser; 

    public App() {
        setTitle("EcoQuest - Sustainability Tracker");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainContainer = new JPanel(cardLayout);

        mainContainer.add(new LoginPage(this), "Login");
        mainContainer.add(new MainDashboard(this), "Dashboard");

        add(mainContainer);
        cardLayout.show(mainContainer, "Login");
    }

    // This method sets the session user when they log in
    public void loginUser(User user) {
        this.currentUser = user;
        showDashboard();
    }

    public void showDashboard() {
        cardLayout.show(mainContainer, "Dashboard");
    }
    
    // Helper method to let other classes access the current user
    public User getCurrentUser() {
        return currentUser;
    }

    // Inside App.java, and allows for the user to log out and return to the login screen. It clears the currentUser variable to end the session and then switches the view back to the Login screen using the CardLayout.
    public void logout() {
    this.currentUser = null; // Clear the persistent session
    cardLayout.show(mainContainer, "Login"); // Switch back to Login screen
}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new App().setVisible(true));
    }
}