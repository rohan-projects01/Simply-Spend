package observer;

import java.util.ArrayList;
import java.util.List;

public abstract class Subject {
    private List<Observer> observers;

    public Subject() {
        observers = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds observer to list of observers
    public void addObserver(Observer o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes observer from the list of observers
    public void removeObserver(Observer o) {
        observers.remove(o);

    }

    // EFFECTS: notifies all observes to a change in subject state
    public void notifyObservers() {
        for (Observer o : observers) {
            o.update();
        }

    }

    

}
