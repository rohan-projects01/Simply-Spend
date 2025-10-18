package model;

import java.time.LocalDate;

public interface ExpenseInterface {
    double getPrice();
    LocalDate getDate();
    String getDescription();
   // Only day-to-day expenses would have debtors. 
}
