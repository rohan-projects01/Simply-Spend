package model;
import static org.junit.jupiter.api.Assertions.*;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestUser {
    private User testUser;

    @BeforeEach
    void runBefore() {
        testUser = new User("Rohan", "Budget123!");
    }

    @Test
    void testConstructor() {
        assertEquals("Rohan", testUser.getUsername());
        assertEquals("Budget123!", testUser.getPassword());
        assertNull(testUser.getBudget());
    }

    @Test
    void testSetBudgetForUser() {
        testUser.setBudget(new Budget(1000.0));
        assertEquals(1000.0, testUser.getBudget().getTotalBudget());
        assertEquals(1000.0, testUser.getBudget().getRemainingBudget());
        assertEquals(0.0, testUser.getBudget().getTotalSpent());
    }

    @Test
    void testToJson() {
        Budget budget = new Budget(1250.0);
        testUser.setBudget(budget);
        JSONObject json = new JSONObject();
        json.put("username", "Rohan");
        json.put("password", "Budget123!");
        json.put("budget", budget);

        assertEquals(json.getString("username"), testUser.toJson().getString("username"));
        assertEquals(json.getString("password"), testUser.toJson().getString("password"));
        assertEquals(json.get("budget"), testUser.toJson().get("budget"));
    }
    
}
