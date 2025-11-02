package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import javax.swing.*;

import ui.pages.ExpensesCard;
import ui.pages.HomeCard;
import ui.pages.SaveOrLoadCard;

// Represents the application's main window frame.
public class BudgetAppUI extends JFrame{
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel cardPanel;


    public BudgetAppUI() {
        frame = new JFrame();
        initJFrame();
        initCards();
        initMenuButtons();
    }



     // EFFECTS: sets boundaries, location, and closing instructions for JFrame window
    private void initJFrame() {
        frame.setSize(1200, 1000);
        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    // EFFECTS: initalises cards to be used in cardLayout container to represent multiple windows 
    // for users to navigate to. 
    private void initCards() {
        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);

        cardPanel.add(new HomeCard(), "HomeCard");
        cardPanel.add(new ExpensesCard(), "ExpensesCard");
        cardPanel.add(new SaveOrLoadCard(), "SaveOrLoadCard");

        frame.add(cardPanel, BorderLayout.CENTER);
    }

    // EFFECTS: initialises the menu buttons corresponding to each card so that user can switch to the
    // respective card in the view.
    private void initMenuButtons() {

    }

}
