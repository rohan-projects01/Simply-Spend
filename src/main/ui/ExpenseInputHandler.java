package ui;

import java.time.LocalDate;
import java.util.Scanner;

import model.AbstractExpense;

// represents an input handler, gets all user details needed to create an expense, 
public class ExpenseInputHandler {
    private Scanner input;

    public ExpenseInputHandler(Scanner input) {
        this.input = input;
    }

    // REQUIRES: name length > 0, name is a string.
    // MODIFIES: this
    // EFFECTS: gets the name of the expense from the user.
    public String expenseName(Scanner input) {
        String name;
        do {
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
    public double expensePrice(Scanner input) {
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
    public LocalDate expenseDate(Scanner input) {
        LocalDate date;
        String dummyDate = input.nextLine();

        do {
            System.out.println("Enter the purchase date of your expense: (DD-MM-YYYY) ");
            String chosenDate = input.nextLine();
            date = AbstractExpense.stringToDate(chosenDate);

            if (date.isAfter(LocalDate.now())) {
                System.out.println("Invalid date: cannot be greater than today's date");
            }

        } while (date.isAfter(LocalDate.now()));
        return date;
    }

}
