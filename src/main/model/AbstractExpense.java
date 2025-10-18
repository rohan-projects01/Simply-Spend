package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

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
        return hasDebtors;
    }

    @Override
    public boolean isRecurring() {
        return isRecurring;
    }

    // MODIFIES: this
    // EFFECTS: static factory method for subclasses of AbstractExpense to create their own expense objects. 
    public static Expense createExpense(Scanner input) {
        System.out.println("Please enter the details of your expense below: ");
        
    
    }

    // REQUIRES: name length > 0, name is a string.
    // MODIFIES: this
    // EFFECTS: gets the name of the expense from the user.
    private String expenseName(Scanner input) {

    }
    
    // REQUIRES: price > 0
    // MODIFIES: this
    // EFFECTS: gets the price of the expense from the user.
    private double expensePrice(Scanner input) {

    }

    // REQUIRES: the date not be greater than today's date
    // MODIFIES: this
    // EFFECTS: gets the date of expense from user.
    private LocalDate expenseDate(Scanner input) {

    }

    // REQUIRES: debtors > 0
    // MODIFIES: this
    // EFFECTS: adds debtors to an expense.
    // needs work need to add money input to this as well, then update the viewing function!!!
    private List<Debtor> expenseDebtors(Scanner input) {

    }


}
