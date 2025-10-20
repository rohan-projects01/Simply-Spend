package model;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// represents a variable of day-to-day expense. Typically something that is not purchased repeatedly over the same time interval. 
public class VariableExpense extends AbstractExpense {
    private List<Debtor> debtors;

    private VariableExpense(Scanner input) {
        super(input); // hasDebtors(true) = may or may not have debtors!
        this.debtors = expenseDebtors(input);
    }

    // MODIFIES: this
    // EFFECTS: static factory method to create new VariableExpense object
    public static VariableExpense createVariableExpense(Scanner input) {
        return new VariableExpense(input);
    }
    
    public List<Debtor> getDebtors() {
        return debtors;
    } 

    // REQUIRES: names of debtors > 0
    // MODIFIES: Expense
    // EFFECTS: adds debtors to an expense.
    // needs work need to add money input to this as well, then update the viewing function!!!
    @SuppressWarnings("methodlength")
    private List<Debtor> expenseDebtors(Scanner input) { 
        String debtorName;
        Double debtorAmtBorrowed;
        List<Debtor> debtors = new ArrayList<>();
        System.out.println("Enter debtor names & Amt owed, press enter after each: ('done' to finish/ if none)");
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
                String dummyDebtor = input.nextLine();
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

    // EFFECTS: finds and returns chosen debtor from list of debtors, returns null otherwise. 
    public  Debtor findDebtor(String debtorName) {
        for (Debtor debtor : debtors) {
            if (debtor.getName().equals(debtorName)) {
                return debtor;
            }
        }
        return null;

    }
}
