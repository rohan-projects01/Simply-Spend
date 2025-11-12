package ui;

import java.awt.Color;
import java.awt.GridLayout;

import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;

import model.Users;

public abstract class Account extends JPanel {
    protected Users users;
    protected BudgetAppUI main;
    protected JTextField usernameField;
    protected JPasswordField passwordField;

    public Account(BudgetAppUI main, Users users) {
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


    }


    

}
