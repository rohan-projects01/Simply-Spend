package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class TestDebtor {
    private Debtor testDebtor;

    @BeforeEach
    void runBefore() {
        testDebtor = new Debtor("Bob", 15.10);

    }

    @Test
    void testConstructor() {
        assertEquals("Bob", testDebtor.getName());
        assertEquals(15.10, testDebtor.getAmtBorrowed());
        assertFalse(testDebtor.getPaidStatus());
    }

    @Test
    void testMarkAsPaid() {
        assertFalse(testDebtor.getPaidStatus());
        testDebtor.markAsPaid();
        assertTrue(testDebtor.getPaidStatus());
    }

}
