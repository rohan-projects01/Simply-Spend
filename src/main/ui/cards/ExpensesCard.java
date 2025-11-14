package ui.cards;


import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.github.lgooddatepicker.components.DatePicker;

import ui.BudgetAppUI;

// Represents a form that user fills out to add an expense.
public class ExpensesCard extends JPanel {
    private JPanel formPanel;
    private JPanel panelWrapper;

    // initialises form that users see.
    public ExpensesCard() {
        this.setBackground(BudgetAppUI.customGreen);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setFormPanel();
        setTitle();
        setName();
        setPrice();
        setDate();
        setDebtors();
        setSubmit();
        this.add(panelWrapper);
    }

    private void setFormPanel() {
        panelWrapper = new JPanel();
        formPanel = new JPanel(new GridLayout(0, 2));
        formPanel.setBackground(Color.lightGray);
        formPanel.setPreferredSize(new Dimension(500, 100)); // change this accordingly design!
        formPanel.setBorder(BorderFactory.createRaisedBevelBorder());
        panelWrapper.add(formPanel);
        
    }

    // EFFECTS: creates the submit button for user to log an expense.
    private void setSubmit() {
    }

    // EFFECTS: creates the ...
    private void setDebtors() {

    }

    // EFFECTS: creates the date picker for user to choose the date the expense
    // was purchased
    // Referenced from LGoodDatePicker
    // https://github.com/LGoodDatePicker/LGoodDatePicker 
    private void setDate() {
        JLabel date = new JLabel("Date: ");
        DatePicker datePicker = new DatePicker();
        formPanel.add(date);
        formPanel.add(datePicker);
    }

    // EFFECTS: creates the textfield for user to enter the price of their expense
    private void setPrice() {
        JLabel price = new JLabel("Price: ");
        JTextField priceField = new JTextField();
        formPanel.add(price);
        formPanel.add(priceField);
    }

    // EFFECTS: creates the textfield for user to enter name of expense
    private void setName() {
        JLabel name = new JLabel("Name: ");
        JTextField nameField = new JTextField();
        formPanel.add(name);
        formPanel.add(nameField);

    }

    // EFFECTS: sets the title of the form
    private void setTitle() {
        JLabel title = new JLabel("Log an Expense ");
        title.setFont(new Font(TOOL_TIP_TEXT_KEY, Font.BOLD, 30));
        title.setAlignmentX(CENTER_ALIGNMENT);
        this.add(title);
    }




}
