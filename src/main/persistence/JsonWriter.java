package persistence;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;

import org.json.JSONObject;

import model.Budget;
import model.User;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo 

public class JsonWriter {
    private String destination;
    private PrintWriter writer;
    private static final int TAB = 4;

    // EFFECTS: constructs writer to write data to destination file. 
    public JsonWriter(String destination) {
        this.destination = destination;

    }

    // MODIFIES: this
    // opens writer to write data, throws FileNotFoundException if destination file cannot
    // be opened for writing to. 
    public void open() throws FileNotFoundException {
        writer = new PrintWriter(new File(destination));

    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of Budget instance to destination file where we are
    // writing to. 
    public void write(User u) {
        JSONObject json = u.toJson();
        saveToFile(json.toString(TAB));

    }

    // MODIFIES: this
    // EFFECTS: closes writer.
    public void close() {
        writer.close();

    }

    // MODIFIES: this
    // EFFECTS: writes string to destination file, to be converted to JSON.
    private void saveToFile(String json) {
        writer.print(json);

    }

}
