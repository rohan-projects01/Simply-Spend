package observer;

import java.util.ArrayList;
import java.util.List;

import model.AbstractExpense;
import ui.cards.ExpensesCard;

public abstract class ExpenseSubject {
    private List<Observer> observers;

    public ExpenseSubject() {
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
    public void notifyObservers(AbstractExpense e) {
        for (Observer o : observers) {
            o.update(e);
        }

    }

    

}
