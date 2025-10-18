package model;

import java.time.LocalDate;

public abstract class AbstractExpense implements ExpenseInterface {
    protected double price;
    protected LocalDate date;
    protected String description;
    protected boolean hasDebtors;
    protected boolean isRecurring;

    public AbstractExpense(String description, double price, LocalDate date) {
        this.description = description;
        this.price = price;
        this.date = date;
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



}
