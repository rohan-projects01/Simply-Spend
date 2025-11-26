# SimplySpend



## *A personalised budgeting tool to track and manage your expenses*. 


SimplySpend will be a platform for users to organize their finances. The application will allow users to enter expenses as they make purchases which will be saved, categorised and deducted from their overall budget. This information will be used to provide an insight into the user's spending behaviour with the goal of encouraging responsible spending practices. 

Anyone who has any expenses of any kind can use SimplySpend to keep track of and better manage their budgets. This project is of interest to me since I live off-campus and must now purchase my own groceries, household items etc. As such, I need a way to keep track of my expenses to ensure I am staying within my budget.



**User Stories**:

Phase 1 - User stories

- As a user, I want to be able to add multiple expense, with price, date, and description to my budget.  

- As a user, I want to be able to view the list of my expenses, along with their date of purchase, amount in dollars($), and its description. 

- As a user, I want to be able to see an overview of the total amount spent across all expenses. 

- As a user, I want to be able to set an overall budget.

- As a user, I want to be able to see my remaining budget after I add a new expense. 

- As a user, I want to be able to set a low budget warning with an amount of my choice. 

- As a user, I want to be notified when I have gone over budget.

- As a user, I want to be able to spit an expense with other payees, and mark the expense as having been paid back.


Phase 2 - User stories

- As a user, I want to be able to add a debtor, someone whose expense i paid for, with their name, and exactly how much money they borrowed from me. 

- As a user, I want to be able to save my budget file. 

- As a user, I want to be able to reload my budget file and continue adding expenses. 


Phase 3 - User stories

- As a user, I want to be able to view my list of expenses as a table.

- As a user, I want to be able to create an account and use it to login to the budgeting application.

- As a user, I want to be able to view a filtered list of expenses based on their category

## Instructions for End User

- You can view the panel that displays the Xs that have already been added to the Y by pressing the home button or by logging in to the app.

- You can generate the first required action related to the user story "adding multiple Xs to a Y" by pressing the Expenses button, filling out the expense details in the form presented, and clicking the log expense button.

- You can generate the second required action related to the user story "adding multiple Xs to a Y" by clicking the Home button, selecting the remove expense button, filling out the form presented and clicking the remove expense button.

- You can locate my visual component by pressing the home button (look at the table, that is the visual component).

- You can save the state of my application by pressing the save button (although it does autosave so this isnt necessary).

- You can load the state of my application by simply logging in to the application. You do not need to do anything to reload the application for new data that has been added, this is done automatically. 
  

Phase 4: Task 2

Event log cleared.    
User authenticated   
Expense added to budget   
Expense removed from budget   
Debtor removed from expense   
Expense added to budget   


Phase 4: Task 3

To improve the design presented in my UML class diagram I could do each of the following:

- When the user currently logs in or signs up, a direct association to the BudgetAppUI class is needed, which then changes the card in the card layout upon authentication. To improve this design, I could apply the observer pattern here, making BudgetAppUI an observer and both LoginCard and SignupCard subjects. Then, I could call notifyObservers() when a user is authenticated and logs in which would call BudgetAppUI's update() and automaticallly make the required changes. This would remove the need to have an assocation between BudgetAppUI and both LoginCard and SignupCard. 

- In the current design, the Users object is passed directly to BudgetAppUI who passes it to the Account superclass to perform login or signup operations. Instead, I could pass the Users object directly to Account and its subclasses when the app is initally run, which could then pass only the active user to BudgetAppUI. BudgetAppUI would then no longer need to know about all users, just the active one using the program. This would remove the association between Users and BudgetAppUI.

- Many of my UI classes present a form for the user to fill out. As such I could have an abstract class that would contain the common implementation for a user filled form which then could be extended by the classes that need a form, which would remove the necessity of building the same functionality again and again, reducing code duplication. 