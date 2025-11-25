package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import model.Event;
import model.EventLog;
import model.User;
import model.Users;
import persistence.SaveAndLoad;
import ui.cards.AddExpenseCard;
import ui.cards.HomeCard;
import ui.cards.LoginCard;
import ui.cards.SignupCard;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// Represents the application's main window frame.
public class BudgetAppUI extends JFrame {
    private CardLayout cardLayout;
    private JPanel cardPanel;
    public static final int BUTTON_WIDTH = 130;
    public static final int BUTTON_HEIGHT = 47;
    private static Color customGreen = new Color(21, 71, 52);
    private List<JButton> buttons;
    private JPanel navBar;
    private User currUser;
    private HomeCard homeCard;
    private Users users;
    private SaveAndLoad saveAndLoad;

    // constructor sets up JFrame and navBar to switch between cards in application,
    // common to all views.
    public BudgetAppUI() {
        // Loading users to application
        saveAndLoad = SaveAndLoad.getInstance();
        saveAndLoad.loadUsers();
        users = saveAndLoad.getUsers();
        
        // IMPLEMENTING OBSERVER-SUBJECT RELATIONSHIP
        users.addObserver(saveAndLoad);

        this.currUser = null;

        // ADDING EVENT LOGGING
        EventLog.getInstance().clear();
        this.addWindowListener(new WindowAction());
        
        initCards();
        initJFrame();
        initNavBar();
    }

    public static Color getGreen() {
        return customGreen;
    }

    // EFFECTS: sets boundaries, location, and closing instructions for JFrame
    // window
    private void initJFrame() {
        this.setSize(1200, 1000);
        this.setLocationRelativeTo(null);
        cardLayout.show(cardPanel, "LoginCard");
        this.setVisible(true);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // EFFECTS: initalises cards to be used in cardLayout container to represent
    // multiple windows for users to navigate to, to the JFrame.
    private void initCards() {
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(new LoginCard(this, users), "LoginCard");
        cardPanel.add(new SignupCard(this, users), "SignupCard");

        this.add(cardPanel, BorderLayout.CENTER);
    }

    // EFFECTS: creates a menu bar with buttons corresponding to each card panel for
    // user to switch to multiple views in the application.
    private void initNavBar() {
        buttons = new ArrayList<>();

        JButton homeButton = new JButton("Home");
        JButton addExpenseButton = new JButton("Add Expense");
        JButton saveButton = new JButton("Save");
        JButton quitButton = new JButton("Quit");

        buttons.add(saveButton);
        buttons.add(homeButton);
        buttons.add(addExpenseButton);
        buttons.add(quitButton);

        setButtonSizes(buttons);

        navBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 95, 20));
        navBar.setBackground(customGreen);
        addButtonsToNavBar(navBar, buttons);

        homeButton.addActionListener(e -> cardLayout.show(cardPanel, "HomeCard"));
        addExpenseButton.addActionListener(e -> showAddExpenseCard());
        saveButton.addActionListener(e -> performSaving());
        quitButton.addActionListener(e -> dispatchEvent(new WindowEvent(this, WindowEvent.WINDOW_CLOSING)));


        navBar.setVisible(false);
        this.add(navBar, BorderLayout.SOUTH);
    }

    // EFFECTS: saves all user data
    private void performSaving() {
        saveAndLoad.update();
        JOptionPane.showMessageDialog(this, "Data Saved!");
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

    // EFFECTS: sets given user as current user of application
    public void setUser(User user) {
        currUser = user;
    }

    // EFFECTS: sets homeCard as current view
    public void showHomeCard() {
        homeCard = new HomeCard(currUser);
        cardPanel.add(homeCard, "HomeCard");
        navBar.setVisible(true);
        cardLayout.show(cardPanel, "HomeCard");
    }

    // EFFECTS: sets SignupCard as current view
    public void showSignupCard() {
        cardLayout.show(cardPanel, "SignupCard");
    }

    // EFFECTS: sets LoginCard as current view
    public void showLoginCard() {
        cardLayout.show(cardPanel, "LoginCard");
    }

    // EFFECTS: sets Expenses as current view
    private void showAddExpenseCard() {
        cardPanel.add(new AddExpenseCard(currUser), "AddExpenseCard");
        cardLayout.show(cardPanel, "AddExpenseCard");
    }

    public User getCurrUser() {
        return currUser;
    }

    private class WindowAction extends WindowAdapter {

        @Override
        public void windowClosing(WindowEvent e) {
            for (Event event : EventLog.getInstance()) {
                System.out.println(event.getDescription());
            }
            super.windowClosed(e);
        }
    }



}
