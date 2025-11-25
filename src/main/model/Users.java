package model;


import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import observer.Observer;
import observer.Subject;
import persistence.Writable;

// represents all the users who have accounts and handles login authentication
public class Users implements Writable, Subject, Observer {
    private List<User> users;
    private List<Observer> observers;

    // constructs an empty list of users...
    public Users() {
        users = new ArrayList<>();
        observers = new ArrayList<>();
    }

    public List<User> getUsers() {
        return users;
    }

    // MODIFIES: this
    // EFFECTS: adds a user to the list of users. 
    // want to notify observers when i add a user
    public void addUser(User user) {
        users.add(user);
        user.addObserver(this);
        notifyObservers();
        EventLog.getInstance().logEvent(new Event("New user added"));
    }

    // EFFECTS: checks if given user is in the list of current users
    public Boolean authenticateUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                EventLog.getInstance().logEvent(new Event("User authenticated"));
                return true;
            }
        }
        EventLog.getInstance().logEvent(new Event("User not authenticated"));
        return false;
    }

    // EFFECTS: finds a user from list of users or returns null otherwise
    public User findUser(String username, String password) {
        for (User user : users) {
            if (user.getUsername().equals(username) && user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }

    @Override
    // EFFECTS: converts users object to JsonObject
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("users", usersToJson());
        return json;
    }


    // EFFECTS: returns users in this application as a JSON array
    private JSONArray usersToJson() {
        JSONArray jsonArray = new JSONArray();

        for (User user : users) {
            jsonArray.put(user.toJson());
        }
        return jsonArray;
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

    @Override
    // want to notify observers when a user changes. 
    public void update() {
        notifyObservers();
    }

}
