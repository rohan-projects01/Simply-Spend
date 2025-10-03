package ui;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.Scanner;

import model.Budget;
import model.Expense;
// add signatures to all methods!
public class BudgetApp {
    private Scanner input;
    private Budget myBudget;
    private int totalBudget;
    private boolean continueRunning;

    // EFFECTS: Runs the application. 
    public BudgetApp(){
        runBudgetApp();
    }

    //MODIFIES: this 
    //EFFECTS: processes the user's input and lets them set an initial budget. 
    public void runBudgetApp(){
        System.out.println("Welcome to Simply Spend!");
        System.out.println("Please set your total budget: \n");
        totalBudget = input.nextInt();
        myBudget = new Budget(totalBudget); 

        continueRunning = true;

        while (continueRunning) {
            showMenu();
            String chosenOption = input.next();
            processOption(chosenOption);
        }        
    }

    //EFFECTS: Displays different menu options to the user
    public void showMenu(){
        System.out.println("To log an expense: press l ");
        System.out.println("To view your expenses: press p \n");
        System.out.println("To view your total budget: press b \n");
        System.out.println("To alter your total budget: press a \n");
        System.out.println("To remove an expense: press r \r");
        System.out.println("To quit: press q \n");
    }

    // MODIFIES: this
    // EFFECTS: processess the users chosen commmand. 
    public void processOption(String chosenOption){
        switch (chosenOption) {
            case "l":
                logExpense();
                break;
            case "p":
                viewExpenses();
                break;
            case "b":
                showTotalBudget();
                break;
            case "a":
                EditBudget();
                break;
            case "r":
                removeExpense();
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
    public void logExpense(){
        System.out.println("Please enter the details of your expense below: ");
        expenseName(); 
        expensePrice(); 
        expenseDate(); 
        Expense myExpense = new Expense(expensePrice(), expenseDate(), expenseName());
        myBudget.addExpense(myExpense);
    }

    // REQUIRES: name length > 0
    // MODIFIES: this
    // EFFECTS: gets the name of the expense from the user.
    public String expenseName(){
        System.out.println("Enter the name of your expense: ");
        String name = input.nextLine();
        while (name.length() == 0){
            System.out.println("Invalid name selected: Length must be > 0");
        }
        return name;
    }

    // REQUIRES: price > 0
    // MODIFIES: this 
    // EFFECTS: gets the price of the expense from the user.
    public int expensePrice(){
        System.out.println("Enter the price of your expense: ");
        int price = input.nextInt();
        while (price <= 0){
            System.out.println("Invalid price selected: must be > 0");
        }
        return price;
    }

    // REQUIRES: the date not be greater than today's date 
    // MODIFIES: this
    // EFFECTS: gets the date of expense from user. 
    public LocalDate expenseDate(){
        System.out.println("Enter the purchase date of your expense: (DD-MM-YYYY) ");
        String chosenDate = input.nextLine();
        DateTimeFormatter format = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        LocalDate date = LocalDate.parse(chosenDate, format);
        while (date.isAfter(LocalDate.now())){
            System.out.println("Invalid date: cannot be greater than today's date");
        }
        return date;
    }

    // EFFECTS: displays the list of expenses to the user
    public void viewExpenses(){
        System.out.println(myBudget.getExpenseList());
    }

    

}

