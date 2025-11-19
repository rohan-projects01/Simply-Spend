package observer;

import model.AbstractExpense;

public interface Observer {
    void update(AbstractExpense e);
    void update();

}
