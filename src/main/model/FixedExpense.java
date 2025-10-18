package model;

import java.time.LocalDate;
import java.util.Scanner;

// Represents a fixed expense that repeats over a certain interval of time. 
public class FixedExpense extends AbstractExpense {

    private FixedExpense(double price, LocalDate date, String description, boolean hasDebtors, boolean isRecurring) {
        super(price, date, description, false, true);
        
    }

    // MODIFIES: this
    // EFFECTS: static factory method for consructor for FixedExpense.
    public static FixedExpense createFixedExpense(Scanner input) {
       return null;
    }

    

   

}
