import java.io.Serializable;

/**
 * The User class represents a player in an eco-friendly quest application.
 * It stores user credentials, their environmental score (ecoScore), and their
 * activity streak. This class implements Serializable so that user data can
 * be saved to disk and loaded later (e.g., between game sessions). (saved to users.dat)
 * 
 * @author Destiny Green
 * @version 1.0
 */

public class User implements Serializable {
    // serialVersionUID ensures that saved data remains compatible 
    // even if you change the class slightly later.
    private static final long serialVersionUID = 1L;

/**
     * The player's chosen username and password.
     * - Type: String (text)
     * - Private: can only be accessed through getter/setter
     * - Will be serialized (saved) because it's not marked 'transient'
     */
    private String username;
    private String password;
    private int ecoScore;
// not used initially but can be implemented later to track consecutive days of activity
    private int streak; 

    // Constructor
// Step 1: Allocate memory for a new User object
// Step 2: Call the constructor
// Step 3: Inside constructor for example reference:
//         this.username = "Alice";     // Store "Alice" in username field
//         this.password = "secret123"; // Store "secret123" in password field  
//         this.ecoScore = 0;           // Set ecoScore to 0
//         this.streak = 0;             // Set streak to 0
// Step 4: Return reference to new object

    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.ecoScore = 0;
        this.streak = 0;
    }

    // Getters
    /*These methods allow for the username, password, and ecoScore to be accessed from outside the class. */

    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public int getEcoScore() { return ecoScore; }

    // Setters (Used when the user completes a quest)
    public void setEcoScore(int ecoScore) { this.ecoScore = ecoScore; }
    
    @Override
    public String toString() {
        return "User: " + username + " | Score: " + ecoScore;
    }
}