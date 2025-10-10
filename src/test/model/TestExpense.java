package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exceptions.EmptyDebtorsListException;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;



public class TestExpense {
    private Expense testExpense;
    private List<String> testDebtors;

    @BeforeEach
    void runBefore(){
        testDebtors = new ArrayList<>();
        testDebtors.add("Ben");
        testDebtors.add("pranav");
        testDebtors.add("quentin");
        testExpense = new Expense(100.0, LocalDate.now(), "Food", testDebtors);
    }

    @Test
    void testConstructor(){
        assertEquals(100, testExpense.getPrice());
        assertEquals(LocalDate.now(), testExpense.getDate());
        assertEquals("Food", testExpense.getDescription());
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
        assertEquals(3, testExpense.getDebtors().size());
        assertEquals("Ben", testDebtors.get(0));
        assertEquals("pranav", testDebtors.get(1));
        assertEquals("quentin", testDebtors.get(2));
        try {
            testExpense.paidByDebtor("Ben");
        } catch (EmptyDebtorsListException e) {
            fail("EmptyDebtors exception was thrown");
            e.printStackTrace();
        }
        assertEquals(2, testExpense.getDebtors().size());
        assertEquals("pranav", testDebtors.get(0));
        assertEquals("quentin", testDebtors.get(1));
    }


}