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
    }




}
