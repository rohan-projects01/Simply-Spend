package model;

import static org.junit.Assert.assertEquals;

import java.time.LocalDate;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;

public class TestExpense {
    private Expense testExpense;

    @BeforeEach
    void runBefore(){
        testExpense = new Expense(100, LocalDate.now(), "Food");
    }

    @Test
    public void testConstructor(){
        assertEquals(100, testExpense.getPrice());
        assertEquals(LocalDate.now(), testExpense.getDate());
        assertEquals("Food", testExpense.getCategory());
    }

    @Test
    public void testSetPrice(){
        assertEquals(100, testExpense.getPrice());
        testExpense.setPrice(300);
        assertEquals(300, testExpense.getPrice());
    }

    @Test 
    public void testSetDate(){
        assertEquals(LocalDate.now(), testExpense.getDate());
        testExpense.setDate(LocalDate.of(2025, 01, 01));
        assertEquals(LocalDate.of(2025,01,01), testExpense.getDate());
    }

    @Test
    public void testSetCategory(){
        assertEquals("Food", testExpense.getCategory());
        testExpense.setCategory("Rent");
        assertEquals("Rent", testExpense.getCategory());

    }

    
}