package model;

import java.time.LocalDate;

// represents methods all expenses will have. 
public interface ExpenseInterface {
    double getPrice();

    LocalDate getDate();
    
    String getDescription();
}
