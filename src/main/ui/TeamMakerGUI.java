package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.List;

import model.TeamList;
import model.Player;
import model.Team;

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
    private final JButton teamOptions = new JButton("Team Options");
    private final JButton addPlayer = new JButton("Create a Player");
    private final JTextField enterTextField = new JTextField("");
    private final JLabel enterText = new JLabel("Typing bar: ");
    private final JLabel teamlistText = new JLabel("List of created Teams");
    private final JButton enterButton = new JButton("ENTER");
    private final JTextArea listArea = new JTextArea(20, 1);
    private final JScrollPane listScroll = new JScrollPane(listArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

    private boolean createTeamBool = false;
    private final JButton addTeam = new JButton("Create a Team");
    private boolean seePlayerBool = false;
    private final JButton seePlayers = new JButton("View Team Roster");
    private final JLabel teamEnterText = new JLabel("Enter a Team Name: ");
    private TeamList teamlist = new TeamList();

    private boolean playerbool = false;
    private final JLabel playerEnterText = new JLabel("Enter a Player Name: ");
    private final JLabel playerOptionText = new JLabel("Enter Team name to add to or click Undrafted ");
    private final JLabel confirmationText = new JLabel(" was added to ");
    private final JButton addToTeam = new JButton("Draft to Team");
    private final JButton undraftedButton = new JButton("Undrafted");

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
        setUpListScroll();

    }

    // EFFECTS: adds buttons to main screen
    private void addMainButtons() {

        setUpTeamOptions();

        addPlayer.setBounds(350, 200, 200, 60);
        addPlayer.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(addPlayer);

        enterButton.setBounds(760, 552, 120, 55);
        enterButton.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(enterButton);

        addToTeam.setBounds(375, 615, 170, 35);
        addToTeam.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(addToTeam);
        addToTeam.setVisible(false);

        undraftedButton.setBounds(555, 615, 170, 35);
        undraftedButton.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(undraftedButton);
        undraftedButton.setVisible(false);

    }

    // EFFECTS: sets up team options
    private void setUpTeamOptions() {
        teamOptions.setBounds(350, 125, 200, 60);
        teamOptions.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(teamOptions);

        addTeam.setBounds(575, 125, 200, 30);
        addTeam.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(addTeam);
        addTeam.setVisible(false);

        seePlayers.setBounds(575, 155, 200, 30);
        seePlayers.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(seePlayers);
        seePlayers.setVisible(false);
    }

    // EFFECTS: adds typing box on the main screen
    private void addText() {
        enterTextField.setBounds(350, 550, 400, 60);
        enterTextField.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(enterTextField);
        enterTextField.setEditable(false);

        teamEnterText.setBounds(350, 500, 500, 60);
        teamEnterText.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(teamEnterText);
        teamEnterText.setVisible(false);

        playerEnterText.setBounds(350, 500, 500, 60);
        playerEnterText.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(playerEnterText);
        playerEnterText.setVisible(false);

        playerOptionText.setBounds(350, 500, 500, 60);
        playerOptionText.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(playerOptionText);
        playerOptionText.setVisible(false);

        enterText.setBounds(350, 500, 200, 60);
        enterText.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(enterText);

        teamlistText.setBounds(50, 50, 250, 60);
        teamlistText.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(teamlistText);

    }

    // EFFECTS: sets up scroll panel for list of player/teams
    private void setUpListScroll() {
        listArea.setText(teamlist.getTeamNameString(0));
        listArea.setFont(new Font("Arial", Font.BOLD, 19));
        listArea.setEditable(false);
        listScroll.setBounds(50, 100, 250, 525);
        mainPanel.add(listScroll);
    }

    // EFFECTS: responsible for buttons pressed in program
    private void setUpButtonPressed() {
        mainButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                cardLayout.show(masterPanel, "2");
            }
        });
        setUpteamOptionsButton();

        addPlayer.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!(createTeamBool && seePlayerBool)) {
                    seePlayers.setVisible(false);
                    addTeam.setVisible(false);
                    enterText.setVisible(false);
                    playerEnterText.setVisible(true);
                    playerbool = true;
                    enterTextField.setEditable(true);
                }

            }
        });
        setUpEnterButton();
    }

    // EFFECTS: sets up enter button
    private void setUpEnterButton() {
        enterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String name = enterTextField.getText();
                if (createTeamBool) {
                    createTeam(new Team(name));

                }
                if (playerbool) {
                    createPlayer(new Player(name));
                }
                if (seePlayerBool) {
                    listArea.setText(seeTeam(name));
                }
                enterTextField.setText("");
            }
        });
    }

    // EFFECTS: sets up team options button
    private void setUpteamOptionsButton() {
        teamOptions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                addTeam.setVisible(true);
                seePlayers.setVisible(true);
            }
        });

        addTeam.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!(playerbool && seePlayerBool)) {
                    createTeamBool = true;
                    enterText.setVisible(false);
                    teamEnterText.setVisible(true);
                    enterTextField.setEditable(true);
                }

            }
        });
        seePlayers.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (!(playerbool && createTeamBool)) {
                    seePlayerBool = true;
                    enterText.setVisible(false);
                    teamEnterText.setVisible(true);
                    enterTextField.setEditable(true);
                }
            }
        });
    }

    // EFFECTS: handles create team enter button
    private void createTeam(Team t) {
        teamlist.addToList(t);
        listArea.setText(updateTeamList());
        teamEnterText.setVisible(false);
        enterText.setVisible(true);
        createTeamBool = false;

        enterTextField.setEditable(false);
        addTeam.setVisible(false);
        seePlayers.setVisible(false);

    }

    // EFFECTS: handles create player options
    private void createPlayer(Player p) {
        String teamName = enterTextField.getText();
        addToTeam.setVisible(true);
        undraftedButton.setVisible(true);
        playerEnterText.setVisible(false);
        playerOptionText.setVisible(true);
        playerbool = false;
        undraftedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Team t = teamlist.getUndrafted();
                t.addPlayer(p);
                addToTeam.setVisible(false);
                undraftedButton.setVisible(false);
                playerOptionText.setVisible(false);
                enterText.setVisible(true);
                enterTextField.setEditable(false);

            }
        });

        addToTeam.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                Team t = teamlist.teamStringToTeam(teamName);
                t.addPlayer(p);
            }
        });
    }

    // EFFECTS: handles see players enter button
    private String seeTeam(String s) {
        String text = "";
        Team t = teamlist.teamStringToTeam(s);
        List<Player> plist = t.getRosterList();
        for (Player p : plist) {
            text += p.getName() + "\n";
        }

        addTeam.setVisible(false);
        seePlayers.setVisible(false);
        enterText.setVisible(true);
        enterTextField.setEditable(false);
        teamEnterText.setVisible(false);
        seePlayerBool = false;
        return text;

    }

    // EFFECTS: updates scroll list
    private String updateTeamList() {
        String s = "";
        List<Team> tlist = teamlist.getTeamsList();
        for (Team t : tlist) {
            s += t.getTeamName() + "\n";
        }

        return s;

    }

    // EFFECTS: turns all editable buttons/text invisible
    private void setEditableOff() {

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