package model;

import org.json.JSONObject;

import observer.Observer;
import observer.Subject;
import persistence.Writable;

// Represents a user, with a username, password, and budget associated with them.
public class User implements Writable, Observer, Subject {
    private String username;
    private String password;
    private Budget budget;

    // Constructs a user with username, password and no budget associated with them. 
    // Note: budget is added when they actually run the app!
    public User(String username, String password) {
        this.username = username;
        this.password = password;
        this.budget = null;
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

    public void setBudget(Budget budget) {
        this.budget = budget;
    }

    @Override
    // EFFECTS: converts user object to JSON object
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("username", username);
        json.put("password", password);
        if (budget == null) {
            json.put("budget", JSONObject.NULL);
        } else {
            json.put("budget", budget.toJson());
        }
        return json;
    }

    @Override
    public void update() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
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
