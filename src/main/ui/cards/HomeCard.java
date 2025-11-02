package ui.cards;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;

import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.border.Border;

import ui.BudgetAppUI;

// represents the home page of the application
public class HomeCard extends JPanel {
    private JPanel infoBar;
    
    // constructs the info bar at the top, recent expenses window and 
    // expenses graph 
    public HomeCard() {
        this.setLayout(new BorderLayout());
        initInfoBar();
     //   initRecentExpensesWindow();
       // initExpensesGraph();
    }

    // EFFECTS: creates info bar showing date and total budget etc..
    private void initInfoBar() {
        infoBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoBar.setBackground(BudgetAppUI.customGreen);
     
        initBudgetInfo();
        this.add(infoBar, BorderLayout.NORTH);
    }

    // creates the budget info panel displayed at top right of home page.
    private void initBudgetInfo() {
        JPanel budgetInfoPanel = new JPanel();
        budgetInfoPanel.setLayout(new BoxLayout(budgetInfoPanel, BoxLayout.Y_AXIS));
        

        budgetInfoPanel.add(new JLabel("$ Total Budget: "));
        budgetInfoPanel.add(new JLabel("$ Remaining Budget: "));




        infoBar.add(budgetInfoPanel);

    }

    // EFFECTS: creates panel showing a list of the most recent expenses
    private void initRecentExpensesWindow() {

    }


    // EFFECTS: creates a graph of expenses segregated by category
    private void initExpensesGraph() {

    }





}
