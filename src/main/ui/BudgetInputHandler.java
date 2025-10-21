package ui;
import java.time.LocalDate;
import java.util.Iterator;
import java.util.Scanner;

import model.AbstractExpense;



// represents an input handler, gets all user details needed to create an budget, and 
// add/remove/find expenses in a budget. 
public class BudgetInputHandler {
    private Scanner input;
    private ExpenseInputHandler expenseInputHandler;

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
        double newBudget = input.nextDouble();
        while (newBudget <= 0) {
            System.out.println("Budget must be > 0");
        }
        return newBudget;
    }


    // EFFECTS: finds an expense from the list of expenses.
    public AbstractExpense findExpense() {
        Iterator<AbstractExpense> expensesIterator = BudgetApp.getBudget().getExpenseList().iterator();

        System.out.println("Enter the expense details below: ");
        String name = expenseInputHandler.getExpenseName();
        double price = expenseInputHandler.getExpensePrice();
        LocalDate date = expenseInputHandler.getExpenseDate();

        while (expensesIterator.hasNext()) {
            AbstractExpense expense = expensesIterator.next();
            if (name.equals(expense.getDescription())
                    && price == expense.getPrice()
                    && date.isEqual(expense.getDate())) {
                return expense;
            }
        }
        return null;
    }

    // MODIFIES: this
    // EFFECTS: removes an expense from list of expenses, updates all other relevant
    // values.
    public void removeExpense() {
        AbstractExpense chosenExpense = findExpense();
        if (chosenExpense == null) {
            System.out.println("The expense you are looking for cannot be found. \n");
        } else {
            BudgetApp.getBudget().removeExpense(chosenExpense);
            System.out.println("Expense successfully removed!");
            System.out.println("Your new total spent is: $" + BudgetApp.getBudget().getTotalSpent());

        }
    }
   
}
