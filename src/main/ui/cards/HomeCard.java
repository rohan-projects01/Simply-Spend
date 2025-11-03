package ui.cards;

import java.awt.BorderLayout;
import java.awt.FlowLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

import model.AbstractExpense;
import model.Budget;
import ui.BudgetAppUI;

// represents the home page of the application
public class HomeCard extends JPanel {
    private JPanel infoBar;
    private Budget budget;
    private JPanel centrePanel;
    private DefaultTableModel modelTable;

    // constructs the info bar at the top, recent expenses window and
    // expenses graph
    public HomeCard(Budget budget) {
        this.setLayout(new BorderLayout());
        this.budget = budget;
        createCentrePanel();
        initInfoBar(budget);
        initExpensesGraph();
        initRecentExpensesWindow();
        this.add(centrePanel, BorderLayout.CENTER);
    }

    // EFFECTS: creates info bar showing date and total budget etc..
    private void initInfoBar(Budget budget) {
        infoBar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        infoBar.setBackground(BudgetAppUI.customGreen);

        initBudgetInfo(budget);

        this.add(infoBar, BorderLayout.NORTH);
    }

    // EFFECTS: creates panel showing a list of the most recent expenses
    private void initRecentExpensesWindow() {
        JPanel recentExpensesWindow = new JPanel(new BorderLayout());
        recentExpensesWindow.add(new JLabel("Recent Expenses: "), BorderLayout.CENTER);
        recentExpensesWindow.setBorder(BorderFactory.createEmptyBorder(150, 0, 0, 0));
        JTable table = createExpensesTable();

        recentExpensesWindow.add(table, BorderLayout.SOUTH);
        centrePanel.add(recentExpensesWindow);
    }

    // EFFECTS: creates a graph of expenses segregated by category
    private void initExpensesGraph() {
        JPanel expensesGraph = new JPanel();
        expensesGraph.add(new JLabel("GRAPH HERE..."));

        centrePanel.add(expensesGraph);
    }

    // creates the budget info panel displayed at top right of home page.
    private void initBudgetInfo(Budget budget) {
        JPanel budgetInfoPanel = new JPanel();
        budgetInfoPanel.setLayout(new BoxLayout(budgetInfoPanel, BoxLayout.Y_AXIS));

        JLabel totalBudgetLabel = new JLabel("$ Total Budget:   " + budget.getTotalBudget());
        JLabel remainingBudgetLabel = new JLabel("$ Remaining Budget:   " + budget.getRemainingBudget());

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
    private JTable createExpensesTable() {
        String[] columnNames = {
                "Name: ",
                "Price: $",
                "Date: ",
                "Category: ",
                "Debtors: ",
        };

        modelTable = new DefaultTableModel(columnNames, 0);
        JTable expensesTable = new JTable(modelTable);

        updateTable();
        return expensesTable;
    }

    public void updateTable() {
        modelTable.setRowCount(0);

        for (AbstractExpense expense : budget.getExpenses()) {
            modelTable.insertRow(0, new Object[] {
                expense.getDescription(),
                Double.toString(expense.getPrice()),
                expense.getDate().toString(),
                "empty",
                "empty"
            });
        }
    }
}
