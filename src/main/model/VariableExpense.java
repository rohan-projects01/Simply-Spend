package model;

import java.time.LocalDate;

public class VariableExpense extends AbstractExpense{

    private VariableExpense(double price, LocalDate date, String description, boolean hasDebtors, boolean isRecurring) {
        super(price, date, description, true, false); // hasDebtors(true) = may or may not have debtors!
    }

}
