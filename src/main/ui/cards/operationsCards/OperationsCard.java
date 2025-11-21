package ui.cards.operationsCards;

import javax.swing.JTextField;

import com.github.lgooddatepicker.components.DatePicker;

import model.User;

public abstract class OperationsCard {
    protected JTextField nameField;
    protected JTextField priceField;
    protected DatePicker datePicker;
    protected User currUser;

}
