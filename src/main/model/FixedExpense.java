package model;

import java.time.LocalDate;
import java.util.Scanner;

public class FixedExpense extends AbstractExpense {

    public FixedExpense(double price, LocalDate date, String description, boolean hasDebtors, boolean isRecurring) {
        super(price, date, description, hasDebtors, false);
        
    }

   

}
