package model;

import java.time.LocalDate;

public interface ExpenseInterface {
    double getPrice();
    LocalDate getDate();
    String getDescription();
    boolean hasDebtors();
    boolean isRecurring();
}
