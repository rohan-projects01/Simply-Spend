package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.AbstractExpense;
import model.Budget;
import model.Debtor;
import model.FixedExpense;
import model.VariableExpense;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Represents a reader that reads Budget from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    } 

    // EFFECTS: reads budget from file and returns it;
    // throws IOException if an error occurs reading data from file
    public Budget read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseBudget(jsonObject);

    }

     // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();

    }

     // EFFECTS: parses budget from JSON object and returns it 
    private Budget parseBudget(JSONObject jsonObject) {
        double totalBudget = jsonObject.getDouble("totalBudget");
        Budget b = new Budget(totalBudget);
        addExpenses(b, jsonObject);
        return b;
    }

    // MODIFIES: Budget
    // EFFECTS: parses expenses from JSON object and adds them to Budget 
    private void addExpenses(Budget b, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("expenses");
        for (Object json : jsonArray) {
            JSONObject nextExpense = (JSONObject) json;
            addExpense(b, nextExpense);
        }

    }

    // MODIFIES: Budget
    // EFFECTS: parses an expense from JSON object and adds it to Budget
    private void addExpense(Budget b, JSONObject jsonObject) {
        String type = jsonObject.getString("type");
        String description = jsonObject.getString("description");
        double price = jsonObject.getDouble("price");
        LocalDate date = LocalDate.parse(jsonObject.getString("date"));

        if (type.equalsIgnoreCase("Variable")) {
            VariableExpense ve = VariableExpense.createVariableExpense(price, date, description, null);
            addDebtors(ve, jsonObject);
            b.addExpense(ve);
        } else {
            FixedExpense fe = FixedExpense.createFixedExpense(price, date, description);
            b.addExpense(fe);
        }
    }

    // MODIFIES: VariableExpense
    // EFFECTS: parses debtors from JSON object and adds it to Expense
    private void addDebtors(VariableExpense ve, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("debtors");

        for (Object json :jsonArray) {
            JSONObject nextDebtor = (JSONObject) json;
            addDebtor(ve, nextDebtor);
        }
    }

    // MODIFIES: VariableExpense
    // EFFECTS: parses a debtor from JSON object and adds it to VariableExpense
    private void addDebtor(VariableExpense ve, JSONObject jsonObject) {
        String name = jsonObject.getString("name");
        double amtBorrowed = jsonObject.getDouble("amtBorrowed");
        boolean paidStatus = jsonObject.getBoolean("paidStatus");

        Debtor debtor = new Debtor(name, amtBorrowed);
        ve.addDebtor(debtor);
    }

}
