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
    private Scanner input;
    private Debtor debtorA;
    private Debtor debtorB;
    private List<Debtor> debtors;

    

    @BeforeEach
    void runBefore() {
        String simulatedInput = "10\n01-01-2000\nbread\nben\n1\npranav\n2\nquentin\n3\ndone\n";
        input = new Scanner(simulatedInput);
        debtorA = new Debtor("debtorA", 11.11);
        debtorB = new Debtor("debtorB", 3.1415);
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

    // test in another method: 

    //  try {
    //         testVariableExpense.paidByDebtor(ben);
    //         ben.markAsPaid();
    //     } catch (EmptyDebtorsListException e) {
    //         fail("EmptyDebtors exception was thrown");
    //         e.printStackTrace();
    //     }
    //     assertEquals(2, testVariableExpense.getDebtors().size());
    //     assertEquals(pranav, testVariableExpense.getDebtors().get(0));
    //     assertEquals(quentin, testVariableExpense.getDebtors().get(1));

    //     assertTrue(ben.getPaidStatus());

    @Test
    void testPaidByDebtor() {


    }


    private void addDebtor(Debtor debtor) {
        if (!debtors.contains(debtor)) {
            debtors.add(debtor);
        }
    }

}
