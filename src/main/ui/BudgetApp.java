package ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

import model.AbstractExpense;
import model.Budget;
import model.Debtor;
import model.Expense;
import model.FixedExpense;
import model.VariableExpense;
import model.exceptions.EmptyDebtorsListException;


import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

// Budget application
public class BudgetApp {
    private Scanner input;
    private Budget myBudget;
    private Double totalBudget;
    private boolean continueRunning;
    private Double warningAmt;

    // EFFECTS: Runs the application.
    public BudgetApp() {
        runBudgetApp();
    }

    // MODIFIES: this
    // EFFECTS: processes the user's input and lets them set an initial budget.
    private void runBudgetApp() {
        input = new Scanner(System.in);
        System.out.println("Welcome to Simply Spend!");
        System.out.println("Please set your total budget: ");
        totalBudget = input.nextDouble();
        myBudget = new Budget(totalBudget);
        System.out.println("Please set your Low Budget Warning amount: $");
        warningAmt = input.nextDouble();

        continueRunning = true;

        while (continueRunning) {
            showMenu();
            lowBudgetWarning();
            String chosenOption = input.next();
            processOption(chosenOption);
        }
    }

    // EFFECTS: Displays different menu options to the user
    private void showMenu() {
        System.out.println("Select option below: ");
        System.out.println("\tTo log an expense: press l ");
        System.out.println("\tTo view your expenses: press v ");
        System.out.println("\tTo view your total budget: press b ");
        System.out.println("\tTo edit your total budget: press e ");
        System.out.println("\tTo remove an expense: press r ");
        System.out.println("\tIf you have been paid by a debtor(s): press p");
        System.out.println("\tTo quit: press q \n");
    }

    // MODIFIES: this
    // EFFECTS: processess the users chosen commmand.
    @SuppressWarnings("methodlength")
    private void processOption(String chosenOption) {
        switch (chosenOption) {
            case "l":
                logExpense();
                break;
            case "v":
                viewExpenses();
                break;
            case "b":
                System.out.println("Your total budget is : $" + myBudget.getTotalBudget() + "\n");
                break;
            case "e":
                editBudget();
                break;
            case "r":
                removeExpense();
                break;
            case "p":
                paidByDebtor();
                break;
            case "q":
                continueRunning = false;
                break;
            default:
                System.out.println("Invalid option selected, please choose again: ");
                break;
        }
    }

    // MODIFIES: this
    // EFFECTS: logs an expense for the user and adds it to the list of expenses.
    private void logExpense() {
        System.out.println("What type of expense would you like to log? ");
        System.out.println("\t Variable/Day-to-Day expense: press d ");
        System.out.println("\t Fixed/Recurring expense: press f ");
        String expenseType = input.next();
        
        switch (expenseType) {
            case "d":
                myBudget.addExpense(VariableExpense.createVariableExpense(input));
            case "f":
                myBudget.addExpense(FixedExpense.createFixedExpense(input));
            default:
                System.out.println("Invalid option selected, please choose again: ");
                break;
        }

        System.out.println("Your expense has been successfully added! ");
        System.out.println("Your total spend is: $" + myBudget.getTotalSpent());
        remainingBudget();

    }

//     // REQUIRES: name length > 0, name is a string.
//     // MODIFIES: this
//     // EFFECTS: gets the name of the expense from the user.
    private String expenseName() {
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
    private Double expensePrice() {
        Double price;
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
    private LocalDate expenseDate() {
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
    private List<Debtor> expenseDebtors() {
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

    // REQUIRES: newBudget > 0
    // MODIFIES: this, budget
    // EFFECTS: changes the users budget to a new budget of their choosing.
    private void editBudget() {
        System.out.println("Your current total budget is: " + myBudget.getTotalBudget());
        remainingBudget();
        System.out.println("Enter your new budget below: ");
        Double newBudget = input.nextDouble();
        while (newBudget <= 0) {
            System.out.println("Budget must be > 0");
        }
        myBudget.setTotalBudget(newBudget);
        System.out.println("Your new total budget is: $" + myBudget.getTotalBudget());
        remainingBudget();
    }

    // EFFECTS: displays the list of expenses to the user.
    private void viewExpenses() {
        for (AbstractExpense expense : myBudget.getExpenseList()) {
            System.out.println();
            System.out.println("Name: " + expense.getDescription());
            System.out.println("Price: $" + expense.getPrice());
            System.out.println("Date: " + expense.getDate());
            System.out.println("Debtors: " + expense.getDebtors());
            System.out.println();
        }
    }

    // MODIFIES: this
    // EFFECTS: removes an expense from list of expenses, updates all other relevant
    // values.
    private void removeExpense() {
        AbstractExpense chosenExpense = findExpense();
        if (chosenExpense == null) {
            System.out.println("The expense you are looking for cannot be found. \n");
        } else {
            myBudget.removeExpense(chosenExpense);
            System.out.println("Expense successfully removed!");
            System.out.println("Your new total spent is: $" + myBudget.getTotalSpent());
            remainingBudget();

        }
    }

    // MODIFIES: Expense
    // EFFECTS: removes debtor(s) from the list of debtors of an expese.
    private void paidByDebtor() {
        AbstractExpense chosenExpense = findExpense();
        if (chosenExpense == null) {
            System.out.println("The expense you are looking for cannot be found. \n");
        } else {
            System.out.println(
                    "Enter names of the debtor(s) who have paid, press enter after each name: ('done' to finish)");
            while (true) {
                String debtor = input.nextLine();
                if (debtor.equalsIgnoreCase("done")) {
                    System.out.println("Debtor(s) removed!");
                    break;
                }
                try {
                    chosenExpense.paidByDebtor(debtor); //cant take a string, must find the debtor first, make a method for that.
                } catch (EmptyDebtorsListException e) {
                    System.out.println("There are no debtors left for this expense...");
                   // e.printStackTrace();
                }
            }
        }
    }

    // EFFECTS: converts string date format DD-MM-YYYY to LocalDate format.
    private LocalDate stringToDate(String chosenDate) {
        LocalDate date;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        date = LocalDate.parse(chosenDate, format);
        return date;
    }

    // EFFECTS: notifies user when budget left falls below a certain amount.
    private void lowBudgetWarning() {
        if (myBudget.getRemainingBudget() <= warningAmt) {
            System.out.println("Your budget has fallen below $" + warningAmt);
            remainingBudget();
        }
    }

    // EFFECTS: gets the remaining budget left, and checks if user is over budget or
    // not.
    private void remainingBudget() {
        if (myBudget.getRemainingBudget() < 0) {
            System.out.println("You have gone over budget by: $" + -myBudget.getRemainingBudget() + "\n");
        } else {
            System.out.println("Your remaining budget is: $" + myBudget.getRemainingBudget() + "\n");
        }

    }

    // EFFECTS: finds an expense from the list of expenses.
    private AbstractExpense findExpense() {
        boolean isFound = false;
        Iterator<AbstractExpense> expensesIterator = myBudget.getExpenseList().iterator();
        viewExpenses();
        System.out.println("Enter the expense details below: ");
        System.out.println("Name: ");
        String dummyName = input.nextLine();
        String name = input.nextLine();
        System.out.println("Price: ");
        Double price = input.nextDouble();
        System.out.println("Date: (DD-MM-YYYY)");
        String dummyDate = input.nextLine();
        String chosenDate = input.nextLine();

        while (expensesIterator.hasNext()) {
            AbstractExpense expense = expensesIterator.next();
            if (name.equals(expense.getDescription())
                    && price == expense.getPrice()
                    && stringToDate(chosenDate).isEqual(expense.getDate())) {
                isFound = true;
                return expense;
            }
        }
        return null;
    }
}
