package ui;

import java.util.Scanner;

import model.AbstractExpense;
import model.Budget;
import model.Debtor;
import model.FixedExpense;
import model.VariableExpense;

import java.time.LocalDate;
import java.util.Iterator;
import java.util.List;

// Budget application
public class BudgetApp {
    private Scanner input;
    private Budget myBudget;
    private Double totalBudget;
    private boolean continueRunning;
    private Double warningAmt;
    private ExpenseInputHandler expenseInputHandler;

    // EFFECTS: Runs the application.
    public BudgetApp() {
        runBudgetApp();
    }

    // MODIFIES: this
    // EFFECTS: processes the user's input and lets them set an initial budget.
    private void runBudgetApp() {
        input = new Scanner(System.in);
        expenseInputHandler = new ExpenseInputHandler(input);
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

        String name = expenseInputHandler.expenseName();
        double price = expenseInputHandler.expensePrice();
        LocalDate date = expenseInputHandler.expenseDate();
        List<Debtor> debtors = expenseInputHandler.expenseDebtors();
        
        switch (expenseType) {
            case "d":
                myBudget.addExpense(VariableExpense.createVariableExpense(price, date, name, debtors));
                break;
            case "f":
                myBudget.addExpense(FixedExpense.createFixedExpense(price, date, name));
                break;
            default:
                System.out.println("Invalid option selected, please choose again: ");
                break;
        }

        System.out.println("Your expense has been successfully added! ");
        System.out.println("Your total spend is: $" + myBudget.getTotalSpent());
        remainingBudget();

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
            System.out.println("\nName: " + expense.getDescription());
            System.out.println("Price: $" + expense.getPrice());
            System.out.println("Date: " + expense.getDate());

            if (expense instanceof VariableExpense) {
                VariableExpense variableExpense = (VariableExpense) expense; 
                for (Debtor debtor : variableExpense.getDebtors()) {
                    System.out.println("Debtor Name: " + debtor.getName());
                    System.out.println("Amt Borrowed: $" + debtor.getAmtBorrowed() + "\n");
                }
            }

            // modify further for FixedExpense. 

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
    // EFFECTS: removes debtor(s) from the list of debtors of an expense.
    private void paidByDebtor() {
        AbstractExpense chosenExpense = findExpense();

        if (chosenExpense == null) {
            System.out.println("The expense you are looking for cannot be found. \n");
        } else {
            System.out.println(
                    "Enter names of the debtor(s) who have paid, press enter after each name: ('done' to finish)");
            while (true) {
                String debtorName = input.nextLine();
                if (debtorName.equalsIgnoreCase("done")) {
                    System.out.println("Debtor(s) removed!");
                    break;
                }
                VariableExpense variableExpense = (VariableExpense) chosenExpense; 
                Debtor chosenDebtor = variableExpense.findDebtor(debtorName);
                variableExpense.getDebtors().remove(chosenDebtor);   
            }
        }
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
        @SuppressWarnings("unused") // surspressed warning here. The dummyValue is needed!
        String dummyName = input.nextLine();
        String name = input.nextLine();
        System.out.println("Price: ");
        Double price = input.nextDouble();
        System.out.println("Date: (DD-MM-YYYY)");
        @SuppressWarnings("unused") // surspressed warning here. The dummyValue is needed!
        String dummyDate = input.nextLine();
        String chosenDate = input.nextLine();

        while (expensesIterator.hasNext()) {
            AbstractExpense expense = expensesIterator.next();
            if (name.equals(expense.getDescription())
                    && price == expense.getPrice()
                    && AbstractExpense.stringToDate(chosenDate).isEqual(expense.getDate())) {
                isFound = true;
                return expense;
            }
        }
        return null;
    }

}
