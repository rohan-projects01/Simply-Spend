package model;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestBudget {
    private Budget testBudget;
    private VariableExpense A;
    private VariableExpense B;
    private Scanner input1;
    private Scanner input2;
    private VariableExpense testVariableExpense1;
    private VariableExpense testVariableExpense2;

    @BeforeEach
    void runBefore(){
        testBudget = new Budget(1000.0);

        String simulatedInput1 = "0\n100\n01-01-2027\n01-01-2000\n\nbread\n\nben\n0\n1\npranav\n2\nquentin\n3\ndone\n";
        input1 = new Scanner(simulatedInput1);
        testVariableExpense1 = VariableExpense.createVariableExpense(input1);

        String simulatedInput2 = "150\n01-02-2023\nfish\ndog\n5\npug\n11.1\ndone\n";
        input2 = new Scanner(simulatedInput2);
        testVariableExpense2 = VariableExpense.createVariableExpense(input2);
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
        testBudget.addExpense(testVariableExpense1);
        assertEquals(900, testBudget.getRemainingBudget());
        assertEquals(100, testBudget.getTotalSpent());
        assertEquals(1, testBudget.getExpenseList().size());
        assertEquals(testVariableExpense1, testBudget.getExpenseList().get(0));
        assertEquals("ben", testVariableExpense1.getDebtors().get(0).getName());
        assertEquals(1, testVariableExpense1.getDebtors().get(0).getAmtBorrowed());
        assertEquals("pranav", testVariableExpense1.getDebtors().get(1).getName());
        assertEquals(2, testVariableExpense1.getDebtors().get(1).getAmtBorrowed());
        assertEquals("quentin", testVariableExpense1.getDebtors().get(2).getName());
        assertEquals(3, testVariableExpense1.getDebtors().get(2).getAmtBorrowed());
        assertEquals(3, testVariableExpense1.getDebtors().size());
    }

    @Test
    void testAddMultipleExpenses(){
        testAddExpense();

        testBudget.addExpense(testVariableExpense2);
        assertEquals(750, testBudget.getRemainingBudget());
        assertEquals(250, testBudget.getTotalSpent());
        assertEquals(2, testBudget.getExpenseList().size());
        assertEquals(testVariableExpense1, testBudget.getExpenseList().get(0));
        assertEquals(testVariableExpense2, testBudget.getExpenseList().get(1));
    }

    @Test
    void testRemoveExpense(){
        testAddExpense();

        testBudget.removeExpense(testVariableExpense1);
        assertEquals(1000, testBudget.getRemainingBudget());
        assertEquals(0, testBudget.getTotalSpent());
    }

    @Test
    void testRemoveMultipleExpenses(){
        testAddMultipleExpenses();

        testBudget.removeExpense(testVariableExpense1);
        assertEquals(850, testBudget.getRemainingBudget());
        assertEquals(150, testBudget.getTotalSpent());

        testBudget.removeExpense(testVariableExpense2);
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
