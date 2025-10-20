package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
//import java.util.ArrayList;
//import java.util.List;


// represents an abstract expense, with description, price, and date.
public abstract class AbstractExpense implements ExpenseInterface {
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


     // EFFECTS: converts string date format DD-MM-YYYY to LocalDate format.
    public static LocalDate stringToDate(String chosenDate) {
        LocalDate date;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        date = LocalDate.parse(chosenDate, format);
        return date;
    }
}