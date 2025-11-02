package ui;

import java.awt.CardLayout;
import javax.swing.*;

import ui.pages.HomeCard;

// Represents the application's main window frame.
public class BudgetAppUI extends JFrame{
    private JFrame frame;
    private CardLayout cardLayout;
    private JPanel cardPanel;


    public BudgetAppUI() {
        frame = new JFrame();
        initJFrame();
        initCards();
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
        



    }

}
