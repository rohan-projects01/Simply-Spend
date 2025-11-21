package model;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@ExcludeFromJacocoGeneratedReport
public class TestBudget {
    private Budget testBudget;
    private VariableExpense A;
    private VariableExpense B;
    private Debtor ben;
    private Debtor pranav;
    private Debtor quentin;
    private List<Debtor> list;

    @BeforeEach
    void runBefore(){
        testBudget = new Budget(1000.0);

        ben = new Debtor("Ben", 10.00);
        pranav = new Debtor("pranav", 25.05);
        quentin = new Debtor("quentin", 11.11);

        list = new ArrayList<>();
        list.add(ben);
        list.add(pranav);
        list.add(quentin);

        A = VariableExpense.createVariableExpense(100.00, LocalDate.now(), "bread", list,
         ExpenseCategories.GROCERIES);
        B = VariableExpense.createVariableExpense(150.00, LocalDate.of(2020, 01, 01), 
        "fish",  list, ExpenseCategories.OTHER);
    }

    @Test
    void testConstructor(){
        assertEquals(1000, testBudget.getTotalBudget());
        assertEquals(1000, testBudget.getRemainingBudget());
        assertEquals(0, testBudget.getExpenses().size());
        assertEquals(0, testBudget.getTotalSpent());
    }

    @Test
    void testAddExpense(){
        testBudget.addExpense(A);
        assertEquals(900, testBudget.getRemainingBudget());
        assertEquals(100, testBudget.getTotalSpent());
        assertEquals(1, testBudget.getExpenses().size());
        assertEquals(A, testBudget.getExpenses().get(0));
        assertEquals("Ben", A.getDebtors().get(0).getName());
        assertEquals(10.0, A.getDebtors().get(0).getAmtBorrowed());
        assertEquals("pranav", A.getDebtors().get(1).getName());
        assertEquals(25.05, A.getDebtors().get(1).getAmtBorrowed());
        assertEquals("quentin", A.getDebtors().get(2).getName());
        assertEquals(11.11, A.getDebtors().get(2).getAmtBorrowed());
        assertEquals(3, A.getDebtors().size());
    }

    @Test
    void testAddMultipleExpenses(){
        testAddExpense();

        testBudget.addExpense(B);
        assertEquals(750, testBudget.getRemainingBudget());
        assertEquals(250, testBudget.getTotalSpent());
        assertEquals(2, testBudget.getExpenses().size());
        assertEquals(A, testBudget.getExpenses().get(0));
        assertEquals(B, testBudget.getExpenses().get(1));
    }

    @Test
    void testRemoveExpense(){
        testAddExpense();

        testBudget.removeExpense(A);
        assertEquals(1000, testBudget.getRemainingBudget());
        assertEquals(0, testBudget.getTotalSpent());
    }

    @Test
    void testRemoveMultipleExpenses(){
        testAddMultipleExpenses();

        testBudget.removeExpense(A);
        assertEquals(850, testBudget.getRemainingBudget());
        assertEquals(150, testBudget.getTotalSpent());

        testBudget.removeExpense(B);
        assertEquals(1000, testBudget.getRemainingBudget());
        assertEquals(0, testBudget.getTotalSpent());
    }

    @Test
    void testSetBudget(){
        assertEquals(1000, testBudget.getTotalBudget());
        testBudget.setTotalBudget(1500.0);
        assertEquals(1500, testBudget.getTotalBudget());
    }

    @Test
    void testFindExpense() {
        testBudget.addExpense(A);
        testBudget.addExpense(B);

        assertEquals(100, testBudget.getExpenses().get(0).getPrice());
        assertEquals(LocalDate.now(), testBudget.getExpenses().get(0).getDate());
        assertEquals("bread", testBudget.getExpenses().get(0).getDescription());

        assertEquals(A, testBudget.findExpense(100, LocalDate.now(), "bread"));
        assertNull(testBudget.findExpense(15.14, LocalDate.of(2005, 03, 17), "candy"));
        assertNull(testBudget.findExpense(50,LocalDate.of(2004, 01, 01) , "bread"));
        assertNull(testBudget.findExpense(100,LocalDate.of(2004, 01, 01) , "bread"));

    }

    @Test
    void testToJson() {
        List<AbstractExpense> expenses = new ArrayList<>();
        expenses.add(A);
        expenses.add(B);
        testBudget.addExpense(A);
        testBudget.addExpense(B);

        JSONObject jsonObject = new JSONObject();
        jsonObject.put("totalBudget", 1000);
        jsonObject.put("totalSpent", 250);
        jsonObject.put("remainingBudget", 750);
        jsonObject.put("expenses", expenses);

        assertEquals(jsonObject.getDouble("totalBudget"), testBudget.toJson().getDouble("totalBudget"));
        assertEquals(jsonObject.getDouble("totalSpent"), testBudget.toJson().getDouble("totalSpent"));
        assertEquals(jsonObject.getDouble("remainingBudget"), testBudget.toJson().getDouble("remainingBudget"));
       // assertEquals(jsonObject.getJSONArray("expenses").toList(), testBudget.toJson().getJSONArray("expenses").toList());
       // override hash code equals...
    }

    @Test
    void testAddObserver() {

    }

    @Test
    void testRemoveObserver() {

    }

    @Test
    void testNotifyObservers() {

    }
}
