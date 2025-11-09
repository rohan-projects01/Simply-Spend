package model;


import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// represents all the users who have accounts and handles login authentication
public class Users implements Writable {
    private List<User> users;

    // constructs an empty list of users...
    public Users() {
        users = new ArrayList<>();
    }

    public List<User> getUsers() {
        return users;
    }

    // MODIFIES: this
    // EFFECTS: adds a user to the list of users
    public void addUser(User user) {

    }

    // EFFECTS: checks if given user is in the list of current users
    public Boolean authenticateUser(String username, String password) {
        return false;

    }

    @Override
    // EFFECTS: converts users object to JsonObject
    public JSONObject toJson() {
        return null;
    }


    // EFFECTS: returns users in this application as a JSON array
    public JSONArray usersToJson() {
        return null;

    }






}
