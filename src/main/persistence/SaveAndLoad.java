package persistence;

import java.io.FileNotFoundException;
import java.io.IOException;

import model.Users;
import observer.Observer;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class SaveAndLoad implements Observer {
    private final String jsonStore = "./data/budget.json";
    private JsonReader jsonReader = new JsonReader(jsonStore);
    private JsonWriter jsonWriter = new JsonWriter(jsonStore);
    private Users users;
    private static SaveAndLoad singleton;


    // EFFECTS: creates a new instance of SaveAndLoad
    private SaveAndLoad() {
        
    }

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
            System.out.println("Saved users to " + jsonStore);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write file: " + jsonStore);
        }
    }

    // MODIFIES; this
    // EFFECTS: loads budget from file.
    public void loadUsers() {
        try {
            users = jsonReader.read();
            System.out.println("Loaded users from: " + jsonStore);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + jsonStore);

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
