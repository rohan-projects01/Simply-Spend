package persistence;


import java.time.LocalDate;
import java.util.List;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.AbstractExpense;
import model.Debtor;
import model.ExpenseCategories;
import model.VariableExpense;

import static org.junit.jupiter.api.Assertions.*;


// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
@ExcludeFromJacocoGeneratedReport
public class TestJson {
    protected void checkVariableExpense(double price, LocalDate date, String description, List<Debtor> debtors, String type, 
    AbstractExpense asbtractExpense, ExpenseCategories category) {
        assertEquals(price, asbtractExpense.getPrice());
        assertEquals(date, asbtractExpense.getDate());
        assertEquals(description, asbtractExpense.getDescription());
        assertEquals(type, asbtractExpense.getType());
        assertEquals(category, asbtractExpense.getCategory());
        
        if (asbtractExpense instanceof VariableExpense) {
            VariableExpense variableExpense = (VariableExpense) asbtractExpense;
            assertEquals(debtors, variableExpense.getDebtors());
        }
    }

}
