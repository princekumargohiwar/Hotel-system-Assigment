package model;

public class User {
    private String username;
    private String password;

    // Default constructor
    public User() {}

    // Parameterized constructor
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }

    // Overloaded constructor (username only)
    public User(String username) {
        this.username = username;
    }

    // Methods
    public boolean validatePassword(String inputPassword) {
        return password != null && password.equals(inputPassword);
    }

    // Getters & Setters
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
}