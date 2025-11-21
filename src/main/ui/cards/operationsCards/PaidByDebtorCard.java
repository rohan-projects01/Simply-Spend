package ui.cards.operationsCards;

import model.User;

public class PaidByDebtorCard extends OperationsCard {


    public PaidByDebtorCard(User currUser) {
        super(currUser);
    }

    @Override
    protected String getLabel() {
        return "Mark as Paid";
    }

    @Override
    protected void handleAction() {
        
    }

}
