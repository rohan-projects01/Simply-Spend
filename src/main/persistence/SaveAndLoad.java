package persistence;

import java.io.FileNotFoundException;
import java.io.IOException;

import model.Users;
import observer.Observer;

public class SaveAndLoad implements Observer {
    private static final String JSON_STORE = "./data/budget.json";
    private static JsonReader jsonReader = new JsonReader(JSON_STORE);
    private static JsonWriter jsonWriter = new JsonWriter(JSON_STORE);
    private static Users users; // writing and reading the same users, would never change

    public SaveAndLoad() {}

    // // MODIFIES; this
    // // EFFECTS: saves budget to file.
    public static void saveUsers() {
        try {
            jsonWriter.open();
            jsonWriter.write(users);
            jsonWriter.close();
            System.out.println("Saved user to " + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write file: " + JSON_STORE);
        }
    }

    // MODIFIES; this
    // EFFECTS: loads budget from file.
    public static void loadUsers() {
        try {
            users = jsonReader.read();
            System.out.println("Loaded users from " + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to read from file: " + JSON_STORE);
        }
    }

    public static Users getUsers() {
        return users;
    }

    @Override
    public void update() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'update'");
    }


}
