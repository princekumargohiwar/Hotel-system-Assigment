package controller;
public class LoginController {
    private final String validUser = "admin";
    private final String validPass = "admin123";
    public String validateLogin(String username, String password) {
        if (username.isEmpty() || password.isEmpty()) return "Fields cannot be empty";
        if (!username.matches("[a-zA-Z0-9]{3,}")) return "Invalid username format";
        if (username.equals(validUser) && password.equals(validPass)) return "SUCCESS";
        return "Invalid credentials";
    }
}