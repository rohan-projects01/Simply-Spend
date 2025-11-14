package ui.cards;

import java.awt.Color;
import java.awt.FlowLayout;
import java.awt.Font;

import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JPanel;

// Represents a form that user fills out to add an expense.
public class ExpensesCard extends JPanel {

    // initialises form that users see.
    public ExpensesCard() {
        this.setBackground(Color.LIGHT_GRAY);
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setTitle();
        setName();
        setPrice();
        setDate();
        setDebtors();
        setSubmit();
    }

    // EFFECTS: creates the submit button for user to log an expense.
    private void setSubmit() {
        //
    }

    // EFFECTS: creates the ...
    private void setDebtors() {
        //
    }

    // EFFECTS: creates the date picker for user to choose the date the expense
    // was purchased
    private void setDate() {
        //
    }

    // EFFECTS: creates the textfield for user to enter the price of their expense
    private void setPrice() {
        //
    }

    // EFFECTS: creates the textfield for user to enter name of expense
    private void setName() {
        //
    }

    // EFFECTS: sets the title of the form
    private void setTitle() {
        JLabel title = new JLabel("Log an Expense: ");
        title.setFont(new Font(TOOL_TIP_TEXT_KEY, ALLBITS, 30));
        title.setAlignmentX(CENTER_ALIGNMENT);
        this.add(title);
    }




}
