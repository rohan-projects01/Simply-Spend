package model;

import java.time.LocalDate;

public class VariableExpense extends AbstractExpense{

    public VariableExpense(double price, LocalDate date, String description, boolean hasDebtors, boolean isRecurring) {
        super(price, date, description, hasDebtors, isRecurring);
    }

}
