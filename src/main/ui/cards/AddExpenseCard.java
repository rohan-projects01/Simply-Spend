package ui.cards;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

import com.github.lgooddatepicker.components.DatePicker;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import model.Debtor;
import model.ExpenseCategories;
import model.User;
import model.VariableExpense;
import ui.BudgetAppUI;

@ExcludeFromJacocoGeneratedReport
// Represents a form that user fills out to add an expense.
public class AddExpenseCard extends JPanel {
    private JPanel formPanel;
    private JTextField nameField;
    private JTextField priceField;
    private DatePicker datePicker;
    private DefaultTableModel model;
    private User currUser;
    private JTable debtorTable;
    private JComboBox<ExpenseCategories> comboBox;

    // initialises form that users see.
    public AddExpenseCard(User currUser) {

        this.currUser = currUser;
        this.setBackground(BudgetAppUI.getGreen());
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setFormPanel();
        setTitle();
        setName();
        setPrice();
        setDate();
        setDebtors();
        setCategory();
        setSubmit();
        this.add(formPanel);
    }

    private void setFormPanel() {
        formPanel = new JPanel(new GridBagLayout());

        formPanel.setBackground(Color.lightGray);
        formPanel.setPreferredSize(new Dimension(500, 900));
        formPanel.setBorder(BorderFactory.createRaisedBevelBorder());
    }

    // EFFECTS: creates the submit button for user to log an expense.
    private void setSubmit() {
        JButton submitButton = new JButton("Log Expense");
        GridBagConstraints c5 = new GridBagConstraints();
        c5.gridx = 1;
        c5.gridy = 6;
        c5.insets = new Insets(20, 0, 20, 0);

        submitButton.addActionListener(e -> logExpense());
        formPanel.add(submitButton, c5);
    }

    // EFFECTS: creates new expense object from user input, adds it to users budget
    // along with the main expenses table in HomeCard
    private void logExpense() {
        String name = nameField.getText();
        double price = Double.parseDouble(priceField.getText());
        LocalDate date = datePicker.getDate();
        List<Debtor> debtors = readDebtors();
        ExpenseCategories category = (ExpenseCategories) comboBox.getSelectedItem();

        VariableExpense ve = VariableExpense.createVariableExpense(price, date, name, debtors, category);
        currUser.getBudget().addExpense(ve);
    }

    // EFFECTS: reads debtors noted in debtor table by user, and creates
    // debtor objects for each, adding them to a list.
    private List<Debtor> readDebtors() {
        List<Debtor> debtors = new ArrayList<>();
        int numRows = model.getRowCount();

        if (debtorTable.isEditing()) {
            debtorTable.getCellEditor().stopCellEditing();
        }

        for (int row = 0; row < numRows; row++) {
            Object name = model.getValueAt(row, 0);
            Object amtBorrowed = model.getValueAt(row, 1);

            String n = name.toString();
            Double ab = Double.parseDouble(amtBorrowed.toString());

            Debtor d = new Debtor(n, ab);
            debtors.add(d);
        }
        return debtors;
    }

    // EFFECTS: creates the Debtor table where user enters list of debtors
    private void setDebtors() {
        JLabel debtors = new JLabel("Debtors: ");
        GridBagConstraints c4 = new GridBagConstraints();
        c4.gridx = 0;
        c4.gridy = 3;
        formPanel.add(debtors, c4);

        String[] columnNames = {
                "Debtor Name",
                "Amt Borrowed"
        };

        model = new DefaultTableModel(columnNames, 0);
        debtorTable = new JTable(model);
        JScrollPane scrollPane = new JScrollPane(debtorTable);

        debtorTable.setGridColor(Color.BLACK);
        debtorTable.getTableHeader().setOpaque(false);
        debtorTable.getTableHeader().setBackground(Color.LIGHT_GRAY);
        debtorTable.setFillsViewportHeight(true);

        scrollPane.setPreferredSize(new Dimension(400, 250));
        c4.gridx = 1;
        c4.gridy = 3;

        addDebtorButton();

        formPanel.add(scrollPane, c4);

    }

    // EFFECTS: creates new rows on debtor table for user to enter debtors one by
    // one
    private void addDebtorButton() {
        GridBagConstraints c6 = new GridBagConstraints();
        JButton addDebtor = new JButton("Add Debtor");
        c6.gridx = 1;
        c6.gridy = 4;
        c6.anchor = GridBagConstraints.EAST;
        formPanel.add(addDebtor, c6);

        addDebtor.addActionListener(e -> model.addRow(new Object[] { " ", " " }));

    }

    // EFFECTS: creates JComboBox for user to select expense category
    private void setCategory() {
        JLabel category = new JLabel("Category: ");
        GridBagConstraints c3 = new GridBagConstraints();
        c3.gridx = 0;
        c3.gridy = 5;
        formPanel.add(category, c3);

        ExpenseCategories[] categories = {
                ExpenseCategories.GROCERIES,
                ExpenseCategories.RENT,
                ExpenseCategories.ENTERTAINMENT,
                ExpenseCategories.UTILITIES,
                ExpenseCategories.OTHER
        };

        comboBox = new JComboBox<>(categories);
        c3.gridx = 1;
        c3.gridy = 5;
        c3.fill = GridBagConstraints.HORIZONTAL;
        c3.insets = new Insets(20, 0, 20, 0);
        formPanel.add(comboBox, c3);
    }

    // EFFECTS: creates the date picker for user to choose the date the expense
    // was purchased
    // Referenced from LGoodDatePicker
    // https://github.com/LGoodDatePicker/LGoodDatePicker
    private void setDate() {
        JLabel date = new JLabel("Date: ");
        GridBagConstraints c2 = new GridBagConstraints();

        c2.gridx = 0;
        c2.gridy = 2;
        formPanel.add(date, c2);

        datePicker = new DatePicker();
        c2.gridx = 1;
        c2.gridy = 2;
        c2.fill = GridBagConstraints.HORIZONTAL;
        c2.ipady = 25;
        c2.insets = new Insets(20, 0, 20, 0);
        formPanel.add(datePicker, c2);
    }

    // EFFECTS: creates the textfield for user to enter the price of their expense
    private void setPrice() {
        JLabel price = new JLabel("Price: ");
        GridBagConstraints c1 = new GridBagConstraints();
        c1.gridx = 0;
        c1.gridy = 1;
        formPanel.add(price, c1);

        priceField = new JTextField();
        c1.gridx = 1;
        c1.gridy = 1;
        c1.ipady = 25;
        c1.fill = GridBagConstraints.HORIZONTAL;
        c1.insets = new Insets(20, 0, 20, 0);
        formPanel.add(priceField, c1);
    }

    // EFFECTS: creates the textfield for user to enter name of expense
    private void setName() {
        JLabel name = new JLabel("Name: ");
        GridBagConstraints c0 = new GridBagConstraints();
        c0.gridx = 0;
        c0.gridy = 0;
        formPanel.add(name, c0);

        nameField = new JTextField();
        c0.gridx = 1;
        c0.gridy = 0;
        c0.ipady = 25;
        c0.fill = GridBagConstraints.HORIZONTAL;
        c0.insets = new Insets(20, 0, 20, 0);
        formPanel.add(nameField, c0);

    }

    // EFFECTS: sets the title of the form
    private void setTitle() {
        JLabel title = new JLabel("Log an Expense ");
        title.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 30));
        title.setAlignmentX(CENTER_ALIGNMENT);
        this.add(title);
    }

}
