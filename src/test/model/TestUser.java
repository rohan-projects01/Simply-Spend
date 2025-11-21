package model;
import static org.junit.jupiter.api.Assertions.*;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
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
        assertEquals(0, testUser.getLowBudgetWarning());
    }

    @Test
    void testSetBudgetForUser() {
        testUser.setBudget(new Budget(1000.0));
        assertEquals(1000.0, testUser.getBudget().getTotalBudget());
        assertEquals(1000.0, testUser.getBudget().getRemainingBudget());
        assertEquals(0.0, testUser.getBudget().getTotalSpent());
    }

    @Test
    void testSetWarningAmt() {
        testUser.setLowBudgetWarning(50);
        assertEquals(50, testUser.getLowBudgetWarning());
    }

    @Test
    void testToJson() {
        Budget budget = new Budget(1250.0);
        testUser.setBudget(budget);
        testUser.setLowBudgetWarning(25);
        JSONObject json = testUser.toJson();

        assertEquals("Rohan", json.getString("username"));
        assertEquals("Budget123!", json.getString("password"));
        assertEquals(25, json.getDouble("lowBudgetWarning"));
        assertFalse(json.isNull("budget"));

        JSONObject b = json.getJSONObject("budget");
        assertEquals(1250.0, b.get("totalBudget"));
        assertEquals(1250.0, b.get("remainingBudget"));
        assertEquals(0.0, b.get("totalSpent"));
    }
    
}
