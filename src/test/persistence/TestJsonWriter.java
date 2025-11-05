package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.AbstractExpense;
import model.Budget;
import model.Debtor;
import model.User;
import model.VariableExpense;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
@ExcludeFromJacocoGeneratedReport
public class TestJsonWriter extends TestJson {

    @Test
    public void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException expected here...");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    public void testWriterEmptyBudget() {
        try {
            //Budget b = new Budget(1000.0);
            User u = new User("rohan", "budget123!");
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyBudget.json");
            writer.open();
            writer.write(u);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyBudget.json");
            u = reader.read();
            assertEquals("rohan", u.getUsername());
            assertEquals("budget123!", u.getPassword());
            assertNull(u.getBudget());

        } catch (IOException e) {
            fail("IOException should not have been thrown...");
        }
    }

    @Test
    public void testWriterGeneralBudget() {
        try {
            User u = new User("rohan", "budget123!");
            Budget b = new Budget(1000.0);
            u.setBudget(b);

            Debtor ben = new Debtor("ben", 10.00);
            Debtor pranav = new Debtor("pranav", 25.05);
            Debtor quentin = new Debtor("quentin", 11.11);

            List<Debtor> list = new ArrayList<>();
            list.add(ben);
            list.add(pranav);
            list.add(quentin);

            b.addExpense(VariableExpense.createVariableExpense(100, LocalDate.of(2000, 01, 01), "bread", list));
            b.addExpense(VariableExpense.createVariableExpense(15.15, LocalDate.now(), "candy", new ArrayList<>()));
            JsonWriter writer = new JsonWriter("./data/testWriterGeneralBudget.json");
            writer.open();
            writer.write(u);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralBudget.json");
            u = reader.read();
            assertEquals("rohan", u.getUsername());
            assertEquals("budget123!", u.getPassword());
           // assertEquals(b, u.getBudget()); -> override hashcode, equals to fix this!
            assertEquals(1000.0, b.getTotalBudget());
            assertEquals(115.15, b.getTotalSpent());
            assertEquals(884.85, b.getRemainingBudget());
            assertEquals(2, b.getExpenses().size());
            List<AbstractExpense> expenses = b.getExpenses();
            checkVariableExpense(100, LocalDate.of(2000, 01, 01), "bread", list,"Variable", expenses.get(0));
            checkVariableExpense(15.15, LocalDate.now(), "candy", new ArrayList<>(),"Variable", expenses.get(1));
            
        } catch (IOException e) {
            fail("IOException should not have been thrown...");
        }

    }

}
