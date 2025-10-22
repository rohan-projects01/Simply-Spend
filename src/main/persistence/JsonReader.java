package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.stream.Stream;

import org.json.JSONObject;

import model.Budget;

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
    // EFFECTS: parses expenses from JSON object and adds them to workroom 
    private void addExpenses(Budget b, JSONObject jsonObject) {

    }

    // MODIFIES: Budget
    // EFFECTS: parses an expense from JSON object and adds it to workroom
    private void addExpense(Budget b, JSONObject jsonObject) {

    }


}
