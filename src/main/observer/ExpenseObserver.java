package observer;

import model.AbstractExpense;

public interface ExpenseObserver {
    void update(AbstractExpense e);

}
