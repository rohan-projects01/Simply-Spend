package ui.cards;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import model.User;
import ui.BudgetAppUI;

// represents the home page of the application
public class HomeCard extends JPanel {
    private JPanel infoBar;
    private JPanel centrePanel;
    private DefaultTableModel modelTable;
    private User currUser;

    // constructs the info bar at the top, recent expenses window and
    // expenses graph
    public HomeCard(User currUser) {
        this.currUser = currUser;
        this.setLayout(new BorderLayout());
        createCentrePanel();
        initInfoBar();
        initExpensesGraph();
        initRecentExpensesWindow();
        this.add(centrePanel, BorderLayout.CENTER);
    }

    // EFFECTS: creates info bar showing date and total budget etc..
    private void initInfoBar() {
        infoBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoBar.setBackground(BudgetAppUI.customGreen);

        initBudgetInfo();
        // JLabel welcomeLabel = new JLabel("Welcome! " + currUser.getUsername());
        // infoBar.add(welcomeLabel, FlowLayout.CENTER);

        this.add(infoBar, BorderLayout.NORTH);
    }

    // EFFECTS: creates panel showing a list of the most recent expenses
    private void initRecentExpensesWindow() {
        JPanel recentExpensesWindow = new JPanel(new BorderLayout());
        recentExpensesWindow.add(new JLabel("Recent Expenses: "), BorderLayout.CENTER);
        recentExpensesWindow.setBorder(BorderFactory.createEmptyBorder(150, 0, 0, 0));
    

       // recentExpensesWindow.add(table, BorderLayout.SOUTH);
        centrePanel.add(recentExpensesWindow);
    }

    // EFFECTS: creates a graph of expenses segregated by category
    private void initExpensesGraph() {
        JPanel expensesGraph = new JPanel();
        expensesGraph.add(new JLabel("GRAPH HERE..."));

        centrePanel.add(expensesGraph);
    }

    // creates the budget info panel displayed at top right of home page.
    private void initBudgetInfo() {
        JPanel budgetInfoPanel = new JPanel();
        budgetInfoPanel.setLayout(new BoxLayout(budgetInfoPanel, BoxLayout.Y_AXIS));

        JLabel totalBudgetLabel = new JLabel("$ Total Budget:   " + currUser.getBudget().getTotalBudget());
        totalBudgetLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 20));

        JLabel remainingBudgetLabel = new JLabel("$ Remaining Budget:   " + currUser.getBudget().getRemainingBudget());
        remainingBudgetLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 20));


        budgetInfoPanel.add(totalBudgetLabel);
        budgetInfoPanel.add(remainingBudgetLabel);

        infoBar.add(budgetInfoPanel);
    }

    // EFFECTS: cretes center panel to hold expenses window and graph in a box
    // layout
    private void createCentrePanel() {
        centrePanel = new JPanel();
        centrePanel.setLayout(new BoxLayout(centrePanel, BoxLayout.Y_AXIS));
    }

    // EFFECTS: creates JTable of expenses made by user.
    private JScrollPane createExpensesTable() {
        String[] columnNames = {
                "Name: ",
                "Price: $",
                "Date: ",
                "Category: ",
                "Debtors: ",
        };

        modelTable = new DefaultTableModel(columnNames, 0);
        JTable expensesTable = new JTable(modelTable);
        JScrollPane scrollPane = new JScrollPane(expensesTable);

        return scrollPane;
    }
 
}
