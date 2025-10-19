package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exceptions.EmptyDebtorsListException;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;

public class TestVariableExpense {
    private Debtor ben;
    private Debtor pranav;
    private Debtor quentin;
    

    @BeforeEach
    void runBefore() {
        ben = new Debtor("Ben", 10.00);
        pranav = new Debtor("pranav", 25.05);
        quentin = new Debtor("quentin", 11.11);
    }
 
    @Test
    void testCreateVariableExpense() {
        VariableExpense testVariableExpense = VariableExpense.createVariableExpense(10, LocalDate.now(), "bread");
        assertEquals(10, testVariableExpense.getPrice());
        assertEquals(LocalDate.now(), testVariableExpense.getDate());
        assertEquals("bread", testVariableExpense.getDescription());
        assertEquals(new ArrayList<>(), testVariableExpense.getDebtors()); 

        testVariableExpense.addDebtor(ben);
        assertEquals(1, testVariableExpense.getDebtors().size());
        testVariableExpense.addDebtor(pranav);
        assertEquals(2, testVariableExpense.getDebtors().size());
        testVariableExpense.addDebtor(quentin);

        assertEquals(3, testVariableExpense.getDebtors().size());
        assertEquals(ben, testVariableExpense.getDebtors().get(0));
        assertEquals(pranav, testVariableExpense.getDebtors().get(1));
        assertEquals(quentin, testVariableExpense.getDebtors().get(2));
        
        try {
            testVariableExpense.paidByDebtor(ben);
            ben.markAsPaid();
        } catch (EmptyDebtorsListException e) {
            fail("EmptyDebtors exception was thrown");
            e.printStackTrace();
        }
        assertEquals(2, testVariableExpense.getDebtors().size());
        assertEquals(pranav, testVariableExpense.getDebtors().get(0));
        assertEquals(quentin, testVariableExpense.getDebtors().get(1));

        assertTrue(ben.getPaidStatus());
    }

}
