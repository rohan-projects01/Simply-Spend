package model;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;

@ExcludeFromJacocoGeneratedReport
public class TestVariableExpense {
    private Debtor ben;
    private Debtor pranav;
    private Debtor quentin;
    private ArrayList<Debtor> list;

    

    @BeforeEach
    void runBefore() {
        ben = new Debtor("ben", 10.00);
        pranav = new Debtor("pranav", 25.05);
        quentin = new Debtor("quentin", 11.11);

        list = new ArrayList<>();
        list.add(ben);
        list.add(pranav);
        list.add(quentin);

    }
 
    @Test
    void testCreateVariableExpense() {
        VariableExpense testVariableExpense = VariableExpense.createVariableExpense(10.00, LocalDate.of(2000, 01, 01),
         "bread", list, ExpenseCategories.GROCERIES);

        assertEquals(10, testVariableExpense.getPrice());
        assertEquals(LocalDate.of(2000, 01, 01), testVariableExpense.getDate());
        assertEquals("bread", testVariableExpense.getDescription());
        assertEquals("Variable", testVariableExpense.getType());

        assertEquals("ben", testVariableExpense.getDebtors().get(0).getName());
        assertEquals(10, testVariableExpense.getDebtors().get(0).getAmtBorrowed());

        assertEquals("pranav", testVariableExpense.getDebtors().get(1).getName());
        assertEquals(25.05, testVariableExpense.getDebtors().get(1).getAmtBorrowed());

        assertEquals("quentin", testVariableExpense.getDebtors().get(2).getName());
        assertEquals(11.11, testVariableExpense.getDebtors().get(2).getAmtBorrowed());
        
        assertEquals(3, testVariableExpense.getDebtors().size());

        assertEquals(ExpenseCategories.GROCERIES, testVariableExpense.getCategory());
    }

    @Test
    void testFindDebtor() {
        VariableExpense testVariableExpense = VariableExpense.createVariableExpense(100.00, LocalDate.now(),
         "bread", list, ExpenseCategories.OTHER);
        assertEquals("ben", testVariableExpense.findDebtor("ben").getName());
        assertNull(testVariableExpense.findDebtor("debtorA"));
    }

    @Test
    void testToJson() {
        VariableExpense ve = VariableExpense.createVariableExpense(100.00, LocalDate.now(),
         "bread", list, ExpenseCategories.GROCERIES);
        JSONObject jsonObject = new JSONObject();
        jsonObject.put("price", 100);
        jsonObject.put("date", LocalDate.now().toString());
        jsonObject.put("description", "bread");
        jsonObject.put("type", "Variable");
        jsonObject.put("debtors", list);
        jsonObject.put("category", ExpenseCategories.GROCERIES.toString());

        assertEquals(jsonObject.getDouble("price"), ve.toJson().getDouble("price"));
        assertEquals(jsonObject.getString("description"), ve.toJson().getString("description"));
        assertEquals(jsonObject.getString("type"), ve.toJson().getString("type"));
        assertEquals(jsonObject.getString("date"), ve.toJson().getString("date"));
        assertEquals(jsonObject.getJSONArray("debtors").toList(), ve.toJson().getJSONArray("debtors").toList());
        assertEquals(jsonObject.get("category"), ve.toJson().get("category"));
    }

}
