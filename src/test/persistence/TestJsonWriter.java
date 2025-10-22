package persistence;

import static org.junit.Assert.fail;

import java.io.IOException;

import org.junit.Test;

import model.Budget;

// Referenced from the JsonSerialization Demo
// https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo
public class TestJsonWriter extends TestJson {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException expected here...");
        } catch (IOException e) {
            // expected
        }
    }

    @Test
    void testWriterEmptyBudget() {
        try {
            Budget b = new Budget(1000.0);
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyBudget.json");
            writer.open();
            writer.write(b);
            writer.close();

            JsonReader = new JsonReader()
            
        } catch (IOException e) {
           fail("IOException should not have been thrown...");
        }

    }

    @Test
    void testWriterGeneralBudget() {}

}
