package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestTemplate;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import static org.junit.jupiter.api.Assertions.*;

import org.json.JSONObject;

@ExcludeFromJacocoGeneratedReport
public class TestDebtor {
    private Debtor testDebtor;

    @BeforeEach
    void runBefore() {
        testDebtor = new Debtor("Bob", 15.10);

    }

    @Test
    void testConstructor() {
        assertEquals("Bob", testDebtor.getName());
        assertEquals(15.10, testDebtor.getAmtBorrowed());
    }

    @Test
    void testToJson() {
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("name", "Bob");
        jsonObject.put("amtBorrowed", 15.10);
        
        assertEquals(jsonObject.getString("name"), testDebtor.toJson().getString("name"));
        assertEquals(jsonObject.getDouble("amtBorrowed"), testDebtor.toJson().getDouble("amtBorrowed"));
    } 
}
