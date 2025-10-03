package ui;

import java.util.Scanner;

import model.Budget;

public class BudgetApp {
    private Scanner input;
    private Budget myBudget;
    private int totalBudget;
    private boolean continueRunning;


    public BudgetApp(){
        runBudgetApp();
    }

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

    public void showMenu(){
        System.out.println("To log an expense: press l ");
        System.out.println("To view your past expenses: press p \n");
        System.out.println("To view your total budget: press b \n");
        System.out.println("To alter your total budget: press a \n");
        System.out.println("To remove an expense: press r \r");
        System.out.println("To quit: press q \n");
    }

    public void processOption(String chosenOption){
        switch (chosenOption) {
            case "l":
                logExpense();
                break;
            case "p":
                showPastExpenses();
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

}
