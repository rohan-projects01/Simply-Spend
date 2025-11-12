package ui.cards;

import javax.swing.JPanel;

import model.Users;
import ui.Account;
import ui.BudgetAppUI;

// Represents a signup screen for user to create an account, with username
// password and sets a total budget and low warning amount as well.
public class SignupCard extends Account {

    public SignupCard(BudgetAppUI main, Users users) {
        super(main, users);
    }

    @Override
    protected void handleAction() {
        //
    }

    @Override
    protected String getButtonTitle() {
        return "Sign up";
    }

    @Override
    protected String getTitle() {
        return "SIGN UP";
    }

    @Override
    protected JPanel getPromptPanel() {
        return new JPanel();
    }

}
