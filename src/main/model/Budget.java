package model;

import java.util.ArrayList;

public class Budget {
    private int totalBudget;
    private int remainingBudget;
    private ArrayList<Expense> expenseList;
    private int totalSpent;

    // REQUIRES: totalBudget > 0.
    // EFFECTS: Constructs a new budget with a totalBudget and a remainingBudget = totalBudget
    // and an empty list of expenses and totalSpent of zero dollars.
    public Budget(int totalBudget) {
        this.totalBudget = totalBudget;
        remainingBudget = this.totalBudget;
        expenseList = new ArrayList<>();
        totalSpent = 0;

    }

    // MODIFIES: this
    // EFFECTS: adds an expense to the list of expenses, and subtracts its price from remaining budget
    // and adds its price to totalSpent.
    public void addExpense(Expense expense) {
        expenseList.add(expense);
        remainingBudget -= expense.getPrice();
        totalSpent += expense.getPrice();
    }

    // REQUIRES: expenseList.size() > 0
    // MODIFIES: this
    // EFFECTS: removes the selected expense from the list of expenses and adds its price to remainingBudget.
    // and subtracts its price from totalSpent. 
    public void removeExpense(Expense expense) {
        expenseList.remove(expense);
        remainingBudget += expense.getPrice();
        totalSpent -= expense.getPrice();
    }

    public int getTotalBudget() {
        return totalBudget;
    }

    public int getRemainingBudget() {
        return remainingBudget;
    }

    public ArrayList<Expense> getExpenseList() {
        return expenseList;
    }

    public void setTotalBudget(int newBudget) {
        this.totalBudget = newBudget;   
    }

    public int getTotalSpent() {
        return totalSpent;
    }





}
