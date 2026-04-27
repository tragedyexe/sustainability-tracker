import java.awt.*;
import java.util.List;
import javax.swing.*;

public class LoginPage extends JPanel {
    private JTextField userField;
    private JPasswordField passField;
    private App mainApp; // Reference to switch screens

    public LoginPage(App app) {
        this.mainApp = app;
        /*
         * This section utilizes Java Swing to create a simple login interface. It uses a GridBagLayout to center the login box on the screen,
         *and a GridLayout inside the box to neatly arrange the components (title, labels, text fields). 
         *The buttons are styled with a green background to fit the eco-friendly theme.  
         */

        // 1. Setup Layout (GridBagLayout centers everything)
        setLayout(new GridBagLayout());
        setBackground(new Color(240, 255, 240)); // A light "Honeydew" green for the nature theme

        // 2. Create the Login Box (The "Card")
        JPanel loginPanel = new JPanel();
        loginPanel.setLayout(new GridLayout(5, 1, 10, 10));
        loginPanel.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        loginPanel.setBackground(Color.WHITE);

        // 3. Components
        JLabel title = new JLabel("EcoQuest Login", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 18));
        
        userField = new JTextField(15);
        passField = new JPasswordField(15);
        JButton loginBtn = new JButton("Login");
        JButton registerBtn = new JButton("Register New Account");

        // Style the buttons
        loginBtn.setBackground(new Color(46, 139, 87));
        loginBtn.setForeground(Color.WHITE);

        // 4. Add components to the box
        loginPanel.add(title);
        loginPanel.add(new JLabel("Username:"));
        loginPanel.add(userField);
        loginPanel.add(new JLabel("Password:"));
        loginPanel.add(passField);
        
        // 5. Add Buttons Panel
        JPanel btnPanel = new JPanel(new FlowLayout());
        btnPanel.setOpaque(false);
        btnPanel.add(loginBtn);
        btnPanel.add(registerBtn);

        // 6. Final Assembly
        JPanel container = new JPanel(new BorderLayout());
        container.add(loginPanel, BorderLayout.CENTER);
        container.add(btnPanel, BorderLayout.SOUTH);
        
        add(container); // Added to the GridBagLayout (centers it automatically)

        // --- THE LOGIC --- Two buttons were created and their action listeners are defined below. The login button checks the credentials against the saved users, while the register button creates a new user and saves it.
        
        // Login Action - When the user clicks "Login", we check their credentials against the saved users. The action listener calls the handleLogin() method, which performs the following steps:
        // 1. Load the list of users from users.dat using FileManager.loadUsers().
        // 2. Iterate through the list to check if any user's username and password match the input.
        // 3. If a match is found, we call mainApp.loginUser(u) to set the active user and switch to the dashboard.

        loginBtn.addActionListener(e -> handleLogin());

        // Register Action
        // When the user clicks "Register New Account", we want to create a new user with the entered username and password. The action listener calls the handleRegister() method, which performs the following steps:
        // 1. Check if the username and password fields are not empty. If they are empty, show an error message.
        // 2. Load the existing list of users from users.dat.  
        // 3. Create a new User object with the entered username and password, and add it to the list.
        // 4. Save the updated list back to users.dat using FileManager.saveUsers().
        
        registerBtn.addActionListener(e -> handleRegister());
    }

    private void handleLogin() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());
        
        // 1. Load the list of users from users.dat
        List<User> users = FileManager.loadUsers(); 
        
        for (User u : users) {
            // 2. Check if credentials match
            if (u.getUsername().equals(user) && u.getPassword().equals(pass)) {
                
                // IMPROVEMENT FOR PERSISTENCE: 
                // Instead of mainApp.showDashboard(), use loginUser(u)
                // This tells the App class exactly which user is active.
                mainApp.loginUser(u); 
                return;
            }
        }
        
        // 3. Show error if no match found
        JOptionPane.showMessageDialog(this, "Invalid credentials!");
    }

    private void handleRegister() {
        String user = userField.getText();
        String pass = new String(passField.getPassword());

        if (user.isEmpty() || pass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill in all fields.");
            return;
        }

        List<User> users = FileManager.loadUsers();
        users.add(new User(user, pass));
        FileManager.saveUsers(users);
        
        JOptionPane.showMessageDialog(this, "Account Created! Click Login.");
    }
}