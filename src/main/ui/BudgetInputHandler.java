package ui;

import java.time.LocalDate;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.AbstractExpense;
import model.Budget;


// represents an input handler, gets all user details needed to create an budget.
// Handles user inputs related to the user's budget. 
@ExcludeFromJacocoGeneratedReport
public class BudgetInputHandler {
    private Scanner input;
    private ExpenseInputHandler expenseInputHandler;


    // EFFECTS: constructs an inputHandler with an input, and an expenseInputHandler to perform
    // user input related operations on the Budget. 
    public BudgetInputHandler(Scanner input, ExpenseInputHandler expenseInputHandler) {
        this.input = input;
        this.expenseInputHandler = expenseInputHandler;
    }

    public double getTotalBudget() {
        System.out.println("Please set your total budget: ");
        return input.nextDouble();
    }

    public double getWarningAmt() {
        System.out.println("Please set your Low Budget Warning amount: $");
        return input.nextDouble();
    }

    public double getNewBudget() {
        System.out.println("Enter your new budget below: ");
        double newBudget;
        do {
            newBudget = input.nextDouble();
            if (newBudget <= 0) {
                System.out.println("Budget must be > 0");
            }
        } while (newBudget <= 0);
        return newBudget;
    }

    public String getExpenseType() {
        System.out.println("What type of expense would you like to log? ");
        System.out.println("\t Variable/Day-to-Day expense: press d ");
        System.out.println("\t Fixed/Recurring expense: press f ");
        String chosenType;

        do {
            chosenType = input.next();
            if (!chosenType.equals("d") && !chosenType.equals("f")) {
                System.out.println("Error: choose valid option");
            }
        } while (!chosenType.equals("d") && !chosenType.equals("f"));
        return chosenType;
    }

    // EFFECTS: finds an expense from the list of expenses.
    public AbstractExpense findExpense(Budget budget) {

        System.out.println("Enter the expense details below: ");
        String name = expenseInputHandler.getExpenseName();
        double price = expenseInputHandler.getExpensePrice();
        LocalDate date = expenseInputHandler.getExpenseDate();

        return budget.findExpense(price, date, name);
    }

    // MODIFIES: this
    // EFFECTS: removes an expense from list of expenses, updates all other relevant
    // values.
    public void removeExpense(Budget budget) {
        AbstractExpense chosenExpense = findExpense(budget);
        if (chosenExpense == null) {
            System.out.println("The expense you are looking for cannot be found. \n");
        } else {
            budget.removeExpense(chosenExpense);
            System.out.println("Expense successfully removed!");
            System.out.println("Your new total spent is: $" + budget.getTotalSpent());

        }
    }
}
