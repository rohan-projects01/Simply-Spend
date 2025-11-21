package ui.cards.operationsCards;

import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

import com.github.lgooddatepicker.components.DatePicker;

import model.User;

public abstract class OperationsCard extends JPanel {
    protected JTextField nameField;
    protected JTextField priceField;
    protected DatePicker datePicker;
    protected User currUser;

     public OperationsCard(User currUser) {
        this.currUser = currUser;
        this.setBorder(BorderFactory.createRaisedBevelBorder());
        this.setLayout(new GridBagLayout());
        enterName();
        enterPrice();
        enterDate();
        removeButton();
    }

     protected abstract String getLabel();
    protected abstract void handleAction();

    private void removeButton() {
        JButton button = new JButton(getLabel());
        GridBagConstraints c3 = new GridBagConstraints();
        button.addActionListener(e -> handleAction());
        c3.gridy = 3;

        this.add(button, c3);

    }

    private void enterDate() {
        JLabel date = new JLabel("Date: ");
        GridBagConstraints c2 = new GridBagConstraints();

        c2.gridx = 0;
        c2.gridy = 2;
        this.add(date, c2);

        datePicker = new DatePicker();
        c2.gridx = 1;
        c2.gridy = 2;
        c2.fill = GridBagConstraints.HORIZONTAL;
        c2.ipady = 25;
        c2.insets = new Insets(20, 0, 20, 0);
        this.add(datePicker, c2);

    }

    private void enterPrice() {
        JLabel price = new JLabel("Price: ");
        GridBagConstraints c1 = new GridBagConstraints();
        c1.gridx = 0;
        c1.gridy = 1;
        this.add(price, c1);

        priceField = new JTextField();
        c1.gridx = 1;
        c1.gridy = 1;
        c1.ipady = 25;
        c1.fill = GridBagConstraints.HORIZONTAL;
        c1.insets = new Insets(20, 0, 20, 0);
        this.add(priceField, c1);

    }

    private void enterName() {
        JLabel name = new JLabel("Name: ");
        GridBagConstraints c0 = new GridBagConstraints();
        c0.gridx = 0;
        c0.gridy = 0;
        this.add(name, c0);

        nameField = new JTextField();
        c0.gridx = 1;
        c0.gridy = 0;
        c0.ipady = 25;
        c0.fill = GridBagConstraints.HORIZONTAL;
        c0.insets = new Insets(20, 0, 20, 0);
        this.add(nameField, c0);
    }

}
