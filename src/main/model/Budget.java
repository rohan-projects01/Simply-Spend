package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import observer.Observer;
import observer.Subject;
import persistence.Writable;

// Represents a budget, having a total budget, total spent ($), remanining budget ($)
// and a list of expenses.
public class Budget implements Writable, Subject {
    private Double totalBudget;
    private Double remainingBudget;
    private ArrayList<AbstractExpense> expenses;
    private Double totalSpent;
    private List<Observer> observers;

    // REQUIRES: totalBudget > 0.
    // EFFECTS: Constructs a new budget with a totalBudget and a remainingBudget = totalBudget
    // and an empty list of expenses and totalSpent of zero dollars, and an empty list of 
    // observers
    public Budget(Double totalBudget) { // should be able to start them with zero now!
        this.totalBudget = totalBudget;
        remainingBudget = this.totalBudget;
        this.expenses = new ArrayList<>();
        totalSpent = 0.0;
        observers = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds an expense to the list of expenses, and subtracts its price from remaining budget
    // and adds its price to totalSpent.
    public void addExpense(AbstractExpense expense) {
        expenses.add(expense);
        remainingBudget -= expense.getPrice();
        totalSpent += expense.getPrice();
    }

    // MODIFIES: this
    // EFFECTS: adds price of expense to remainingBudget.
    // and subtracts its price from totalSpent. 
    public void removeExpense(AbstractExpense expense) {
        expenses.remove(expense); 
        remainingBudget += expense.getPrice();
        totalSpent -= expense.getPrice();
    }

    // EFFECTS: finds and returns chosen expense from list of expenses, returns null
    // otherwise.
    public AbstractExpense findExpense(double price, LocalDate date, String description) {
        for (AbstractExpense expense : expenses) {
            if (description.equals(expense.getDescription())
                    && price == expense.getPrice()
                    && date.isEqual(expense.getDate())) {
                return expense;
            }   
        }
        return null;

    }

    public Double getTotalBudget() {
        return totalBudget;
    }

    public Double getRemainingBudget() {
        return remainingBudget;
    }

    public ArrayList<AbstractExpense> getExpenses() {
        return expenses;
    }

    public void setTotalBudget(Double newBudget) {
        this.totalBudget = newBudget;   
    }

    public Double getTotalSpent() {
        return totalSpent;
    }

    @Override
    // EFFECTS: converts budget object to a JSONObject.
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("totalBudget", totalBudget);
        json.put("totalSpent", totalSpent);
        json.put("remainingBudget", remainingBudget);
        json.put("expenses", expensesToJson());
        return json;
    }

    // EFFECTS: returns expenses in this budget as a JSON array
    private JSONArray expensesToJson() {
        JSONArray jsonArray = new JSONArray();

        for (AbstractExpense e : expenses) {
            jsonArray.put(e.toJson());
        }
        return jsonArray;
    }

    @Override
    public void addObserver(Observer o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'addObserver'");
    }

    @Override
    public void removeObserver(Observer o) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'removeObserver'");
    }

    @Override
    public void notifyObservers() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'notifyObservers'");
    }
}
