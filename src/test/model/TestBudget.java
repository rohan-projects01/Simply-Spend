package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class TestBudget {
    private Budget testBudget;
    private Expense A;
    private Expense B;
    private Debtor ben;
    private Debtor pranav;
    private Debtor quentin;
    private List<Debtor> list;

    @BeforeEach
    void runBefore(){
        testBudget = new Budget(1000.0);
        A = new Expense(100.0, LocalDate.now(), "Food");
        B = new Expense(150.0, LocalDate.of(2020,01,01), "Rent");
        ben = new Debtor("Ben", 10.00);
        pranav = new Debtor("pranav", 25.05);
        quentin = new Debtor("quentin", 11.11);
        A.addDebtor(ben);
        A.addDebtor(pranav);
        A.addDebtor(quentin);

        list = new ArrayList<>();
        list.add(ben);
        list.add(pranav);
        list.add(quentin);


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
        assertEquals(list, A.getDebtors());
    }

    @Test
    void testAddMultipleExpenses(){
        testBudget.addExpense(A);
        assertEquals(900, testBudget.getRemainingBudget());
        assertEquals(100, testBudget.getTotalSpent());
        assertEquals(1, testBudget.getExpenseList().size());
        assertEquals(A, testBudget.getExpenseList().get(0));
        assertEquals(list, A.getDebtors());

        testBudget.addExpense(B);
        assertEquals(750, testBudget.getRemainingBudget());
        assertEquals(250, testBudget.getTotalSpent());
        assertEquals(2, testBudget.getExpenseList().size());
        assertEquals(A, testBudget.getExpenseList().get(0));
        assertEquals(B, testBudget.getExpenseList().get(1));
        assertEquals(new ArrayList<>(), B.getDebtors());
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
}
