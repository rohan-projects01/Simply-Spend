package ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.Debtor;

// represents an input handler, gets all user details needed to create an expense, 
@ExcludeFromJacocoGeneratedReport
public class ExpenseInputHandler {
    private Scanner input;

    // EFFECTS: constructs an inputHandler with an input to perform
    // user input related operations on an Expense. 
    public ExpenseInputHandler(Scanner input) {
        this.input = input;
    }

    // REQUIRES: name length > 0, name is a string.
    // MODIFIES: this
    // EFFECTS: gets the name of the expense from the user.
    public String getExpenseName() {
        String name;
        do {
            System.out.println("Enter the name of your expense: ");
            String dummyName = input.nextLine();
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
    public double getExpensePrice() {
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
    public LocalDate getExpenseDate() {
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

    // REQUIRES: names of debtors > 0
    // MODIFIES: Expense
    // EFFECTS: adds debtors to an expense.
    // needs work need to add money input to this as well, then update the viewing function!!!
    @SuppressWarnings("methodlength")
    public List<Debtor> getExpenseDebtors() { 
        String debtorName;
        Double debtorAmtBorrowed;
        List<Debtor> debtors = new ArrayList<>();
        System.out.println("Enter debtor names & Amt owed, press enter after each: ('done' to finish/ if none)");
        while (true) {
            System.out.println("Debtor Name: ");
            debtorName = input.nextLine();
            if (debtorName.equalsIgnoreCase("done")) {
                break;
            }
            if (debtorName.isEmpty()) {
                System.out.println("Name length must be > 0");
                continue;
            }
            while (true) {
                System.out.println("Amt borrowed: ");
                debtorAmtBorrowed = input.nextDouble();
                String dummyDebtor = input.nextLine();
                if (debtorAmtBorrowed <= 0) {
                    System.out.println("Invalid amt borrowed");
                    continue;
                } else {
                    break;
                }
            }
            debtors.add(new Debtor(debtorName, debtorAmtBorrowed));
        }
        return debtors;
    }

    // EFFECTS: converts string date format DD-MM-YYYY to LocalDate format.
    private LocalDate stringToDate(String chosenDate) {
        LocalDate date;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        date = LocalDate.parse(chosenDate, format);
        return date;
    }
}
