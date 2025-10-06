package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;



public class TestExpense {
    private Expense testExpense;

    @BeforeEach
    void runBefore(){
        testExpense = new Expense(100.0, LocalDate.now(), "Food");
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
    void testEditExpense(){
        assertEquals(100, testExpense.getPrice());
        assertEquals("Food", testExpense.getDescription());
        assertEquals(LocalDate.now(), testExpense.getDate());
        testExpense.editExpense(200.30, LocalDate.of(01, 01, 2000), "Bread");
         assertEquals(200.30, testExpense.getPrice());
        assertEquals("Bread", testExpense.getDescription());
        assertEquals(LocalDate.of(01, 01, 2000), testExpense.getDate()); 
    }
}