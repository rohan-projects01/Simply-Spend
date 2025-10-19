package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import model.exceptions.EmptyDebtorsListException;

public class VariableExpense extends AbstractExpense{
    private List<Debtor> debtors;

    private VariableExpense(Scanner input) {
        super(true, false, input); // hasDebtors(true) = may or may not have debtors!
        this.debtors = expenseDebtors(input);
    }

    // MODIFIES: this
    // EFFECTS: static factory method to create new VariableExpense object
    public static VariableExpense createVariableExpense(Scanner input) {
        return new VariableExpense(input);
    }

    
    public List<Debtor> getDebtors(){
        return debtors;
    } 
    //  - expenseDebtor()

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
    // public void addDebtor(Debtor debtor) {
    //     if (!debtors.contains(debtor)) {
    //         debtors.add(debtor);
    //     }
    // }

    // REQUIRES: names of debtors > 0
    // MODIFIES: Expense
    // EFFECTS: adds debtors to an expense.
    // needs work need to add money input to this as well, then update the viewing function!!!
    private List<Debtor> expenseDebtors(Scanner input) { 
        String debtorName;
        Double debtorAmtBorrowed;
        List<Debtor> debtors = new ArrayList<>();

        System.out.println("Enter the names of your debtors, and how much they owe you press enter after each name: ('done' to finish/ if none)");

        while (true) {
            System.out.println("Debtor Name: ");
            debtorName = input.nextLine();

            if (debtorName.equalsIgnoreCase("done")) {
                break;
            }

            if (debtorName.isEmpty()) {
                System.out.println("Name length must be > 0");
                continue;
            }

            while (true) {
                System.out.println("Amt borrowed: ");
                debtorAmtBorrowed = input.nextDouble();

                if (debtorAmtBorrowed <= 0) {
                  System.out.println("Invalid amt borrowed");
                  continue;
                } else {
                    break;
                }
            }
            debtors.add(new Debtor(debtorName, debtorAmtBorrowed));
        }
        return debtors;
    }
}
