package ui.cards;

import javax.swing.JPanel;

import model.User;

public class ExpensesCard extends JPanel {
    private User currUser; 

    public ExpensesCard(User currUser) {
        this.currUser = currUser;
        
    }

}
