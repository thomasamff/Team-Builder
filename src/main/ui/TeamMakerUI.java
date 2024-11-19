package ui;

import javax.swing.*;
import java.awt.*;

public class TeamMakerUI extends JFrame {

    public static final int WIDTH = 1000;
    public static final int HEIGHT = 700;

    public TeamMakerUI() {
        super("Team Maker");
        initializeScreen();
    }


    //MODIFIES: this
    //EFFECTS: creates the JFrame tab where the TeamMakerUI will operate
    private void initializeScreen() {

        setLayout(new BorderLayout());
        setMinimumSize(new Dimension(WIDTH, HEIGHT));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        createBackground();
        
        setLocationRelativeTo(null);
        setResizable(false);
        setVisible(true);
        
    }

    private void createBackground() {
        getContentPane().add(new Drawing());

    }




    

}
