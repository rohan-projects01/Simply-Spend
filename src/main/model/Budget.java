package model;

import java.util.ArrayList;

public class Budget {
    private int totalBudget;
    private int remainingBudget;
    private ArrayList<Expense> expenseList;

    // REQUIRES: totalBudget > 0.
    // EFFECTS: Constructs a new budget with a totalBudget and a remainingBudget = totalBudget
    // and an empty list of expenses. 
    public Budget(int totalBudget){
        // stub
    }

    // MODIFIES: this
    // EFFECTS: adds an expense to the list of expenses, and subtracts its price from remaining budget. 
    public ArrayList<Expense> addExpense(Expense expense){
        return null;// stub
    }

    // REQUIRES: expenseList.size() > 0
    // MODIFIES: this
    // EFFECTS: removes the selected expense from the list of expenses and adds its price to remainingBudget. 
    public ArrayList<Expense> removeExpense(Expense expense){
        return null; //stub

    }

    public int getTotalBudget(){
        return 0; //stub
    }

    public int getRemainingBudget(){
        return 0; //stub
    }

    public ArrayList<Expense> getExpenseList(){
        return null; // stub
    }

    public int setTotalBudget(int newBudget){
        return 0; //stub
    }





}
