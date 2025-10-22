package persistence;

import static org.junit.Assert.fail;

import java.io.IOException;

import org.junit.Test;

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

    }

    @Test
    void testWriterGeneralBudget() {}

}
