package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exceptions.EmptyDebtorsListException;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;


public class TestExpense {
    private Expense testExpense;
    private Debtor ben;
    private Debtor pranav;
    private Debtor quentin;

    @BeforeEach
    void runBefore() {
        testExpense = new Expense(100.0, LocalDate.now(), "Food");
        ben = new Debtor("Ben", 10.00);
        pranav = new Debtor("pranav", 25.05);
        quentin = new Debtor("quentin", 11.11);
    }

    @Test
    void testConstructor(){
        assertEquals(100, testExpense.getPrice());
        assertEquals(LocalDate.now(), testExpense.getDate());
        assertEquals("Food", testExpense.getDescription());
        assertEquals(new ArrayList<>(), testExpense.getDebtors());
    }

    @Test
    void testSetPrice(){
        assertEquals(100, testExpense.getPrice());
        testExpense.setPrice(300);
        assertEquals(300, testExpense.getPrice());
    }

    @Test 
    void testSetDate(){
        assertEquals(LocalDate.now(), testExpense.getDate());
        testExpense.setDate(LocalDate.of(2025, 01, 01));
        assertEquals(LocalDate.of(2025,01,01), testExpense.getDate());
    }

    @Test
    void testSetDescription(){
        assertEquals("Food", testExpense.getDescription());
        testExpense.setDescription("Rent");
        assertEquals("Rent", testExpense.getDescription());

    }

    @Test
    void testPaidByDebtor() {
        testExpense.addDebtor(ben);
        assertEquals(1, testExpense.getDebtors().size());
        testExpense.addDebtor(pranav);
        assertEquals(2, testExpense.getDebtors().size());
        testExpense.addDebtor(quentin);
        assertEquals(3, testExpense.getDebtors().size());
        assertEquals(ben, testExpense.getDebtors().get(0));
        assertEquals(pranav, testExpense.getDebtors().get(1));
        assertEquals(quentin, testExpense.getDebtors().get(2));
        try {
            testExpense.paidByDebtor(ben);
            ben.markAsPaid();
        } catch (EmptyDebtorsListException e) {
            fail("EmptyDebtors exception was thrown");
            e.printStackTrace();
        }
        assertEquals(2, testExpense.getDebtors().size());
        assertEquals(pranav, testExpense.getDebtors().get(0));
        assertEquals(quentin, testExpense.getDebtors().get(1));

        assertTrue(ben.getPaidStatus());
    }


}