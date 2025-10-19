package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.exceptions.EmptyDebtorsListException;

public class VariableExpense extends AbstractExpense{
    private List<Debtor> debtors;

    private VariableExpense(double price, LocalDate date, String description, boolean hasDebtors, boolean isRecurring) {
        super(price, date, description, true, false); // hasDebtors(true) = may or may not have debtors!
        debtors = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: static factory method to create new VariableExpense object
    public static VariableExpense createVariableExpense(double price, LocalDate date, String description) {
        return new VariableExpense(price, date, description, false, false);
    }

    // should expenseDebtors() be public or private? --> will only be used by this class. 
    public List<Debtor> getDebtors(){
        return debtors;
    } 
    //  - expenseDebtor()
    //  - paidByDebtor()

    // MODIFIES: this
    // EFFECTS: removes debtor from list of debtors. Order of debtors does not matter. 
    public void paidByDebtor(Debtor debtor) throws EmptyDebtorsListException{
        if (debtors.isEmpty()){
            throw new EmptyDebtorsListException();
        }
        debtors.remove(debtor);
    }

    // MODIFIES: this
    // EFFECTS: adds a new debtor to the list of debtors on an expense, unless already in list. 
    public void addDebtor(Debtor debtor) {
        if (!debtors.contains(debtor)) {
            debtors.add(debtor);
        }
    }

    // REQUIRES: names of debtors > 0
    // MODIFIES: Expense
    // EFFECTS: adds debtors to an expense.
    // needs work need to add money input to this as well, then update the viewing function!!!
    public List<Debtor> expenseDebtors() { 
        return null;
    }

}
