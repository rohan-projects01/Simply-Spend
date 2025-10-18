package model;

import java.time.LocalDate;

public abstract class AbstractExpense implements ExpenseInterface {
    protected double price;
    protected LocalDate date;
    protected String description;
    protected boolean hasDebtors;
    protected boolean isRecurring;

    public AbstractExpense(double price, LocalDate date, String description, boolean hasDebtors, boolean isRecurring) {
        this.price = price;
        this.date = date;
        this.description = description;
        this.hasDebtors = hasDebtors;
        this.isRecurring = isRecurring;
    }

    @Override
    public LocalDate getDate() {
        return date;
    }

    @Override
    public String getDescription() {
        return description;
    }

    @Override
    public double getPrice() {
        return price;
    }

    @Override
    public boolean hasDebtors() {
        // TODO Auto-generated method stub
        return false;
    }

    @Override
    public boolean isRecurring() {
        // TODO Auto-generated method stub
        return false;
    }



}
