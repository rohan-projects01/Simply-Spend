// package ui;

// import java.util.Scanner;


// import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
// import model.AbstractExpense;
// import model.Budget;
// import model.Debtor;
// //import model.FixedExpense;
// import model.VariableExpense;
// import persistence.JsonReader;
// import persistence.JsonWriter;


// import java.io.FileNotFoundException;
// import java.io.IOException;
// import java.time.LocalDate;
// import java.util.List;

// // Budget application, should only handle I/O
// @ExcludeFromJacocoGeneratedReport
// public class BudgetApp {
//     private Scanner input;
//     private Budget budget;
//     private boolean continueRunning;
//     private Double warningAmt;
//     private ExpenseInputHandler expenseInputHandler;
//     private BudgetInputHandler budgetInputHandler;
//     private JsonWriter jsonWriter;
//     private JsonReader jsonReader;
//     private static final String JSON_STORE = "./data/budget.json";


//     // EFFECTS: Runs the application.
//     public BudgetApp() {
//         input = new Scanner(System.in);
//         expenseInputHandler = new ExpenseInputHandler(input);
//         budgetInputHandler = new BudgetInputHandler(input, expenseInputHandler);
//         jsonWriter = new JsonWriter(JSON_STORE);
//         jsonReader = new JsonReader(JSON_STORE);
        
//         runBudgetApp();

//     }

//     // MODIFIES: this
//     // EFFECTS: processes the user's input and lets them set an initial budget.
//     private void runBudgetApp() {
//         System.out.println("Welcome to Simply Spend!");

//         budget = new Budget(budgetInputHandler.getTotalBudget());
//         warningAmt = budgetInputHandler.getWarningAmt();

//         continueRunning = true;

//         while (continueRunning) {
//             showMenu();
//             lowBudgetWarning();
//             String chosenOption = input.next();
//             processOption(chosenOption);
//         }
//     }

//     // EFFECTS: Displays different menu options to the user
//     private void showMenu() {
//         System.out.println("Select option below: ");
//         System.out.println("\tTo log an expense: press l ");
//         System.out.println("\tTo view your expenses: press v ");
//         System.out.println("\tTo view your total budget: press b ");
//         System.out.println("\tTo edit your total budget: press e ");
//         System.out.println("\tTo remove an expense: press r ");
//         System.out.println("\tIf you have been paid by a debtor(s): press p");
//         System.out.println("\tTo save Budget to file: press s");
//         System.out.println("\tTo load Budget from file: press z");
//         System.out.println("\tTo quit: press q \n");
//     }

//     // MODIFIES: this
//     // EFFECTS: processess the users chosen commmand.
//     @SuppressWarnings("methodlength")
//     private void processOption(String chosenOption) {
//         switch (chosenOption) {
//             case "l":
//                 logExpense();
//                 break;
//             case "v":
//                 viewExpenses();
//                 break;
//             case "b":
//                 System.out.println("Your total budget is : $" + budget.getTotalBudget() + "\n");
//                 break;
//             case "e":
//                 editBudget();
//                 break;
//             case "r":
//                 removeExpense();
//                 break;
//             case "p":
//                 paidByDebtor();  
//                 break;
//             case "s":
//                 saveBudget();
//                 break;
//             case "z":
//                 loadBudget();
//                 break;
//             case "q":
//                 continueRunning = false;
//                 break;
//             default:
//                 System.out.println("Invalid option selected, please choose again: ");
//                 break;
//         }
//     }

//     // MODIFIES: this
//     // EFFECTS: logs an expense for the user and adds it to the list of expenses.
//     private void logExpense() {
//         String expenseType = budgetInputHandler.getExpenseType();
//         String name = expenseInputHandler.getExpenseName();
//         double price = expenseInputHandler.getExpensePrice();
//         LocalDate date = expenseInputHandler.getExpenseDate();
        
//         switch (expenseType) {
//             case "d":
//                 List<Debtor> debtors = expenseInputHandler.getExpenseDebtors();
//                 budget.addExpense(VariableExpense.createVariableExpense(price, date, name, debtors));
//                 break;
//             case "f":
//                 // budget.addExpense(FixedExpense.createFixedExpense(price, date, name));
//                 break;
//             default:
//                 System.out.println("Invalid option selected, please choose again: ");
//                 break;
//         }
//         System.out.println("Your expense has been successfully added! ");
//         System.out.println("Your total spend is: $" + budget.getTotalSpent());
//         remainingBudget();
//     }

//     // REQUIRES: newBudget > 0
//     // MODIFIES: this, budget
//     // EFFECTS: changes the users budget to a new budget of their choosing.
//     private void editBudget() {
//         System.out.println("Your current total budget is: " + budget.getTotalBudget());
//         remainingBudget();
//         budget.setTotalBudget(budgetInputHandler.getNewBudget());
//         System.out.println("Your new total budget is: $" + budget.getTotalBudget());
//         remainingBudget();
//     }

//     // EFFECTS: displays the list of expenses to the user.
//     private void viewExpenses() {
//         for (AbstractExpense expense : budget.getExpenses()) {
//             System.out.println("\nName: " + expense.getDescription());
//             System.out.println("Price: $" + expense.getPrice());
//             System.out.println("Date: " + expense.getDate());

//             if (expense instanceof VariableExpense) {
//                 VariableExpense variableExpense = (VariableExpense) expense; 
//                 for (Debtor debtor : variableExpense.getDebtors()) {
//                     System.out.println("Debtor Name: " + debtor.getName());
//                     System.out.println("Amt Borrowed: $" + debtor.getAmtBorrowed() + "\n");
//                 }
//             }

//             // modify further for FixedExpense. 

//         }
//     }

//     // MODIFIES: this
//     // EFFECTS: removes an expense from list of expenses, updates all other relevant
//     private void removeExpense() {
//         budgetInputHandler.removeExpense(budget);
//         remainingBudget();
//     }

//     // MODIFIES: Expense
//     // EFFECTS: removes debtor(s) from the list of debtors of an expense.
//     // update this?
//     private void paidByDebtor() {
//         AbstractExpense chosenExpense = findExpense();

//         if (chosenExpense == null) {
//             System.out.println("The expense you are looking for cannot be found. \n");
//         } else {
//             System.out.println(
//                     "Enter names of the debtor(s) who have paid, press enter after each name: ('done' to finish)");
//             while (true) {
//                 String debtorName = input.nextLine();
//                 if (debtorName.equalsIgnoreCase("done")) {
//                     System.out.println("Debtor(s) removed!");
//                     break;
//                 }
//                 VariableExpense variableExpense = (VariableExpense) chosenExpense; 
//                 Debtor chosenDebtor = variableExpense.findDebtor(debtorName);
//                 variableExpense.getDebtors().remove(chosenDebtor);   
//             }
//         }
//     }

//     // EFFECTS: notifies user when budget left falls below a certain amount.
//     private void lowBudgetWarning() {
//         if (budget.getRemainingBudget() <= warningAmt) {
//             System.out.println("Your budget has fallen below $" + warningAmt);
//             remainingBudget();
//         }
//     }

//     // EFFECTS: gets the remaining budget left, and checks if user is over budget or
//     // not.
//     private void remainingBudget() {
//         if (budget.getRemainingBudget() < 0) {
//             System.out.println("You have gone over budget by: $" + -budget.getRemainingBudget() + "\n");
//         } else {
//             System.out.println("Your remaining budget is: $" + budget.getRemainingBudget() + "\n");
//         }

//     }

//     // EFFECTS: finds an expense from the list of expenses.
//     private AbstractExpense findExpense() {
//         viewExpenses();
//         return budgetInputHandler.findExpense(budget);
//     }

//     // MODIFIES; this
//     // EFFECTS: saves budget to file.
//     private void saveBudget() {
//         try {
//             jsonWriter.open();
//             jsonWriter.write(budget);
//             jsonWriter.close();
//             System.out.println("Saved Budget to " + JSON_STORE);
//         } catch (FileNotFoundException e) {
//             System.out.println("Unable to write file: " + JSON_STORE);
//         }
//     }

//     // MODIFIES; this
//     // EFFECTS: loads budget from file.
//     private void loadBudget() {
//         try {
//             budget = jsonReader.read();
//             System.out.println("Loaded budget from " + JSON_STORE);
//         } catch (IOException e) {
//             System.out.println("Unable to read from file: " + JSON_STORE);
//         }
//     }

// }
