package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.exceptions.EmptyDebtorsListException;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestVariableExpense {
    private Debtor ben;
    private Debtor pranav;
    private Debtor quentin;
    private Scanner input;
    private List<Debtor> debtors;

    

    @BeforeEach
    void runBefore() {
        ben = new Debtor("Ben", 1);
        pranav = new Debtor("pranav", 2);
        quentin = new Debtor("quentin", 3);
        String simulatedInput = "10\n01-01-2000\nbread\nben\n1\npranav\n2\nquentin\n3\n";
        input = new Scanner(simulatedInput);
        debtors = new ArrayList<>();
        debtors.add(ben);
        debtors.add(pranav);
        debtors.add(quentin);
        
    }
 
    @Test
    void testCreateVariableExpense() {
        VariableExpense testVariableExpense = VariableExpense.createVariableExpense(input);
        assertEquals(10, testVariableExpense.getPrice());
        assertEquals(LocalDate.of(2000, 01, 01), testVariableExpense.getDate());
        assertEquals("bread", testVariableExpense.getDescription());
        assertEquals(debtors, testVariableExpense.getDebtors()); 

        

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
