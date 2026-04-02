# Simply-Spend

![Java](https://img.shields.io/badge/Java-11%2B-orange)
![Swing](https://img.shields.io/badge/UI-Java%20Swing-blue)

A personalized budgeting application that empowers users to track expenses, manage budgets, and maintain control of their finances.

## About

Simply-Spend is a desktop application designed for anyone who wants to gain visibility into their spending habits. Whether you're managing personal expenses, splitting costs with roommates, or tracking debts, Simply-Spend provides the tools you need to stay within budget and make informed financial decisions.

The application features a user-friendly GUI built with Java Swing, persistent data storage with JSON, and a user account system with login/signup functionality.

## Key Features

- **Multi-User Support**: Create accounts with secure login/signup system
- **Expense Tracking**: Add and categorize expenses by type (groceries, rent, utilities, entertainment, other)
- **Budget Management**: Set overall budgets and track remaining budget in real-time
- **Budget Warnings**: Get alerts when spending approaches or exceeds your budget threshold
- **Expense History**: View all expenses with date, amount, and description
- **Debt Management**: Track debts from other users (debtors) including repayment status
- **Split Expenses**: Mark expenses as split and track who owes whom
- **Data Persistence**: Automatically save and load budget data across sessions
- **Event Logging**: Monitor all application activities through the event log

## Tech Stack

- **Language**: Java 11+
- **UI Framework**: Java Swing (Cardboard Layout for navigation)
- **Data Storage**: JSON with custom reader/writer
- **Design Patterns**: Observer-Subject for data updates, Singleton for persistence
- **Testing**: JUnit with Jacoco code coverage
- **Code Quality**: Google Java Style (enforced via Checkstyle)

## Project Structure

```
Simply-Spend/
├── src/main/
│   ├── model/              # Core business logic
│   │   ├── Budget.java     # Budget management
│   │   ├── User.java       # User accounts
│   │   ├── Users.java      # User registry
│   │   ├── VariableExpense.java  # Expense tracking
│   │   ├── Debtor.java     # Debt tracking
│   │   └── ExpenseCategories.java  # Expense types
│   ├── ui/                 # User interface components
│   │   ├── BudgetAppUI.java      # Main window
│   │   ├── Account.java          # Account management UI
│   │   └── cards/          # Screen components
│   ├── persistence/        # Data loading/saving
│   │   ├── JsonReader.java
│   │   ├── JsonWriter.java
│   │   └── SaveAndLoad.java
│   └── observer/           # Observer pattern implementation
├── src/test/               # Unit tests
├── data/                   # Sample JSON data files
└── lib/                    # Dependencies (JSON, date picker, JUnit)
```

## Getting Started

### Prerequisites

- Java 11 or higher
- Maven (for building) or direct compilation with javac

### Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/yourusername/Simply-Spend.git
   cd Simply-Spend
   ```

2. **Compile the project**:
   ```bash
   javac -cp lib/*:src/main -d bin src/main/**/*.java
   ```

3. **Run the application**:
   ```bash
   java -cp lib/*:bin ui.Main
   ```

### First Time Usage

1. **Sign Up**: Create a new account with username and password
2. **Set Budget**: Enter your overall budget amount
3. **Add Expenses**: Start adding expenses with date, amount, and category
4. **Track Spending**: Monitor your remaining budget in real-time
5. **Review**: View your expense history and spending patterns

### Usage Examples

**Adding an Expense**:
- Click "Add Expense" button
- Enter amount, date, category, and description
- Click "Add" to deduct from your budget

**Setting Budget Warning**:
- Enter your warning threshold
- Receive notifications when spending approaches this limit

**Tracking Debts**:
- Add a debtor with their name and amount owed
- Mark as paid when debt is settled

**Saving Data**:
- All changes automatically save to JSON file
- Data persists between application sessions

## Architecture

### Design Patterns

- **Observer Pattern**: Budget and Users classes notify observers of state changes, automatically persisting data
- **Singleton Pattern**: SaveAndLoad ensures single point of data persistence
- **MVC-inspired**: Separation between model (business logic) and view (UI components)

### Key Classes

- `Budget`: Manages expenses and budget calculations
- `User`: Represents individual user account with associated budget
- `Users`: Registry of all users implementing Observer pattern
- `SaveAndLoad`: Handles JSON serialization/deserialization
- `BudgetAppUI`: Main application window with CardLayout for screen navigation

## Testing

Run the test suite:
```bash
java -cp lib/*:bin:src/test org.junit.platform.console.standalone -cp bin src/test/
```

Tests cover:
- Budget calculations (adding/removing expenses)
- User account creation and authentication
- JSON read/write operations
- Event logging

Code coverage is tracked with Jacoco.

## Contributing

Contributions are welcome! To get started:

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Make your changes following [Google Java Style Guide](https://google.github.io/styleguide/javaguide.html)
4. Run Checkstyle to verify code style: `java -cp lib/* -jar lib/checkstyle.xml src/main/`
5. Add tests for new functionality
6. Commit your changes (`git commit -m 'Add amazing feature'`)
7. Push to your branch and open a Pull Request

### Code Style

This project follows Google Java Style conventions (line length: 120 chars). Use Checkstyle for validation.

## Support & Documentation

- **Issues**: Report bugs and request features via GitHub Issues
- **Code Comments**: Well-documented code throughout for understanding implementation
- **User Stories**: See original requirements in project documentation

## Project Status

Simply-Spend is actively developed. Current features cover Phase 1-4 requirements:
- ✅ Phase 1: Basic expense tracking and budget management
- ✅ Phase 2: Data persistence with JSON
- ✅ Phase 3: Multi-user accounts and filtering
- ✅ Phase 4: Event Logging

## Future Enhancements

- Dashboard with spending charts and statistics
- Budget categories with separate limits
- Recurring expense templates
- Expense export to CSV/PDF
- Mobile companion app
- Cloud synchronization

## License

This project is licensed under the MIT License - see the LICENSE file for details.

## Acknowledgments

- Java Swing and AWT for UI framework
- JSON.org for JSON processing
- LGoodDatePicker library for date selection
- Google Java Style Guide for code standards

---

**Have questions?** Open an issue or check the documentation in the project files.

## Instructions for End User

- You can view the panel that displays the Xs that have already been added to the Y by pressing the home button or by logging in to the app.

- You can generate the first required action related to the user story "adding multiple Xs to a Y" by pressing the Expenses button, filling out the expense details in the form presented, and clicking the log expense button.

- You can generate the second required action related to the user story "adding multiple Xs to a Y" by clicking the Home button, selecting the remove expense button, filling out the form presented and clicking the remove expense button.

- You can locate my visual component by pressing the home button (look at the table, that is the visual component).

- You can save the state of my application by pressing the save button (although it does autosave so this isnt necessary).

- You can load the state of my application by simply logging in to the application. You do not need to do anything to reload the application for new data that has been added, this is done automatically. 
 