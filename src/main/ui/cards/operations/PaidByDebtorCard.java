package ui.cards.operations;

import java.awt.GridBagConstraints;
import java.awt.Insets;

import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

import model.AbstractExpense;
import model.Debtor;
import model.User;
import model.VariableExpense;

public class PaidByDebtorCard extends OperationsCard {
    private JTextField debtorField;

    public PaidByDebtorCard(User currUser) {
        super(currUser);
        enterDebtor();
    }

    @Override
    protected String getLabel() {
        return "Mark as Paid";
    }

    // EFFECTS: chooses debtor to remove
    private void enterDebtor() {
        JLabel debtor = new JLabel("Debtor: ");
        GridBagConstraints c9 = new GridBagConstraints();
        c9.gridx = 0;
        c9.gridy = 3;
        super.add(debtor, c9);

        debtorField = new JTextField();
        c9.gridx = 1;
        c9.gridy = 3;
        c9.ipady = 25;
        c9.fill = GridBagConstraints.HORIZONTAL;
        c9.insets = new Insets(20, 0, 20, 0);
        super.add(debtorField, c9);
    }

    @Override
    protected void handleAction() {
        AbstractExpense wanted = currUser.getBudget().findExpense(Double.parseDouble(priceField.getText()),
                datePicker.getDate(), nameField.getText());

        if (wanted == null) {
            JOptionPane.showMessageDialog(this, "No Such Expense!!!");
            priceField.setText("");
            nameField.setText("");
            datePicker.clear();
            debtorField.setText("");
        } else {
            VariableExpense ve = (VariableExpense) wanted;
            Debtor needed = ve.findDebtor(debtorField.getText());

            if (needed == null) {
                JOptionPane.showMessageDialog(this, "No Such Debtor!!!");
                priceField.setText("");
                nameField.setText("");
                datePicker.clear();
                debtorField.setText("");

            } else {
                ve.removeDebtor(needed);
                currUser.notifyObservers();
            }
        }
    }

}
