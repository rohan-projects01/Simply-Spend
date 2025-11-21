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
    private GridBagConstraints c;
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
        this.setBackground(BudgetAppUI.customGreen);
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
        c = new GridBagConstraints(); 
        c.insets = new Insets(20, 5, 20, 5);

        formPanel.setBackground(Color.lightGray);
        formPanel.setPreferredSize(new Dimension(500, 900));
        formPanel.setBorder(BorderFactory.createRaisedBevelBorder());
    }

    // EFFECTS: creates the submit button for user to log an expense.
    private void setSubmit() {
        JButton submitButton = new JButton("Log Expense");
        c.gridx = 1;
        c.gridy = 5;

        submitButton.addActionListener(e -> logExpense());
        formPanel.add(submitButton, c);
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
        HomeCard.addExpenseToTable(ve);        
    }

    // EFFECTS: reads debtors noted in debtor table by user, and creates
    // debtor objects for each, adding them to a list.
    private List<Debtor> readDebtors() {
        List<Debtor> debtors = new ArrayList<>();
        int numRows = model.getRowCount();

        if (debtorTable.isEditing()) {
            debtorTable.getCellEditor().stopCellEditing();
        }

        for (int row = 0; row < numRows; row ++) {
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
        c.gridx = 0;
        c.gridy = 3;
        formPanel.add(debtors, c);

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

        scrollPane.setPreferredSize(new Dimension(400,250));
        c.gridx = 1;
        c.gridy = 3;

        // Adds three empty rows to start with to enter data...
        for (int i = 0; i < 3; i++) {
            model.addRow(new Object[] {" ", " "});
        }

        formPanel.add(scrollPane, c);

    }

    // EFFECTS: creates JComboBox for user to select expense category
     private void setCategory() {
        JLabel category = new JLabel("Category: ");
        c.gridx = 0;
        c.gridy = 4;
        formPanel.add(category, c);

        ExpenseCategories categories[] = {
            ExpenseCategories.GROCERIES,
            ExpenseCategories.RENT,
            ExpenseCategories.ENTERTAINMENT,
            ExpenseCategories.UTILITIES,
            ExpenseCategories.OTHER
        };

        comboBox = new JComboBox<>(categories);
        c.gridx = 1;
        c.gridy = 4;
        c.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(comboBox, c);
    }


    // EFFECTS: creates the date picker for user to choose the date the expense
    // was purchased
    // Referenced from LGoodDatePicker
    // https://github.com/LGoodDatePicker/LGoodDatePicker 
    private void setDate() {
        JLabel date = new JLabel("Date: ");
        c.gridx = 0;
        c.gridy = 2;
        formPanel.add(date, c);

        datePicker = new DatePicker();
        c.gridx = 1;
        c.gridy = 2;
        c.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(datePicker, c);
    }

    // EFFECTS: creates the textfield for user to enter the price of their expense
    private void setPrice() {
        JLabel price = new JLabel("Price: ");
        c.gridx = 0;
        c.gridy = 1;
        formPanel.add(price, c);

        priceField = new JTextField();
        c.gridx = 1;
        c.gridy = 1;
        c.ipady = 25;
        c.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(priceField, c);
    }

    // EFFECTS: creates the textfield for user to enter name of expense
    private void setName() {
        JLabel name = new JLabel("Name: ");
        c.gridx = 0;
        c.gridy = 0;      
        formPanel.add(name, c);

        nameField = new JTextField();
        c.gridx = 1;
        c.gridy = 0;
        c.ipady = 25;
        c.fill = GridBagConstraints.HORIZONTAL;
        formPanel.add(nameField, c);

    }

    // EFFECTS: sets the title of the form
    private void setTitle() {
        JLabel title = new JLabel("Log an Expense ");
        title.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 30));
        title.setAlignmentX(CENTER_ALIGNMENT);
        this.add(title);
    }

}
