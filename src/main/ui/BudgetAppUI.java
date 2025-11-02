package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import ui.pages.ExpensesCard;
import ui.pages.HomeCard;
import ui.pages.ProfileCard;
import ui.pages.SaveOrLoadCard;

// Represents the application's main window frame.
public class BudgetAppUI extends JFrame {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    private final int BUTTON_WIDTH = 130;
    private final int BUTTON_HEIGHT = 47;
    private Color customGreen = new Color(21, 71, 52);
    private List<JButton> buttons;

    public BudgetAppUI() {
        frame = new JFrame();
        initJFrame();
        initCards();
        initNavBar();
        initInfoBar();
        initRecentExpensesWindow();
    }

    // EFFECTS: sets boundaries, location, and closing instructions for JFrame
    // window
    private void initJFrame() {
        frame.setSize(1200, 1000);
        frame.setLocationRelativeTo(null);
       // cardLayout.show(cardPanel, "HomeCard");
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // EFFECTS: initalises cards to be used in cardLayout container to represent
    // multiple windows for users to navigate to, to the JFrame.
    private void initCards() {
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(new HomeCard(), "HomeCard");
        cardPanel.add(new ExpensesCard(), "ExpensesCard");
        cardPanel.add(new SaveOrLoadCard(), "SaveOrLoadCard");
        cardPanel.add(new ProfileCard(), "ProfileCard");

        frame.add(cardPanel, BorderLayout.CENTER);
    }

    // EFFECTS: creates a menu bar with buttons corresponding to each card panel for
    // user to switch to multiple views in the application.
    private void initNavBar() {
        buttons = new ArrayList<>();

        JButton homeButton = new JButton("Home");
        JButton expensesButton = new JButton("Expenses");
        JButton saveOrLoadButton = new JButton("Save/Load");
        JButton profileButton = new JButton("Profile");

        buttons.add(homeButton);
        buttons.add(expensesButton);
        buttons.add(saveOrLoadButton);
        buttons.add(profileButton);

        setButtonSizes(buttons);

        JPanel navBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 95, 20));
        navBar.setBackground(customGreen);
        addButtonsToNavBar(navBar, buttons);

        homeButton.addActionListener(e -> cardLayout.show(navBar, "HomeCard"));
        expensesButton.addActionListener(e -> cardLayout.show(navBar, "ExpensesCard"));
        saveOrLoadButton.addActionListener(e -> cardLayout.show(navBar, "SaveOrLoadCard"));
        profileButton.addActionListener(e -> cardLayout.show(navBar, "ProfileCard"));

        frame.add(navBar, BorderLayout.SOUTH);
    }

    // EFFECTS: creates the info bar at the top of the app 
    private void initInfoBar() {

    }

    // EFFECTS: creates the panel where recent expenses will be displayed
    private void initRecentExpensesWindow() {

    }















    // EFFECTS: sets sizes of buttons
    private void setButtonSizes(List<JButton> buttons) {
        for (JButton button : buttons) {
            button.setPreferredSize(new Dimension(BUTTON_WIDTH, BUTTON_HEIGHT));
        }
    }

    // EFFECTS: adds buttons to navigation bar
    private void addButtonsToNavBar(JPanel navBar, List<JButton> buttons) {
        for (JButton button : buttons) {
            navBar.add(button);
        }
    }
}
