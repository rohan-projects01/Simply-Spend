package model;

import java.time.LocalDate;

import org.json.JSONObject;

import persistence.Writable;


// represents an abstract expense, with description, price, and date.
public abstract class AbstractExpense implements ExpenseInterface, Writable {
    protected double price;
    protected LocalDate date;
    protected String description;

    public AbstractExpense(double price, LocalDate date, String description) {
        this.price = price;
        this.date = date;
        this.description = description;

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
    public JSONObject toJson() {
        // TODO Auto-generated method stub
        return null;
    }

}