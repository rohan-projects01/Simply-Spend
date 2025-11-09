package ui.buttons;

import javax.swing.JButton;

// represents a login button that verifies and logs user in...
public class LoginButton extends JButton {
    private JButton loginButton;

    // creates a login button and performs user auhentication and loading of
    // budget details.
    public LoginButton() {
        loginButton = new JButton("Login");
    }

    // EFFECTS: check if a user object exists with the given username and password
    public void authenticateUser() {

    }



}
