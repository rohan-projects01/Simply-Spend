package model;

import java.time.LocalDate;

public class FixedExpense extends AbstractExpense {

    private FixedExpense(double price, LocalDate date, String description, boolean hasDebtors, boolean isRecurring) {
        super(price, date, description, false, true);
        
    }

   

}
