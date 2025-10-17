package model;

import java.time.LocalDate;

import java.util.List;
import java.util.ArrayList;

import model.exceptions.EmptyDebtorsListException;

// Represents an expense, with a price, date, description, and list of debtors.
public class Expense {
    private double price;
    private LocalDate date;
    private String description;
    private ArrayList<Debtor> debtors;

    
    // REQUIRES: price > 0, date be >= today's date, Length of description name must be > 0.
    // EFFECTS: creates an expense object, with a price, date of purchase, description, and a 
    //          list of debtors.
    public Expense(Double price,LocalDate date,String description) {
        this.price = price;
        this.date = date;
        this.description = description;
        this.debtors = new ArrayList<>();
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

    public List<Debtor> getDebtors(){
        return debtors;

    }

    // MODIFIES: this
    // EFFECTS: removes debtor from list of debtors. Order of debtors does not matter. 
    public List<Debtor> paidByDebtor(String debtor) throws EmptyDebtorsListException{
        if (debtors.isEmpty()){
            throw new EmptyDebtorsListException();
        }
        debtors.remove(debtor);
        return debtors;
    }

    // MODIFIES: this
    // EFFECTS: adds a new debtor to the list of debtors on an expense. 
    public void addDebtor(String name, double amtBorrowed) {

    }
}
 