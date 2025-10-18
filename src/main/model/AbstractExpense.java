package model;

import java.time.LocalDate;

public abstract class AbstractExpense implements ExpenseInterface {
    protected double price;
    protected LocalDate date;
    protected String description;

    public AbstractExpense(String description, double price, LocalDate date) {
        this.description = description;
        this.price = price;
        this.date = date;
    }

    @Override
    public LocalDate getDate() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public String getDescription() {
        // TODO Auto-generated method stub
        return null;
    }

    @Override
    public double getPrice() {
        // TODO Auto-generated method stub
        return 0;
    }


}
