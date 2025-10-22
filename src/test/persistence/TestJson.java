package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.time.LocalDate;
import java.util.List;

import model.Debtor;
import model.VariableExpense;

public class TestJson {
    protected void checkVariableExpense(double price, LocalDate date, String description, List<Debtor> debtors, VariableExpense variableExpense) {
        assertEquals(price, variableExpense.getPrice());
        assertEquals(date, variableExpense.getDate());
        assertEquals(description, variableExpense.getDescription());
        assertEquals(debtors, variableExpense.getDebtors());
    }

}
