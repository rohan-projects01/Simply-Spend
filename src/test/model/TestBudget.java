package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

public class TestBudget {
    private Budget testBudget;
    private Expense A;
    private Expense B;

    @BeforeEach
    void runBefore(){
        testBudget = new Budget(1000);
        A = new Expense(100, LocalDate.now(), "Food");
        B = new Expense(150, LocalDate.of(2020,01,01), "Rent");
    }

    @Test
    void testConstructor(){
        assertEquals(1000, testBudget.getTotalBudget());
        assertEquals(1000, testBudget.getRemainingBudget());
        assertEquals(0, testBudget.getExpenseList().size());
        assertEquals(0, testBudget.getTotalSpent());
    }

    @Test
    void testAddExpense(){
        testBudget.addExpense(A);
        assertEquals(900, testBudget.getRemainingBudget());
        assertEquals(100, testBudget.getTotalSpent());
        assertEquals(1, testBudget.getExpenseList().size());
        assertEquals(A, testBudget.getExpenseList().get(0));
    }

    @Test
    void testAddMultipleExpenses(){
        testBudget.addExpense(A);
        assertEquals(900, testBudget.getRemainingBudget());
        assertEquals(100, testBudget.getTotalSpent());
        assertEquals(1, testBudget.getExpenseList().size());
        assertEquals(A, testBudget.getExpenseList().get(0));

        testBudget.addExpense(B);
        assertEquals(750, testBudget.getRemainingBudget());
        assertEquals(250, testBudget.getTotalSpent());
        assertEquals(2, testBudget.getExpenseList().size());
        assertEquals(A, testBudget.getExpenseList().get(0));
        assertEquals(B, testBudget.getExpenseList().get(1));
    }

    @Test
    void testRemoveExpense(){
        testBudget.addExpense(A);
        assertEquals(900, testBudget.getRemainingBudget());
        assertEquals(100, testBudget.getTotalSpent());
        assertEquals(1, testBudget.getExpenseList().size());
        assertEquals(A, testBudget.getExpenseList().get(0));

        testBudget.removeExpense(A);
        assertEquals(1000, testBudget.getRemainingBudget());
        assertEquals(0, testBudget.getTotalSpent());
        assertEquals(0, testBudget.getExpenseList().size());
    }

    @Test
    void testRemoveMultipleExpenses(){
        testBudget.addExpense(A);
        assertEquals(900, testBudget.getRemainingBudget());
        assertEquals(100, testBudget.getTotalSpent());
        assertEquals(1, testBudget.getExpenseList().size());
        assertEquals(A, testBudget.getExpenseList().get(0));

        testBudget.addExpense(B);
        assertEquals(750, testBudget.getRemainingBudget());
        assertEquals(250, testBudget.getTotalSpent());
        assertEquals(2, testBudget.getExpenseList().size());
        assertEquals(A, testBudget.getExpenseList().get(0));
        assertEquals(B, testBudget.getExpenseList().get(1));

        testBudget.removeExpense(A);
        assertEquals(850, testBudget.getRemainingBudget());
        assertEquals(150, testBudget.getTotalSpent());
        assertEquals(1, testBudget.getExpenseList().size());
        assertEquals(B, testBudget.getExpenseList().get(0));

        testBudget.removeExpense(B);
        assertEquals(1000, testBudget.getRemainingBudget());
        assertEquals(0, testBudget.getTotalSpent());
        assertEquals(0, testBudget.getExpenseList().size());
    }

    @Test
    void testSetBudget(){
        assertEquals(1000, testBudget.getTotalBudget());
        testBudget.setTotalBudget(1500);
        assertEquals(1500, testBudget.getTotalBudget());
    }
}
