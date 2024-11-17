package ui;

import javax.swing.*;
import java.awt.*;

public class TeamMakerUI extends JFrame {

    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;

    public TeamMakerUI() {
        initializeScreen();
    }


    //MODIFIES: this
    //EFFECTS: creates the JFrame tab where the TeamMakerUI will operate
    private void initializeScreen() {
        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        drawDetails();
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setVisible(true);
        
    }

    //EFFECTS: draws the display on the screen
    private void drawDetails() {
        
    }

    

}
