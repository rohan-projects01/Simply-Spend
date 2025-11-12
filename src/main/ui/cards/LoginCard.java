package ui.cards;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

import model.User;
import model.Users;
import ui.BudgetAppUI;



// Represents the login/signup page of the application
public class LoginCard extends JPanel {
    private Users users;
    private JTextField usernameField;
    private JPasswordField passwordField;
    private BudgetAppUI main;


    // creates the login panel, with login/signup options and
    // their corresponding fields to enter data.
    public LoginCard(BudgetAppUI main, Users users) {
        this.main = main;
        this.users = users;
        this.setLayout(new GridLayout(1, 2));
        initLeftPanel();
        initRightPanel();
    }

    // EFFECTS: creates the left hand side of the screen, mainly the image and
    // background color seen.
    private void initLeftPanel() {
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(new Color(19, 51, 112));
        
        this.add(leftPanel);
    }

    // EFFECTS: creates the right hand side of the screen: the login form.
    private void initRightPanel() {
        JPanel rightPanel = createRightPanel();

        JLabel loginLabel = new JLabel("LOGIN", SwingConstants.CENTER);
        loginLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 50));
        loginLabel.setAlignmentX(CENTER_ALIGNMENT);
        rightPanel.add(loginLabel);
        rightPanel.add(Box.createVerticalStrut(100));

        rightPanel.add(createUsernamePanel());
        rightPanel.add(Box.createVerticalStrut(50));

        rightPanel.add(createPasswordPanel());
        rightPanel.add(Box.createVerticalStrut(30));

        rightPanel.add(loginButtonPanel());
        rightPanel.add(Box.createVerticalStrut(300));
        rightPanel.add(signupButtonPanel());
        
        this.add(rightPanel);
    }

    // EFFECTS: checks if user's credentials exist in list of users,
    // and are the correct values or not. 
    private void checkLogin(Users users) {
        String username = usernameField.getText();
        char[] psChars = passwordField.getPassword();
        String password = new String(psChars);

        if (users.authenticateUser(username, password)) {
            User currentUser = users.findUser(username, password);
            main.setUser(currentUser);
            main.showHomeCard();
            
        } else {
           JOptionPane.showMessageDialog(this, "Invalid credentials entered...");
           usernameField.setText("");
           passwordField.setText("");
        }
    }

    // EFFECTS: creates the password panel and password field for user to enter
    // their password
    private JPanel createPasswordPanel() {
        JPanel passwordPanel = new JPanel();
        passwordPanel.setLayout(new BoxLayout(passwordPanel, BoxLayout.Y_AXIS));
        passwordPanel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel passwordLabel = new JLabel("Password: ");
        passwordLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, ALLBITS, 20));
        passwordLabel.setAlignmentX(LEFT_ALIGNMENT);

        passwordField = new JPasswordField();
        passwordField.setAlignmentX(LEFT_ALIGNMENT);
        passwordField.setMaximumSize(new Dimension(1000, 50));

        passwordPanel.add(passwordLabel);
        passwordPanel.add(passwordField);

        return passwordPanel;
    }

    // EFFECTS: creates the username label and text field for user to enter their
    // username. 
    private JPanel createUsernamePanel() {
        JPanel usernamePanel = new JPanel();
        usernamePanel.setLayout(new BoxLayout(usernamePanel, BoxLayout.Y_AXIS));
        usernamePanel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel usernameLabel = new JLabel("Username: ");
        usernameLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, ALLBITS, 20));
        usernameLabel.setAlignmentX(LEFT_ALIGNMENT);

        usernameField = new JTextField();
        usernameField.setAlignmentX(LEFT_ALIGNMENT);
        usernameField.setMaximumSize(new Dimension(1000, 50));

        usernamePanel.add(usernameLabel);
        usernamePanel.add(usernameField);

        return usernamePanel;
    }

    // EFFECTS: creates JPanel for login form, setting its layout manager, and borders.
    private JPanel createRightPanel() {
        JPanel rightPanel = new JPanel();
        rightPanel.setLayout(new BoxLayout(rightPanel, BoxLayout.Y_AXIS));
        
        Border raisedbevel = BorderFactory.createRaisedBevelBorder();
        Border loweredbevel = BorderFactory.createLoweredBevelBorder();
        rightPanel.setBorder(BorderFactory.createCompoundBorder(raisedbevel, loweredbevel));

        return rightPanel;
    }


    private JPanel loginButtonPanel() {
        JPanel loginButtonPanel = new JPanel();
        loginButtonPanel.setLayout(new BoxLayout(loginButtonPanel, BoxLayout.Y_AXIS));
        loginButtonPanel.setAlignmentX(CENTER_ALIGNMENT);

        JButton loginButton = new JButton("Login");
        loginButton.setMaximumSize(new Dimension(160, 60));
        loginButton.addActionListener(e -> checkLogin(users));

        loginButtonPanel.add(loginButton);
        return loginButtonPanel;
    }

    private JPanel signupButtonPanel() {
        JPanel signupButttonPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));


        JLabel promptLabel = new JLabel("Don't have an account? Sign up here: ");
        JButton signupButton = new JButton("Sign up");
        signupButton.addActionListener(e -> main.showSignupCard());

        signupButttonPanel.add(promptLabel);
        signupButttonPanel.add(signupButton);

        return signupButttonPanel;
    }
}
