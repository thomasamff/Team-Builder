package ui;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;

import javax.swing.*;

public class TeamMakerGUI {

    // home screen
    private final JFrame frame = new JFrame("Team Maker");
    private final JPanel panelCont = new JPanel();
    private final JPanel homePanel = new JPanel();
    private final JButton mainButton = new JButton("Start Team Maker");

    // EFFECTS: sets up the layout of all the panels
    public TeamMakerGUI() {
        panelCont.setLayout(new BorderLayout());
        panelCont.add(homePanel);

        setUpHomePanel();
        setUpMainPanel();


        frame.add(panelCont);
        frame.setSize(1000, 700);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }

    // EFFECTS: sets home screen
    private void setUpHomePanel() {
        homePanel.setLayout(null);
        homePanel.setBackground(new Color(204, 153, 255));
        mainButton.setBounds(175, 250, 620, 160);
        mainButton.setFont(new Font("Arial", Font.BOLD, 40));
        homePanel.add(mainButton);

    }

    // EFFECTS: sets up main screen
    private void setUpMainPanel() {
    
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