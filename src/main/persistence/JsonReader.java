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

import model.Budget;
import model.Debtor;
import model.ExpenseCategories;
import model.User;
import model.Users;
//import model.FixedExpense;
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
    public Users read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseUsers(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }
        return contentBuilder.toString();

    }

    // EFFECTS: parses users from JSON object and returns it
    private Users parseUsers(JSONObject jsonObject) {
        Users users = new Users();

        if (jsonObject.has("users")) {
            JSONArray jsonArray = jsonObject.getJSONArray("users");
            for (Object json : jsonArray) {
                JSONObject nextUser = (JSONObject) json;
                addUser(users, nextUser);
            }
        }
        return users;
    }

    // EFFECTS: parses user from JSON object and returns it
    private void addUser(Users users, JSONObject jsonObject) {
        String username = jsonObject.getString("username");
        String password = jsonObject.getString("password");
        double lowBudgetWarning = jsonObject.getDouble("lowBudgetWarning");
        User u = new User(username, password);
        u.setLowBudgetWarning(lowBudgetWarning);

        if (!jsonObject.isNull("budget")) {
            JSONObject jsonBudget = jsonObject.getJSONObject("budget");
            addBudget(u, jsonBudget);
        }
        users.addUser(u);
    }

    // MODIFIES: user
    // EFFECTS: parses budget from JSON object and it to User.
    private void addBudget(User u, JSONObject jsonObject) {
        double totalBudget = jsonObject.getDouble("totalBudget");
        Budget b = new Budget(totalBudget);
        addExpenses(b, jsonObject);
        u.setBudget(b);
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
       // String type = jsonObject.getString("type");
        String description = jsonObject.getString("description");
        double price = jsonObject.getDouble("price");
        LocalDate date = LocalDate.parse(jsonObject.getString("date"));
        ExpenseCategories category = ExpenseCategories.valueOf(jsonObject.getString("category"));

        JSONArray jsonArray = jsonObject.getJSONArray("debtors");
        List<Debtor> debtors = new ArrayList<>();
        for (Object json : jsonArray) {
            JSONObject jsonDebtor = (JSONObject) json;
            debtors.add(createDebtor(jsonDebtor));
        }
        VariableExpense ve = VariableExpense.createVariableExpense(price, date, description, debtors, category);
        b.addExpense(ve);

    }

    // MODIFIES: Debtor
    // EFFECTS: parses a debtor from JSON object and returns it.
    private Debtor createDebtor(JSONObject jsonDebtor) {
        String name = jsonDebtor.getString("name");
        double amtBorrowed = jsonDebtor.getDouble("amtBorrowed");
        Debtor debtor = new Debtor(name, amtBorrowed);
        return debtor;
    }
}
