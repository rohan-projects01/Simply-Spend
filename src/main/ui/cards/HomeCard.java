package ui.cards;

import java.awt.BorderLayout;

import javax.swing.JLabel;
import javax.swing.JPanel;

// represents the home page of the application
public class HomeCard extends JPanel {
    
    public HomeCard() {
        add(new JLabel("wleom"), BorderLayout.CENTER);
    }

}
