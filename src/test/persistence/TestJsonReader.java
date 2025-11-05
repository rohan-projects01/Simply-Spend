package persistence;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import model.AbstractExpense;
import model.Budget;
import model.Debtor;
import model.User;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
@ExcludeFromJacocoGeneratedReport
public class TestJsonReader extends TestJson {

    @Test
    public void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/noSuchFile.json");
        try {
            User u = reader.read();
            fail("IOException expected...");
        } catch (Exception e) {
            // expected.
        }
    }

    @Test
    public void testReaderEmptyBudget() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyBudget.json");
        try {
            User u = reader.read();
            assertEquals("rohan", u.getUsername());
            assertEquals("budget123!", u.getPassword());
            assertNull(u.getBudget());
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
            User u = reader.read();
            assertEquals(1000, u.getBudget().getTotalBudget());
            assertEquals(25.15, u.getBudget().getTotalSpent());
            assertEquals(974.85, u.getBudget().getRemainingBudget());
            List<AbstractExpense> expenses = u.getBudget().getExpenses();
            assertEquals(2, expenses.size());
            checkVariableExpense(10, LocalDate.of(2000, 01, 01), "bread", list, "Variable", expenses.get(0));
            checkVariableExpense(15.15, LocalDate.of(2025, 10, 22), "candy", new ArrayList<>(), "Variable", expenses.get(1));

        } catch (Exception e) {
            System.out.println(e);
            fail("Couldn't read from file");
        }

    }

}
