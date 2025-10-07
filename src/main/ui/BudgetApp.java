package ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import model.Budget;
import model.Expense;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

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
    public void runBudgetApp() {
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
    public void showMenu() {
        System.out.println("Select option below: ");
        System.out.println("\tTo log an expense: press l ");
        System.out.println("\tTo view your expenses: press v ");
        System.out.println("\tTo view your total budget: press b ");
        System.out.println("\tTo edit your total budget: press e ");
        System.out.println("\tTo remove an expense: press r ");
        System.out.println("\t If you have been paid by a debtor(s): press p");
        System.out.println("\tTo quit: press q \n");
    }

    // MODIFIES: this
    // EFFECTS: processess the users chosen commmand.
    public void processOption(String chosenOption) {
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
    public void logExpense() {
        System.out.println("Please enter the details of your expense below: ");
        String expenseName = expenseName();
        Double expensePrice = expensePrice();
        LocalDate expenseDate = expenseDate();
        List<String> expenseDebtors = expenseDebtors();
        Expense myExpense = new Expense(expensePrice, expenseDate, expenseName, expenseDebtors);
        myBudget.addExpense(myExpense);
        System.out.println();
        System.out.println("Your expense has been successfully added! ");
        System.out.println("Your total spend is: $" + myBudget.getTotalSpent());
        remainingBudget();
        System.out.println();
    }

    // REQUIRES: name length > 0, name is a string.
    // MODIFIES: this
    // EFFECTS: gets the name of the expense from the user.
    public String expenseName() {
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
    public Double expensePrice() {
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
    public LocalDate expenseDate() {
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
    public List<String> expenseDebtors() {
        List<String> debtors = new ArrayList<>();
        String debtor;
        boolean keepGoing;
        System.out.println("Enter the names of your debtors, press enter after each name: ('done' to finish/ if none)");
        while (true) {
            do {
                debtor = input.nextLine();
                if (debtor.isEmpty()) {
                    System.out.println("Invalid name selected: Length must be > 0");
                }
            } while (debtor.isEmpty());
            if (debtor.equalsIgnoreCase("done")) {
                break;
            }
            debtors.add(debtor);
        }
        return debtors;
    }

    // REQUIRES: newBudget > 0
    // MODIFIES: this, budget
    // EFFECTS: changes the users budget to a new budget of their choosing.
    public void editBudget() {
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
    public void viewExpenses() {
        for (Expense expense : myBudget.getExpenseList()) {
            System.out.println();
            System.out.println("Name: " + expense.getDescription());
            System.out.println("Price: $" + expense.getPrice());
            System.out.println("Date: " + expense.getDate());
            System.out.println("Debtors: " + expense.getDebtors());
            System.out.println();
        }

        if (myBudget.getExpenseList().isEmpty()) {
            System.out.println("You have no expenses. \n");
        }
    }

    // REQUIRES: expenseList not be empty.
    // MODIFIES: this
    // EFFECTS: removes an expense from list of expenses, updates all other relevant
    // values.
    @SuppressWarnings("methodlength")
    public void removeExpense() {
        Expense chosenExpense = findExpense();
        if (chosenExpense.equals(null)) {
            System.out.println("The expense you are looking for cannot be found. /n");
        } else {
            myBudget.removeExpense(chosenExpense);
            System.out.println("Expense successfully removed!");
            System.out.println("Your new total spent is: $" + myBudget.getTotalSpent());
            remainingBudget();
            
        }
    }

    // MODIFIES: Expense
    // EFFECTS: removes debtor(s) from the list of debtors of an expese.
    public void paidByDebtor() {
        boolean isFound = false;
        Iterator<Expense> expensesIterator = myBudget.getExpenseList().iterator();
        System.out.println("For the purchase for which a debtor has paid you back, enter below: ");
        System.out.println("Name: ");
        String dummyName = input.nextLine();
        String name = input.nextLine();
        System.out.println("Price: ");
        Double price = input.nextDouble();
        System.out.println("Date: (DD-MM-YYYY)");
        String dummyDate = input.nextLine();
        String chosenDate = input.nextLine();

        while (expensesIterator.hasNext()) {
            Expense expense = expensesIterator.next();
            if (name.equals(expense.getDescription())
                    && price == expense.getPrice()
                    && stringToDate(chosenDate).isEqual(expense.getDate())) {
                System.out.println(
                        "Enter names of the debtor(s) who have paid, press enter after each name: ('done' to finish)");
                while (true) {
                    String debtor = input.nextLine();
                    if (debtor.equalsIgnoreCase("done")) {
                        break;
                    }
                    expense.getDebtors().remove(debtor);
                }
                isFound = true;
                break;
            }
        }
        if (!isFound) {
            System.out.println("The expense you are looking for cannot be found. /n");
        } else {
            System.out.println("Debtor(s) removed!");
        }
    }

    // EFFECTS: converts string date format DD-MM-YYYY to LocalDate format.
    public LocalDate stringToDate(String chosenDate) {
        LocalDate date;
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        date = LocalDate.parse(chosenDate, format);
        return date;
    }

    // EFFECTS: notifies user when budget left falls below a certain amount.
    public void lowBudgetWarning() {
        if (myBudget.getRemainingBudget() <= warningAmt) {
            System.out.println("Your budget has fallen below $" + warningAmt);
            remainingBudget();
        }
    }

    // EFFECTS: gets the remaining budget left, and checks if user is over budget or
    // not.
    public void remainingBudget() {
        if (myBudget.getRemainingBudget() < 0) {
            System.out.println("You have gone over budget by: $" + -myBudget.getRemainingBudget() + "\n");
        } else {
            System.out.println("Your remaining budget is: $" + myBudget.getRemainingBudget() + "\n");
        }

    }

    // EFFECTS: finds an expense from the list of expenses.
    public Expense findExpense() {
        boolean isFound = false;
        Iterator<Expense> expensesIterator = myBudget.getExpenseList().iterator();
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
            Expense expense = expensesIterator.next();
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
