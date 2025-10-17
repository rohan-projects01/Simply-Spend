package model;

// Represents a debtor with a name, an amount owed, and a paid/not paid status. 
public class Debtor {

    // EFFECTS: creates a new debtor with a name, and an amtBorrowed from the user of the budgetApp.
    // and a false paid status. 
    public Debtor(String name, double amtBorrowed) {

    }

    public String getName() {
        return "";
    }

    public double getAmtBorrowed() {
        return 0.0;
    }

    public boolean getPaidStatus() {
        return false;
    }


    // MODIFIES: this
    // EFFECTS: marks the debtor as having paid off their expense/ portion of expense if it was split. 
    public boolean markAsPaid() {
        return false;

    }

}
