package ui;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import model.Budget;
import model.Expense;
import java.util.Iterator;


public class BudgetApp {
    private Scanner input;
    private Budget myBudget;
    private Double totalBudget;
    private boolean continueRunning;
    private Double warningAmt;
    private String name;
    private Double price;
    private String chosenDate;



    // EFFECTS: Runs the application. 
    public BudgetApp() {
        runBudgetApp();
    }

    //MODIFIES: this 
    //EFFECTS: processes the user's input and lets them set an initial budget. 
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

    //EFFECTS: Displays different menu options to the user
    public void showMenu() {
        System.out.println("To log an expense: press l ");
        System.out.println("To view your expenses: press v ");
        System.out.println("To view your total budget: press b ");
        System.out.println("To edit your total budget: press e ");
        System.out.println("To remove an expense: press r ");
        System.out.println("To edit an expense: press w");
        System.out.println("To quit: press q \n");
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
            case "w":
                editExpense();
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
        Expense myExpense = new Expense(expensePrice, expenseDate, expenseName); 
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
            System.out.println();
        }

        if (myBudget.getExpenseList().isEmpty()) {
            System.out.println("You have no expenses. \n");
        }
    }

    // REQUIRES: expenseList not be empty.
    // MODIFIES: this
    // EFFECTS: removes an expense from list of expenses, updates all other relevant values. 
    @SuppressWarnings("methodlength")
    public void removeExpense() {
        boolean isFound = false;
        Iterator<Expense> expensesIterator = myBudget.getExpenseList().iterator();
        System.out.println("For the purchase you wish to remove, enter below: ");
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
                myBudget.removeExpense(expense);
                expensesIterator.remove();
                isFound = true;
                System.out.println("Expense successfully removed!");
                break;
            }
        }
        if (!isFound) {
            System.out.println("The expense you are looking for cannot be found. /n");
        } else {
            System.out.println("Your new total spent is: $" + myBudget.getTotalSpent());
            remainingBudget();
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

    // EFFECTS: gets the remaining budget left, and checks if user is over budget or not. 
    public void remainingBudget() {
        if (myBudget.getRemainingBudget() < 0) {
            System.out.println("You have gone over budget by: $" + -myBudget.getRemainingBudget() + "\n");
        } else {
            System.out.println("Your remaining budget is: $" + myBudget.getRemainingBudget() + "\n");
        }

    }

    // REQUIRES: expenses list not be empty.
    // MODIFIES: this
    // EFFECTS: edits a chosen expense for the user
    public void editExpense(){
        boolean isFound = false;
        getExpenseDetails();

    }

    // EFFECTS: gets details of expense from the user.
    public void getExpenseDetails(){
        System.out.println("For your purchase, enter below: ");
        System.out.println("Name: ");
        String dummyName = input.nextLine();
        String name = input.nextLine();
        System.out.println("Price: ");
        Double price = input.nextDouble();
        System.out.println("Date: (DD-MM-YYYY)");
        String dummyDate = input.nextLine(); 
        String chosenDate = input.nextLine();
    }

    // EFFECTS: finds an expense from the list of expenses.
    public void findExpense(){
        
    }
}

