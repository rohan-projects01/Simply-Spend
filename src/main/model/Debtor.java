package model;

import org.json.JSONObject;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import persistence.Writable;

// Represents a debtor with a name, an amount owed, and a paid/not paid status. 
public class Debtor implements Writable {
    private String name;
    private Double amtBorrowed;

    // EFFECTS: creates a new debtor with a name, and an amtBorrowed from the user of the budgetApp.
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
    // EFFECTS: converts debtor to a JSONObject. 
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("name", name);
        json.put("amtBorrowed", amtBorrowed);
        return json;
    }

    @ExcludeFromJacocoGeneratedReport
    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        result = prime * result + ((amtBorrowed == null) ? 0 : amtBorrowed.hashCode());
        return result;
    }

    @SuppressWarnings("methodlength")
    @ExcludeFromJacocoGeneratedReport
    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null) {
            return false;
        }
        if (getClass() != obj.getClass()) {
            return false;
        }
        Debtor other = (Debtor) obj;
        if (name == null) {
            if (other.name != null) {
                return false;
            }
        } else if (!name.equals(other.name)) {
            return false;
        }
        if (amtBorrowed == null) {
            if (other.amtBorrowed != null) {
                return false;
            }
        } else if (!amtBorrowed.equals(other.amtBorrowed)) {
            return false;
        }
        return true;
    }

    

}
