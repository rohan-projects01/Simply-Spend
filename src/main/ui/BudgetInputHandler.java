package ui;
import java.util.Scanner;



// represents an input handler, gets all user details needed to create an budget, and 
// add/remove/find expenses in a budget. 
public class BudgetInputHandler {
    private Scanner input;

    public BudgetInputHandler(Scanner input) {
        this.input = input;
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
