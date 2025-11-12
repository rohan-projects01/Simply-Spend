package ui;

import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.SwingConstants;
import javax.swing.border.Border;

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
        JPanel rightPanel = new JPanel();
        setPanelFeatures(rightPanel);
        setTitle(rightPanel);

        usernameField = new JTextField();
        rightPanel.add(createInputPanel("Username: ", usernameField));

        passwordField = new JPasswordField();
        rightPanel.add(createInputPanel("Password: ", passwordField));



    }



    private JPanel createInputPanel(String label, JTextField inputField) {
        JPanel inputPanel = new JPanel();
        inputPanel.setLayout(new BoxLayout(inputPanel, BoxLayout.Y_AXIS));
        inputField.setAlignmentX(CENTER_ALIGNMENT);

        JLabel inputLabel = new JLabel(label);
        inputLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, ALLBITS, 20));
        inputLabel.setAlignmentX(LEFT_ALIGNMENT);

        inputField.setAlignmentX(LEFT_ALIGNMENT);
        inputField.setMaximumSize(new Dimension(1000, 50));

        inputPanel.add(inputLabel);
        inputPanel.add(inputField);

        return inputPanel;
    }

    // EFFECTS: sets title for JPanel
    private void setTitle(JPanel panel) {
        JLabel titleLabel = new JLabel(getTitle(), SwingConstants.CENTER);
        titleLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 50));
        titleLabel.setAlignmentX(CENTER_ALIGNMENT);
        panel.add(titleLabel);
        panel.add(Box.createVerticalStrut(100));
    }

    // EFFECTS: sets border layout and compound border for a given panel
    private void setPanelFeatures(JPanel panel) {
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        Border raisedbevel = BorderFactory.createRaisedBevelBorder();
        Border loweredbevel = BorderFactory.createLoweredBevelBorder();
        panel.setBorder(BorderFactory.createCompoundBorder(raisedbevel, loweredbevel));
    }




















    protected abstract String getTitle();
}

