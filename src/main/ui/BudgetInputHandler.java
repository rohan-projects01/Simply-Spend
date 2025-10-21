package ui;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import model.Debtor;
import model.FixedExpense;
import model.VariableExpense;

// represents an input handler, gets all user details needed to create an budget, and 
// add/remove/find expenses in a budget. 
public class BudgetInputHandler {
    private Scanner input;
    private ExpenseInputHandler expenseInputHandler;

    public BudgetInputHandler(Scanner input) {
        this.input = input;
        expenseInputHandler = new ExpenseInputHandler(input);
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
        double newBudget = input.nextDouble();
        while (newBudget <= 0) {
            System.out.println("Budget must be > 0");
        }
        return newBudget;
    }
   
}
