package persistence;

import java.io.FileNotFoundException;
import java.io.IOException;

import model.Users;
import observer.Observer;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class SaveAndLoad implements Observer {
    private final String JSON_STORE = "./data/budget.json";
    private JsonReader jsonReader = new JsonReader(JSON_STORE);
    private JsonWriter jsonWriter = new JsonWriter(JSON_STORE);
    private Users users;
    private static SaveAndLoad singleton;


    // EFFECTS: creates a new instance of SaveAndLoad
    private SaveAndLoad() {}

    // EFFECTS: returns the single instance of SaveAndLoad.
    public static SaveAndLoad getInstance() {
        if (singleton == null) {
            singleton = new SaveAndLoad();
        }
        return singleton;
    }

    // MODIFIES; this
    // EFFECTS: saves budget to file.
    private void saveUsers() {
        try {
            jsonWriter.open();
            jsonWriter.write(users);
            jsonWriter.close();
            System.out.println("Saved users to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write file: " + JSON_STORE);
        }
    }

    // MODIFIES; this
    // EFFECTS: loads budget from file.
    public void loadUsers() {
        try {
            users = jsonReader.read();
            System.out.println("Loaded users from: " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);

        }
    }

    // EFFECTS: returns users
    public Users getUsers() {
        return users;
    }

    @Override
    public void update() {
        saveUsers();
        System.out.println("Updated JSON!");
    }


}
