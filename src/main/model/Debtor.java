package model;

import org.json.JSONObject;

import persistence.Writable;

// Represents a debtor with a name, an amount owed, and a paid/not paid status. 
public class Debtor implements Writable{
    private String name;
    private Double amtBorrowed;
    private Boolean paidStatus;

    // EFFECTS: creates a new debtor with a name, and an amtBorrowed from the user of the budgetApp.
    // and a false paid status. 
    public Debtor(String name, double amtBorrowed) {
        this.name = name;
        this.amtBorrowed = amtBorrowed;
        paidStatus = false;

    }

    public String getName() {
        return name;
    }

    public double getAmtBorrowed() {
        return amtBorrowed;
    }

    public boolean getPaidStatus() {
        return paidStatus;
    }


    // MODIFIES: this
    // EFFECTS: marks the debtor as having paid off their expense/ portion of expense if it was split. 
    public void markAsPaid() {
        paidStatus = true;

    }

    @Override
    public JSONObject toJson() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'toJson'");
    }

    

}
