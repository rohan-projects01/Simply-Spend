package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class VariableExpense extends AbstractExpense{
    private List<Debtor> debtors;

    private VariableExpense(double price, LocalDate date, String description, boolean hasDebtors, boolean isRecurring) {
        super(price, date, description, true, false); // hasDebtors(true) = may or may not have debtors!
        debtors = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: static factory method to create new VariableExpense object
    public static VariableExpense createVariableExpense(double price, LocalDate date, String description) {
        return null;
    }

    // should expenseDebtors() be public or private? --> will only be used by this class. 
    public List<Debtor> getDebtors(){
        return null;
    } 

}
