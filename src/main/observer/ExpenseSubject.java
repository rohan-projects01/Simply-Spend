package observer;

import java.util.ArrayList;
import java.util.List;

import javax.swing.JPanel;

import model.AbstractExpense;

public abstract class ExpenseSubject extends JPanel {
    private List<ExpenseObserver> observers;

    public ExpenseSubject() {
        observers = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: adds observer to list of observers
    public void addObserver(ExpenseObserver o) {
        if (!observers.contains(o)) {
            observers.add(o);
        }
    }

    // MODIFIES: this
    // EFFECTS: removes observer from the list of observers
    public void removeObserver(ExpenseObserver o) {
        observers.remove(o);

    }

    // EFFECTS: notifies all observes to a change in subject state
    public void notifyObservers(AbstractExpense e) {
        for (ExpenseObserver o : observers) {
            o.update(e);
        }

    }

    

}
