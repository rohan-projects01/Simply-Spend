package persistence;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.AbstractExpense;
import model.Debtor;
import model.ExpenseCategories;
import model.Users;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
@ExcludeFromJacocoGeneratedReport
public class TestJsonReader extends TestJson {

    @SuppressWarnings("unused")
    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            Users users = reader.read();
            fail("IOException expected..." );
        } catch (Exception e) {
            // expected.
        }
    }

    @Test
    public void testReaderEmptyBudget() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyBudget.json");
        try {
            Users users = reader.read();
            assertEquals("rohan", users.getUsers().get(0).getUsername());
            assertEquals("budget123!", users.getUsers().get(0).getPassword());
            assertNull(users.getUsers().get(0).getBudget());
        } catch (Exception e) {
            fail("Couldn't read from file");
        }
    }

    @Test
    public void testReaderGeneralBudget() {
        
        JsonReader reader = new JsonReader("./data/testReaderGeneralBudget.json");
        Debtor ben = new Debtor("ben", 10.00);
        Debtor pranav = new Debtor("pranav", 25.05);
        Debtor quentin = new Debtor("quentin", 11.11);

        List<Debtor> list = new ArrayList<>();
        list.add(ben);
        list.add(pranav);
        list.add(quentin);
        
        try {
            Users users = reader.read();
            assertEquals(1000, users.getUsers().get(0).getBudget().getTotalBudget());
            assertEquals(25.15, users.getUsers().get(0).getBudget().getTotalSpent());
            assertEquals(974.85, users.getUsers().get(0).getBudget().getRemainingBudget());
            List<AbstractExpense> expenses = users.getUsers().get(0).getBudget().getExpenses();
            assertEquals(2, expenses.size());
            checkVariableExpense(10, LocalDate.of(2000, 01, 01), "bread", list, "Variable", expenses.get(0), ExpenseCategories.GROCERIES);
            checkVariableExpense(15.15, LocalDate.of(2025, 10, 22), "candy", new ArrayList<>(), "Variable", expenses.get(1), ExpenseCategories.OTHER);

        } catch (Exception e) {
            System.out.println(e);
            fail("Couldn't read from file");
        }

    }

}
