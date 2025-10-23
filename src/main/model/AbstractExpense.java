package model;

import java.time.LocalDate;

import org.json.JSONObject;

import persistence.Writable;


// represents an abstract expense, with description, price, and date.
public abstract class AbstractExpense implements ExpenseInterface, Writable {
    protected double price;
    protected LocalDate date;
    protected String description;
    protected String type;

    // EFFECTS: constructs an AbstractExpense object with a price, date, type of expense, and description
    public AbstractExpense(double price, LocalDate date, String description, String type) {
        this.price = price;
        this.date = date;
        this.description = description;
        this.type = type;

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

    public String getType() {
        return type;
    }

    @Override
    // EFFECTS: converts AbstractExpense object to a JSONObject.
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("price", price);
        json.put("date", date.toString());
        json.put("description", description);
        json.put("type", type);
        return json;
    }

}