package model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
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


    // REQUIRES: name length > 0, name is a string.
    // MODIFIES: this
    // EFFECTS: gets the name of the expense from the user.
    public String expenseName(Scanner input) {
        String name;
        do {
            String dummyName = input.nextLine();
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
            date = stringToDate(chosenDate);
            if (date.isAfter(LocalDate.now())) {
                System.out.println("Invalid date: cannot be greater than today's date");
            }
        } while (date.isAfter(LocalDate.now()));
        return date;
    }

    // REQUIRES: debtors > 0
    // MODIFIES: this
    // EFFECTS: adds debtors to an expense.
    // needs work need to add money input to this as well, then update the viewing function!!!
    public List<Debtor> expenseDebtors(Scanner input) {
         boolean keepGoing;
        String debtorName;
        Double debtorAmtBorrowed;
        List<Debtor> debtors = new ArrayList<>();

        System.out.println("Enter the names of your debtors, and how much they owe you press enter after each name: ('done' to finish/ if none)");
        while (true) {
            do {
                debtorName = input.nextLine();
                debtorAmtBorrowed = input.nextDouble();
                if (debtorName.isEmpty()) {
                    System.out.println("Invalid name selected: Length must be > 0");
                }
                if (debtorAmtBorrowed == 0) {
                    System.out.println("AmtBorrowed must be > 0");
                }
            } while (debtorName.isEmpty());
            if (debtorName.equalsIgnoreCase("done")) {
                break;
            }
            Debtor myDebtor = new Debtor(debtorName, debtorAmtBorrowed);
            debtors.add(myDebtor);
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
