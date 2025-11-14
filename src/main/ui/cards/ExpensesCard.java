package ui.cards;

import java.awt.Color;

import javax.swing.BoxLayout;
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
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setSubmit'");
    }

    // EFFECTS: creates the ...
    private void setDebtors() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDebtors'");
    }

    // EFFECTS: creates the date picker for user to choose the date the expense
    // was purchased
    private void setDate() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setDate'");
    }

    // EFFECTS: creates the textfield for user to enter the price of their expense
    private void setPrice() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setPrice'");
    }

    // EFFECTS: creates the textfield for user to enter name of expense
    private void setName() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setName'");
    }

    // EFFECTS: sets the title of the form
    private void setTitle() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'setTitle'");
    }




}
