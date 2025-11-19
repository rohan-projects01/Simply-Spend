package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

import model.User;
import model.Users;
import observer.ExpenseObserver;
import persistence.JsonReader;
import persistence.JsonWriter;
import ui.cards.ExpensesCard;
import ui.cards.HomeCard;
import ui.cards.LoginCard;
import ui.cards.ProfileCard;
import ui.cards.SaveCard;
import ui.cards.SignupCard;

// Represents the application's main window frame.
public class BudgetAppUI extends JFrame implements ExpenseObserver {
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel cardPanel;
    public static final int BUTTON_WIDTH = 130;
    public static final int BUTTON_HEIGHT = 47;
    public static Color customGreen = new Color(21, 71, 52);
    private List<JButton> buttons;
    private JPanel navBar;
   // private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String JSON_STORE = "./data/budget.json";
    private Users users;
    private User currUser;
    private HomeCard homeCard;

    // constructor sets up JFrame and navBar to switch between cards in application,
    // common
    // to all views.
    public BudgetAppUI() {
        jsonReader = new JsonReader(JSON_STORE);
        loadUsers();
        this.currUser = null;
    //    jsonWriter = new JsonWriter(JSON_STORE);
        frame = new JFrame();
        initCards();
        initJFrame();
        initNavBar();
    }

    // EFFECTS: sets boundaries, location, and closing instructions for JFrame
    // window
    private void initJFrame() {
        frame.setSize(1200, 1000);
        frame.setLocationRelativeTo(null);
        cardLayout.show(cardPanel, "LoginCard");
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // EFFECTS: initalises cards to be used in cardLayout container to represent
    // multiple windows for users to navigate to, to the JFrame.
    private void initCards() {
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(new LoginCard(this, users), "LoginCard");
        cardPanel.add(new SignupCard(this, users), "SignupCard");
        cardPanel.add(new SaveCard(), "SaveCard");
        cardPanel.add(new ProfileCard(), "ProfileCard");

        frame.add(cardPanel, BorderLayout.CENTER);
    }

    // EFFECTS: creates a menu bar with buttons corresponding to each card panel for
    // user to switch to multiple views in the application.
    private void initNavBar() {
        buttons = new ArrayList<>();

        JButton homeButton = new JButton("Home");
        JButton expensesButton = new JButton("Expenses");
        JButton saveButton = new JButton("Save");
        JButton profileButton = new JButton("Profile");

        buttons.add(saveButton);
        buttons.add(expensesButton);
        buttons.add(homeButton);
        buttons.add(profileButton);

        setButtonSizes(buttons);

        navBar = new JPanel(new FlowLayout(FlowLayout.CENTER, 95, 20));
        navBar.setBackground(customGreen);
        addButtonsToNavBar(navBar, buttons);

        homeButton.addActionListener(e -> cardLayout.show(cardPanel, "HomeCard"));
        expensesButton.addActionListener(e -> showExpensesCard());
        saveButton.addActionListener(e -> cardLayout.show(cardPanel, "SaveCard"));
        profileButton.addActionListener(e -> cardLayout.show(cardPanel, "ProfileCard"));

        navBar.setVisible(false);
        frame.add(navBar, BorderLayout.SOUTH);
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

    // MODIFIES; this
    // EFFECTS: loads budget from file.
    private void loadUsers() {
        try {
            users = jsonReader.read();
            System.out.println("Loaded users from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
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
    private void showExpensesCard() {
        cardPanel.add(new ExpensesCard(currUser, homeCard), "ExpensesCard");
        cardLayout.show(cardPanel, "ExpensesCard");
    }

    // // MODIFIES; this
    // // EFFECTS: saves budget to file.
    // private void saveUser() {
    //     try {
    //         jsonWriter.open();
    //         jsonWriter.write(user);
    //         jsonWriter.close();
    //         System.out.println("Saved user to " + JSON_STORE);
    //     } catch (FileNotFoundException e) {
    //         System.out.println("Unable to write file: " + JSON_STORE);
    //     }
    // }

    public User getCurrUser() {
        return currUser;
    }

    @Override
    public void update() {
        //
    }

}
