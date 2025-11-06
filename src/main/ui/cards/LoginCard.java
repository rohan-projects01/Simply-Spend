package ui.cards;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.ImageIcon;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.Border;

// Represents the login/signup page of the application
public class LoginCard extends JPanel {

    // creates the login panel, with login/signup options and
    // their corresponding fields to enter data.
    public LoginCard() {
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

        Border raisedbevel = BorderFactory.createRaisedBevelBorder();
        Border loweredbevel = BorderFactory.createLoweredBevelBorder();
        rightPanel.setBorder(BorderFactory.createCompoundBorder(raisedbevel, loweredbevel));

        JLabel loginLabel = new JLabel("LOGIN");
        loginLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 50));
        rightPanel.add(loginLabel);

        createUserValidationFields();

        this.add(rightPanel);
    }

    private void createUserValidationFields() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'initUserValidationFields'");
    }



}
