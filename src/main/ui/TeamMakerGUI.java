package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

import javax.swing.*;

public class TeamMakerGUI {

    private final CardLayout cardLayout = new CardLayout();

    // home screen
    private final JFrame frame = new JFrame("Team Maker");
    private final JPanel masterPanel = new JPanel();
    private final JPanel homePanel = new JPanel();
    private final JButton mainButton = new JButton("Start Team Maker");

    // main screen
    private final JPanel mainPanel = new JPanel();
    private final JButton addTeam = new JButton("Create a Team");
    private final JButton addPlayer = new JButton("Create a Player");
    private final JTextField enterTextField = new JTextField();
    private final JLabel enterText = new JLabel("Enter a name");
    private final JLabel teamlistText = new JLabel("List of created Teams");
    private final JButton enterButton = new JButton("ENTER");
    private final JTextArea listArea = new JTextArea(20,1);
    private final JScrollPane listScroll = new JScrollPane(listArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS, JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

    // add screen
    private final JPanel addPanel = new JPanel();

    // EFFECTS: sets up the layout of all the panels
    public TeamMakerGUI() {
        masterPanel.setLayout(cardLayout);
        masterPanel.add(homePanel, "1");
        masterPanel.add(mainPanel, "2");

        cardLayout.show(masterPanel, "1");

        setUpHomePanel();
        setUpMainPanel();
        setUpButtonPressed();


        frame.add(masterPanel);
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
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(204, 153, 255));
        addMainButtons();
        addText();
        mainPanel.add(listScroll);
    }

    // EFFECTS: adds buttons to main screen
    private void addMainButtons() {
        addTeam.setBounds(350, 125, 200, 60);
        addTeam.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(addTeam);

        addPlayer.setBounds(350, 200, 200, 60);
        addPlayer.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(addPlayer);

    }


    // EFFECTS: adds typing box on the main screen
    private void addText() {
        enterTextField.setBounds(350, 550, 500, 60);
        enterTextField.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(enterTextField);

        enterText.setBounds(350, 500, 200, 60);
        enterText.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(enterText);

        teamlistText.setBounds(50, 50, 250, 60);
        teamlistText.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(teamlistText);
    }

    //EFFECTS: responsible for buttons pressed in program
    private void setUpButtonPressed() {
        mainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent a) {
                cardLayout.show(masterPanel, "2");
            }
        });

        addTeam.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

            }
        });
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