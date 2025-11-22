package ui.cards;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;

import java.awt.FlowLayout;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;

import javax.swing.table.DefaultTableModel;


import model.AbstractExpense;
import model.Debtor;
import model.User;
import model.VariableExpense;
import observer.Observer;
import ui.BudgetAppUI;
import ui.cards.operations.PaidByDebtorCard;
import ui.cards.operations.RemoveExpensesCard;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// represents the home page of the application
public class HomeCard extends JPanel implements Observer {
    private JPanel infoBar;
    private JPanel centrePanel;
    private static DefaultTableModel modelTable;
    private User currUser;
    private JScrollPane scrollPane;
    private JLabel totalBudgetLabel;
    private JLabel remainingBudgetLabel;
    private JComboBox<String> comboBox;
    private List<AbstractExpense> expenses;
    private JLabel totalSpendLabel;

    // constructs the info bar at the top, recent expenses window and
    // expenses graph
    public HomeCard(User currUser) {
        this.currUser = currUser;
        currUser.addObserver(this);

        this.setLayout(new BorderLayout());
        createCentrePanel();
        initInfoBar();
        initExpensesOptions();
        createExpensesTable();
        initRecentExpensesWindow();
        this.add(centrePanel, BorderLayout.CENTER);
    }

    // EFFECTS: creates info bar showing date and total budget etc..
    private void initInfoBar() {
        infoBar = new JPanel(new BorderLayout());
        infoBar.setBackground(BudgetAppUI.getGreen());

        initBudgetInfo();
        initChoiceOption();

        this.add(infoBar, BorderLayout.NORTH);
    }

    // Creates JComboBox of categories for user to filter the main JTable by
    // category
    private void initChoiceOption() {
        JPanel wrapper = new JPanel(new FlowLayout(FlowLayout.LEFT));
        wrapper.setBackground(BudgetAppUI.getGreen());
        JLabel category = new JLabel("Select Category: ");
        category.setForeground(Color.WHITE);
        

        String[] categories = {
                "ALL",
                "GROCERIES",
                "RENT",
                "ENTERTAINMENT",
                "UTILITIES",
                "OTHER"
        };

        comboBox = new JComboBox<>(categories);
        comboBox.addActionListener(e -> filterTable());
        wrapper.add(category);
        wrapper.add(comboBox);
        infoBar.add(wrapper, BorderLayout.EAST);
    }

    // EFFECTS: creates panel showing a list of the most recent expenses
    private void initRecentExpensesWindow() {
        centrePanel.add(scrollPane, BorderLayout.CENTER);
    }

    // EFFECTS: creates options to perform expenses on expenses
    private void initExpensesOptions() {
        JPanel expensesOptions = new JPanel(new BorderLayout());
        JPanel leftPanel = new JPanel();
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        CardLayout cardLayout = new CardLayout();
        JPanel rightPanel = new JPanel(cardLayout);

        RemoveExpensesCard re = new RemoveExpensesCard(currUser);
        PaidByDebtorCard pe = new PaidByDebtorCard(currUser);
        // EditBudgetCard eb = new EditBudgetCard(currUser);

        JButton removeExpense = new JButton("Remove Expense");
        rightPanel.add(re, "removeExpenseCard");
        removeExpense.addActionListener(e -> cardLayout.show(rightPanel, "removeExpenseCard"));

        JButton paidByDebtor = new JButton("Paid By Debtor");
        rightPanel.add(pe, "paidByDebtorCard");
        paidByDebtor.addActionListener(e -> cardLayout.show(rightPanel, "paidByDebtorCard"));

        leftPanel.add(removeExpense);
        leftPanel.add(paidByDebtor);
        leftPanel.setBorder(BorderFactory.createLoweredBevelBorder());

        expensesOptions.add(rightPanel, BorderLayout.CENTER);
        expensesOptions.add(leftPanel, BorderLayout.WEST);

        centrePanel.add(expensesOptions, BorderLayout.NORTH);
    }

    // creates the budget info panel displayed at top right of home page.
    private void initBudgetInfo() {
        JPanel budgetInfoPanel = new JPanel();
        budgetInfoPanel.setBackground(BudgetAppUI.getGreen());
        budgetInfoPanel.setLayout(new BoxLayout(budgetInfoPanel, BoxLayout.Y_AXIS));

        totalBudgetLabel = new JLabel("$ Total Budget:   " + currUser.getBudget().getTotalBudget());
        totalBudgetLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 20));
        totalBudgetLabel.setForeground(Color.WHITE);

        remainingBudgetLabel = new JLabel("$ Remaining Budget:   " + currUser.getBudget().getRemainingBudget());
        remainingBudgetLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 20));
        remainingBudgetLabel.setForeground(Color.WHITE);

        totalSpendLabel = new JLabel("$ Total Spent: " + currUser.getBudget().getTotalSpent());
        totalSpendLabel.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 20));
        totalSpendLabel.setForeground(Color.WHITE);

        budgetInfoPanel.add(totalBudgetLabel);
        budgetInfoPanel.add(remainingBudgetLabel);
        budgetInfoPanel.add(totalSpendLabel);

        infoBar.add(budgetInfoPanel, BorderLayout.WEST);
    }

    // EFFECTS: cretes center panel to hold expenses window and graph in a box
    // layout
    private void createCentrePanel() {
        centrePanel = new JPanel();
        centrePanel.setLayout(new BorderLayout());
    }

    // EFFECTS: creates JTable of expenses made by user.
    private void createExpensesTable() {
        String[] columnNames = {
                "Name",
                "Price",
                "Date",
                "Debtors",
                "Category",
        };

        modelTable = new DefaultTableModel(columnNames, 0);
        JTable expensesTable = new JTable(modelTable);
        expensesTable.setGridColor(Color.BLACK);
        expensesTable.getTableHeader().setOpaque(false);
        expensesTable.getTableHeader().setBackground(Color.LIGHT_GRAY);
        expensesTable.setBackground(new Color(203, 195, 173));
        expensesTable.setFillsViewportHeight(true);
        loadExpenses();
        scrollPane = new JScrollPane(expensesTable);
    }

    private void loadExpenses() {
        expenses = currUser.getBudget().getExpenses();

        for (AbstractExpense e : expenses) {
            List<String> debtorNames = new ArrayList<>();
            VariableExpense ex = (VariableExpense) e;

            for (Debtor d : ex.getDebtors()) {
                debtorNames.add(d.getName());
            }

            Object[] row = {
                    ex.getDescription(),
                    ex.getPrice(),
                    ex.getDate(),
                    debtorNames,
                    ex.getCategory()
            };
            modelTable.addRow(row);
        }
    }

    // EFFECTS: adds an expense to the main expenses table
    public void addExpenseToTable(AbstractExpense e) {
        VariableExpense ve = (VariableExpense) e;
        List<String> debtorNames = new ArrayList<>();

        for (Debtor d : ve.getDebtors()) {
            debtorNames.add(d.getName());
        }

        Object[] row = {
                ve.getDescription(),
                ve.getPrice(),
                ve.getDate(),
                debtorNames,
                ve.getCategory(),
        };
        modelTable.addRow(row);
    }

    @Override
    // EFFECTS: updates JLabels and Expenses JTable
    public void update() {
        totalBudgetLabel.setText("$ Total Budget:   " + currUser.getBudget().getTotalBudget());
        remainingBudgetLabel.setText("$ Remaining Budget:   " + currUser.getBudget().getRemainingBudget());
        totalSpendLabel.setText("$ Total Spent: " + currUser.getBudget().getTotalSpent());
        expenses = currUser.getBudget().getExpenses();
        modelTable.setRowCount(0);
        loadExpenses();
        checkNotifications();
    }

    // EFFECTS: check for low budget and over budget warnings
    private void checkNotifications() {
        if (currUser.getBudget().getRemainingBudget() <= 0) {
            JOptionPane.showMessageDialog(this, "Over Budget!!!");
            return;
        }

        if (currUser.getBudget().getRemainingBudget() < currUser.getLowBudgetWarning()) {
            JOptionPane.showMessageDialog(this, "Your Budget is Low!!!");
        }

    }

    // EFFECTS: clears table
    private void filterTable() {
        if (initialOptions()) {
            return; 
        }

        List<AbstractExpense> filtered = new ArrayList<>();

        for (AbstractExpense e : expenses) {
            if (e.getCategory().toString().equals(comboBox.getSelectedItem())) {
                filtered.add(e);
            }
        }

        for (AbstractExpense e : filtered) {
            List<String> debtorNames = new ArrayList<>();
            VariableExpense ex = (VariableExpense) e;

            for (Debtor d : ex.getDebtors()) {
                debtorNames.add(d.getName());
            }
            Object[] row = {
                    ex.getDescription(), ex.getPrice(),
                    ex.getDate(),
                    debtorNames,
                    ex.getCategory()
            };
            modelTable.addRow(row);
        }

    }

    private Boolean initialOptions() {
        modelTable.setRowCount(0);

        if (comboBox.getSelectedItem().equals("ALL")) {
            loadExpenses();
            return true;
        } else {
            return false;
        }
    }

}
