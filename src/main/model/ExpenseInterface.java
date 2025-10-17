package model;

import java.time.LocalDate;
import java.util.List;

public interface ExpenseInterface {
    double getPrice();
    LocalDate getDate();
    String getDescription();
    List<Debtor> getDebtors();
}
