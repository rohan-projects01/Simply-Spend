package model;

import java.time.LocalDate;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

// represents a variable of day-to-day expense. 
// Typically something that is not purchased repeatedly over the same time interval. 
// with an already set list of debtors by the time the object is created!
public class VariableExpense extends AbstractExpense {
    private List<Debtor> debtors;

    // constructs a new VariableExpense object, with a price,date, description, and
    // list of debtors.
    private VariableExpense(double price, LocalDate date,
            String description, List<Debtor> debtors,
            ExpenseCategories category) {
        super(price, date, description, "Variable", category);
        this.debtors = debtors;
    }

    // MODIFIES: this
    // EFFECTS: static factory method to create new VariableExpense object
    public static VariableExpense createVariableExpense(double price,
            LocalDate date, String description, List<Debtor> debtors, ExpenseCategories category) {
        return new VariableExpense(price, date, description, debtors, category);
    }

    public List<Debtor> getDebtors() {
        return debtors;
    }

    // EFFECTS: finds and returns chosen debtor from list of debtors, returns null
    // otherwise.
    public Debtor findDebtor(String debtorName) {
        for (Debtor debtor : debtors) {
            if (debtor.getName().trim().equals(debtorName)) {
                return debtor;
            }
        }
        return null;

    }

    public void removeDebtor(Debtor debtor) {
        debtors.remove(debtor);
        EventLog.getInstance().logEvent(new Event("Debtor removed from expense"));

    }

    @Override
    // EFFECTS: converts VariableExpense object to a JSONObject.
    public JSONObject toJson() {
        JSONObject json = super.toJson();
        json.put("debtors", debtorsToJson());
        return json;
    }

    // EFFECTS: returns debtors in this expense as a JSON array
    private JSONArray debtorsToJson() {
        JSONArray jsonArray = new JSONArray();

        for (Debtor d : debtors) {
            jsonArray.put(d.toJson());
        }
        return jsonArray;
    }
}
