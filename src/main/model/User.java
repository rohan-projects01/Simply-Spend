package model;

// Represents a user, with a username, password, and budget associated with them.
public class User {
    private String username;
    private String password;
    private Budget budget;

    // Constructs a user with username, password and no budget associated with them. 
    // Note: budget is added when they actually run the app!
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.budget = null;

    }



}
