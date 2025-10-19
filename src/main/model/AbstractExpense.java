package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
//import java.util.ArrayList;
//import java.util.List;
import java.util.Scanner;

public abstract class AbstractExpense implements ExpenseInterface {
    protected double price;
    protected LocalDate date;
    protected String description;
    protected boolean hasDebtors;
    protected boolean isRecurring;

    public AbstractExpense(boolean hasDebtors, boolean isRecurring, Scanner input) {
        this.price = expensePrice(input);
        this.date = expenseDate(input);
        this.description = expenseName(input);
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


    // REQUIRES: name length > 0, name is a string.
    // MODIFIES: this
    // EFFECTS: gets the name of the expense from the user.
    private String expenseName(Scanner input) {
        String name;
        do {
           // String dummyName = input.nextLine();
            System.out.println("Enter the name of your expense: ");
            name = input.nextLine();
            if (name.isEmpty()) {
                System.out.println("Invalid name selected: Length must be > 0");
            }
        } while (name.isEmpty());
        return name;
    }
    
    // REQUIRES: price > 0
    // MODIFIES: this
    // EFFECTS: gets the price of the expense from the user.
    private double expensePrice(Scanner input) {
        double price;
        do {
            System.out.println("Enter the price of your expense: ");
            price = input.nextDouble();
            if (price <= 0) {
                System.out.println("Invalid price selected: must be > 0");
            }
        } while (price <= 0);
        return price;
    }

    // REQUIRES: the date not be greater than today's date
    // MODIFIES: this
    // EFFECTS: gets the date of expense from user.
    private LocalDate expenseDate(Scanner input) {
        LocalDate date;
        String dummyDate = input.nextLine();
        do {
            System.out.println("Enter the purchase date of your expense: (DD-MM-YYYY) ");
            String chosenDate = input.nextLine();
            date = stringToDate(chosenDate);
            if (date.isAfter(LocalDate.now())) {
                System.out.println("Invalid date: cannot be greater than today's date");
            }
        } while (date.isAfter(LocalDate.now()));
        return date;
    }

     // EFFECTS: converts string date format DD-MM-YYYY to LocalDate format.
    private LocalDate stringToDate(String chosenDate) {
        LocalDate date;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        date = LocalDate.parse(chosenDate, format);
        return date;
    }
}