package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONObject;

import observer.Observer;
import observer.Subject;
import persistence.Writable;

// Represents a user, with a username, password, and budget associated with them.
public class User implements Writable, Observer, Subject {
    private String username;
    private String password;
    private Budget budget;
    private List<Observer> observers;
    private double lowBudgetWarning;

    // Constructs a user with username, password and no budget associated with them. 
    // Note: budget is added when they actually run the app!
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.budget = null;
        this.lowBudgetWarning = 0;

        this.observers = new ArrayList<>();
    }

    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public Budget getBudget() {
        return budget;
    }

    public double getLowBudgetWarning() {
        return lowBudgetWarning;
    }

    // adds this user as an observer of its budget
    public void setBudget(Budget budget) {
        this.budget = budget;
        if (this.budget != null) {
            this.budget.addObserver(this);
        }
    }

    public void setLowBudgetWarning(double amt) {
        this.lowBudgetWarning = amt;
    }

    @Override
    // EFFECTS: converts user object to JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("username", username);
        json.put("password", password);
        json.put("lowBudgetWarning", lowBudgetWarning);
        if (budget == null) {
            json.put("budget", JSONObject.NULL);
        } else {
            json.put("budget", budget.toJson());
        }
        return json;
    }

    @Override
    // doesnt need to do anything, just notify users of a change.
    public void update() {
        notifyObservers();
    }

    @Override
    public void addObserver(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    @Override
    public void removeObserver(Observer o) {
        observers.remove(o);
    }

    @Override
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update();
        }
    }



    
}
