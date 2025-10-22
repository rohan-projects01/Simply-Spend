package persistence;

import java.io.FileNotFoundException;

import model.Budget;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo 

public class JsonWriter {

    // EFFECTS: constructs writer to write data to destination file. 
    public JsonWriter(String destination) {

    }

    // MODIFIES: this
    // opens writer to write data, throws FileNotFoundException if destination file cannot
    // be opened for writing to. 
    public void open() throws FileNotFoundException {

    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of Budget instance to destination file where we are
    // writing to. 
    public void write(Budget b) {

    }

    // MODIFIES: this
    // EFFECTS: closes writer.
    public void close() {

    }

    // MODIFIES: this
    // EFFECTS: writes string to destination file, to be converted to JSON.
    private void saveToFile(String json) {

    }

}
