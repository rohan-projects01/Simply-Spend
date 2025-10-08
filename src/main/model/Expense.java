package model;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import model.exceptions.EmptyDebtorsListException;


public class Expense {
    private double price;
    private LocalDate date;
    private String description;
    private List<String> debtors;
    private Scanner input;
    
    // REQUIRES: price > 0, date be >= today's date, Length of description name must be > 0.
    // EFFECTS: creates an expense object, with a price, date of purchase, description, and a 
    //          list of debtors.
    public Expense(Double price,LocalDate date,String description, List<String> debtors) {
        this.price = price;
        this.date = date;
        this.description = description;
        this.debtors = debtors;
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

    public List<String> getDebtors(){
        return debtors;

    }

    // MODIFIES: this
    // EFFECTS: removes debtor from list of debtors. Order of debtors does not matter. 
    public List<String> paidByDebtor(String debtor) throws EmptyDebtorsListException{
        if (debtors.isEmpty()){
            throw new EmptyDebtorsListException();
        }
        debtors.remove(debtor);
        return debtors;
    }

    // EFFECTS: creates an expense object with entered user input. 
    public static Expense createExpense(Scanner input){
        String name = expenseName();
        Double price = expensePrice();
        LocalDate date = expenseDate();
        List<String> debtors = expenseDebtors();
        return new Expense(price, date, name, debtors);

    }
}
 