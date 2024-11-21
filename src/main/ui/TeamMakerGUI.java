package ui;

import java.awt.BorderLayout;

import javax.swing.*;

public class TeamMakerGUI {

    // home screen
    private final JFrame frame = new JFrame("Team Maker");
    private final JPanel panelCont = new JPanel();
    

    // add screen
    private final JPanel addPanel = new JPanel();

    public TeamMakerGUI() {
        panelCont.setLayout(new BorderLayout());

        setUpHomePanel();


        frame.add(panelCont);
        frame.setSize(1000, 700);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // EFFECTS: sets home screen
    private void setUpHomePanel() {

    }


    public static void main(String[] args) {
        SwingUtilities.invokeLater(new Runnable() {
            @Override
            public void run() {
                new TeamMakerGUI();
            }
        });
    }

}