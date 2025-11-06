package ui.cards;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

// Represents the login/signup page of the application
public class LoginCard extends JPanel {

    // creates the login panel, with login/signup options and
    // their corresponding fields to enter data.
    public LoginCard(){
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        initUsernamePasswordFields();
        initLoginSignUpButtons();
    }


    // EFFECTS: creates the username and password JTextfields 
    // for user to enter the required info
    private void initUsernamePasswordFields() {

    }

    // EFFECTS: creates the login and sign up buttons to perform the
    // respective actions
    private void initLoginSignUpButtons() {

    }

}
