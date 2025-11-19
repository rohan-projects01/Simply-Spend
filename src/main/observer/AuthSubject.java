package observer;

import java.util.ArrayList;
import java.util.List;


public abstract class AuthSubject {
    private List<AuthObserver> observers;

    public AuthSubject() {
        observers = new ArrayList<>();
    }

     // MODIFIES: this
    // EFFECTS: adds observer to list of observers
    public void addObserver(AuthObserver o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes observer from the list of observers
    public void removeObserver(AuthObserver o) {
        observers.remove(o);

    }

    // EFFECTS: notifies all observes to a change in subject state
    public void notifyObservers() {
        for (AuthObserver o : observers) {
            o.update();
        }

    }

}
