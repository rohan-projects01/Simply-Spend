package ui.cards;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextField;

import model.Budget;
import model.User;
import model.Users;
import ui.Account;
import ui.BudgetAppUI;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// Represents a signup screen for user to create an account, with username
// password and sets a total budget and low warning amount as well.
public class SignupCard extends Account {
    private JTextField budgetField;

    public SignupCard(BudgetAppUI main, Users users) {
        super(main, users);
    }

    @Override
    protected void handleAction() {
        String username = usernameField.getText();
        char[] psChars = passwordField.getPassword();
        String password = new String(psChars);
        Double totalBudget = Double.parseDouble(budgetField.getText());

        // if no user exists -> create one...
        if (!users.authenticateUser(username, password)) {
            User newUser = new User(username, password);
            newUser.setBudget(new Budget(totalBudget));

            users.addUser(newUser);
            main.setUser(newUser);
            main.showHomeCard();
        } else {
            JOptionPane.showMessageDialog(this, "Account already exists...");
            usernameField.setText("");
            passwordField.setText("");
        }
    }

    @Override
    protected String getButtonTitle() {
        return "Sign up";
    }

    @Override
    protected String getTitle() {
        return "SIGN UP";
    }

    @Override
    protected JPanel getPromptPanel() {
        JPanel loginButtonPanel = new JPanel();
        loginButtonPanel.setLayout(new BoxLayout(loginButtonPanel, BoxLayout.X_AXIS));
        loginButtonPanel.setAlignmentX(CENTER_ALIGNMENT);

        JLabel promptLabel = new JLabel("Already have an account? Log in here: ");
        JButton signupButton = new JButton("Login");
        signupButton.addActionListener(e -> main.showLoginCard());

        loginButtonPanel.add(promptLabel);
        loginButtonPanel.add(signupButton);
 
        return loginButtonPanel;
    }

    @Override
    protected void hookMethod(JPanel panel) {
        createBudget(panel);
       // createWarningAmt(panel);
    }

    // private void createWarningAmt(JPanel panel) {
    //     warningAmtField = new JTextField();
    //     panel.add(createInputPanel("Low Warning Amount: ", warningAmtField));
    //     panel.add(Box.createVerticalStrut(40));
    // }

    private void createBudget(JPanel panel) {
        budgetField = new JTextField();
        panel.add(createInputPanel("Total Budget: ", budgetField));
        panel.add(Box.createVerticalStrut(40));
    }

    @Override
    protected int getFormSeperation() {
        return 180;
    }

    @Override
    protected int getFieldSeperation() {
        return 40;
    }

}
