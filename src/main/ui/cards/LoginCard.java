package ui.cards;


import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;

import model.User;
import model.Users;
import ui.Account;
import ui.BudgetAppUI;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// Represents the login/signup page of the application
public class LoginCard extends Account {

    // creates the login panel, with login/signup options and
    // their corresponding fields to enter data.
    public LoginCard(BudgetAppUI main, Users users) {
        super(main, users);
    }

    @Override
    protected void handleAction() {
        String username = usernameField.getText();
        char[] psChars = passwordField.getPassword();
        String password = new String(psChars);

        if (users.authenticateUser(username, password)) {
            User currentUser = users.findUser(username, password);

            // IMPLEMENTING OBSERVER-SUBJECT RELATIONSHIP
            currentUser.getBudget().addObserver(currentUser);
            currentUser.addObserver(users);

            main.setUser(currentUser);
            main.showHomeCard();

        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials entered...");
            usernameField.setText("");
            passwordField.setText("");
        }
    }

    @Override
    protected String getButtonTitle() {
        return "Login";
    }

    @Override
    protected String getTitle() {
        return "LOGIN";
    }

    @Override
    protected JPanel getPromptPanel() {
        JPanel signupButttonPanel = new JPanel();
        signupButttonPanel.setLayout(new BoxLayout(signupButttonPanel, BoxLayout.X_AXIS));
        signupButttonPanel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel promptLabel = new JLabel("Don't have an account? Sign up here:");
        JButton signupButton = new JButton("Sign up");
        signupButton.addActionListener(e -> main.showSignupCard());

        signupButttonPanel.add(promptLabel);
        signupButttonPanel.add(signupButton);
 
        return signupButttonPanel;
    }

    @Override
    protected int getFormSeperation() {
        return 300;
    }

    @Override
    protected int getFieldSeperation() {
        return 40;
    }

}
