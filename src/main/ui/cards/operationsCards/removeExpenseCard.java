package ui.cards.operationsCards;

import javax.swing.JOptionPane;

import model.AbstractExpense;
import model.User;

public class removeExpenseCard extends OperationsCard {

    public removeExpenseCard(User currUser) {
        super(currUser);

    }

    @Override
    protected String getLabel() {
        return "Remove Expense";
    }

    @Override
    protected void handleAction() {

        AbstractExpense wanted = currUser.getBudget().findExpense(Double.parseDouble(priceField.getText()),
                datePicker.getDate(), nameField.getText());

        if (wanted == null) {
            JOptionPane.showMessageDialog(this, "No Such Expense!!!");
            priceField.setText("");
            ;
            nameField.setText("");
            datePicker.clear();
        } else {
            currUser.getBudget().removeExpense(wanted);
        }
    }
}
