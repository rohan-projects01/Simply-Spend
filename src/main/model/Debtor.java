package model;

import org.json.JSONObject;

import persistence.Writable;

// Represents a debtor with a name, an amount owed, and a paid/not paid status. 
public class Debtor implements Writable{
    private String name;
    private Double amtBorrowed;

    // EFFECTS: creates a new debtor with a name, and an amtBorrowed from the user of the budgetApp.
    // and a false paid status. 
    public Debtor(String name, double amtBorrowed) {
        this.name = name;
        this.amtBorrowed = amtBorrowed;

    }

    public String getName() {
        return name;
    }

    public double getAmtBorrowed() {
        return amtBorrowed;
    }

    @Override
    public JSONObject toJson() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toJson'");
    }

    

}
