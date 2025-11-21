package ui.cards;

import javax.swing.JPanel;
import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.User;

@ExcludeFromJacocoGeneratedReport
public class ProfileCard extends JPanel {
    private User currUser;

    public ProfileCard(User currUser) {
        this.currUser = currUser;
        showName();
        showBudget();
        showTotalSpend();
    }

    private void showTotalSpend() {
        
    }

    // EFFECTS: shows user their total and remaining budget
    private void showBudget() {
    
    }

    // EFFECTS: shows user their username
    private void showName() {
        
    }

}
