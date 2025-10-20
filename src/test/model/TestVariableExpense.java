package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.Scanner;

public class TestVariableExpense {
    private Scanner input;

    

    @BeforeEach
    void runBefore() {
        String simulatedInput = "0\n10\n01-01-2027\n01-01-2000\n\nbread\n\nben\n0\n1\npranav\n2\nquentin\n3\ndone\n";
        input = new Scanner(simulatedInput);
    }
 
    @Test
    void testCreateVariableExpense() {
        VariableExpense testVariableExpense = VariableExpense.createVariableExpense(input);
        assertEquals(10, testVariableExpense.getPrice());
        assertEquals(LocalDate.of(2000, 01, 01), testVariableExpense.getDate());
        assertEquals("bread", testVariableExpense.getDescription());

        assertEquals("ben", testVariableExpense.getDebtors().get(0).getName());
        assertEquals(1, testVariableExpense.getDebtors().get(0).getAmtBorrowed());

        assertEquals("pranav", testVariableExpense.getDebtors().get(1).getName());
        assertEquals(2, testVariableExpense.getDebtors().get(1).getAmtBorrowed());

        assertEquals("quentin", testVariableExpense.getDebtors().get(2).getName());
        assertEquals(3, testVariableExpense.getDebtors().get(2).getAmtBorrowed());
        
        assertEquals(3, testVariableExpense.getDebtors().size());
    }

    @Test
    void testFindDebtor() {
        VariableExpense testVariableExpense = VariableExpense.createVariableExpense(input);
        assertEquals("ben", testVariableExpense.findDebtor("ben").getName());
        assertNull(testVariableExpense.findDebtor("debtorA"));
    }

}
