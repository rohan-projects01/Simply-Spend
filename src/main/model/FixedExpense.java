package model;

import java.time.LocalDate;

// Represents a fixed expense that repeats over a certain interval of time. 
public class FixedExpense extends AbstractExpense {

    private FixedExpense(double price, LocalDate date, String description) {
        super(price, date, description, "Fixed");
        // add a recurrance method here...
    }

    // MODIFIES: this
    // EFFECTS: static factory method for consructor for FixedExpense.
    public static FixedExpense createFixedExpense(double price, LocalDate date, String description) {
        return null;
    }

    

    

   

}
