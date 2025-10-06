package model;

import java.time.LocalDate;

public class Expense {
    private double price;
    private LocalDate date;
    private String description;
    
    // REQUIRES: price > 0, date be >= today's date, Length of description name must be > 0.
    // EFFECTS: creates an expense object, with a price, date of purchase, and description. 
    public Expense(Double price,LocalDate date,String description) {
        this.price = price;
        this.date = date;
        this.description = description;
    }

    public double getPrice() {
        return price;
    }

    public LocalDate getDate() {
        return date;
    }

    public String getDescription() {
        return description;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    // MODIFIES: this
    // EFFECTS: modifies an expense to the desired values. 
    public void editExpense(Double newPrice, LocalDate newDate, String newDescription){
        this.price = newPrice;
        this.date = newDate;
        this.description = newDescription;
    }
}
 