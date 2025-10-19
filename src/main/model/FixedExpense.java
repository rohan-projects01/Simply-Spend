package model;

import java.time.LocalDate;
import java.util.Scanner;

// Represents a fixed expense that repeats over a certain interval of time. 
public class FixedExpense extends AbstractExpense {

    private FixedExpense(Scanner input) {
        super(input);
        // add a recurrance method here...
    }

    // MODIFIES: this
    // EFFECTS: static factory method for consructor for FixedExpense.
    public static FixedExpense createFixedExpense(double price, LocalDate date, String description, boolean isRecurring) {
       return null;
    }

    

    

   

}
