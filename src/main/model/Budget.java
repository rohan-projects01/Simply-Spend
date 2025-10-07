package model;

import java.util.ArrayList;

import model.exceptions.EmptyExpenseListException;

public class Budget {
    private Double totalBudget;
    private Double remainingBudget;
    private ArrayList<Expense> expenseList;
    private Double totalSpent;

    // REQUIRES: totalBudget > 0.
    // EFFECTS: Constructs a new budget with a totalBudget and a remainingBudget = totalBudget
    // and an empty list of expenses and totalSpent of zero dollars.
    public Budget(Double totalBudget) {
        this.totalBudget = totalBudget;
        remainingBudget = this.totalBudget;
        expenseList = new ArrayList<>();
        totalSpent = 0.0;

    }

    // MODIFIES: this
    // EFFECTS: adds an expense to the list of expenses, and subtracts its price from remaining budget
    // and adds its price to totalSpent.
    public void addExpense(Expense expense) {
        expenseList.add(expense);
        remainingBudget -= expense.getPrice();
        totalSpent += expense.getPrice();
    }
    
    // MODIFIES: this
    // EFFECTS: adds price of expense to remainingBudget.
    // and subtracts its price from totalSpent. 
    public void removeExpense(Expense expense) throws EmptyExpenseListException {
        if (expenseList.isEmpty()) {
            throw new EmptyExpenseListException();
        }
        expenseList.remove(expense); 
        remainingBudget += expense.getPrice();
        totalSpent -= expense.getPrice();
    }

    public Double getTotalBudget() {
        return totalBudget;
    }

    public Double getRemainingBudget() {
        return remainingBudget;
    }

    public ArrayList<Expense> getExpenseList() {
        return expenseList;
    }

    public void setTotalBudget(Double newBudget) {
        this.totalBudget = newBudget;   
    }

    public Double getTotalSpent() {
        return totalSpent;
    }





}
