package ui;

import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.List;

import java.io.File;
import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import model.TeamList;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import model.Player;
import model.Team;

import javax.swing.*;
import model.EventLog;



// Team Maker Application GUI
public class TeamMakerGUI {

    private final CardLayout cardLayout = new CardLayout();

    // home screen
    private final JFrame frame = new JFrame("Team Maker");
    private final JPanel masterPanel = new JPanel();
    private final JPanel homePanel = new JPanel();
    private final JButton mainButton = new JButton("Start Team Maker");

    // main screen
    private final JPanel mainPanel = new JPanel();
    private final JButton teamOptions = new JButton("Team Options"); // default
    private final JButton addPlayer = new JButton("Create a Player"); // default
    private final JTextField enterTextField = new JTextField(""); // default ~ setEdible(false)
    private final JLabel enterText = new JLabel("Typing bar: "); // default
    private final JLabel teamlistText = new JLabel("List of created Teams");// default
    private final JButton enterButton = new JButton("ENTER"); // default
    private final JTextArea listArea = new JTextArea(20, 1);
    private final JScrollPane listScroll = new JScrollPane(listArea, JScrollPane.VERTICAL_SCROLLBAR_ALWAYS,
            JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

    private boolean createTeamBool = false;
    private final JButton addTeamButton = new JButton("Create a Team");
    private boolean seePlayerBool = false;
    private final JButton seePlayersButton = new JButton("View Team Roster");
    private final JLabel teamEnterText = new JLabel("Enter a Team Name: ");
    private TeamList teamlist = new TeamList();

    private boolean playerBool = false;
    private final JLabel playerEnterText = new JLabel("Enter a Player Name: ");
    private final JLabel playerOptionText = new JLabel("Enter Team name to add to or click Undrafted ");
    private final JLabel confirmationText = new JLabel("");
    private final JButton addToTeamButton = new JButton("Draft to Team");
    private final JButton undraftedButton = new JButton("Undrafted");
    private final JButton showTeamsButton = new JButton("Show Teams");

    // Json fields
    private JsonWriter jsonWriter = new JsonWriter("./data/teamMakerGUI.json");
    private JsonReader jsonReader = new JsonReader("./data/teamMakerGUI.json");
    private JButton save = new JButton("Save State");
    private JButton load = new JButton("Load State");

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
        frame.addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent we) {
                printEventLog();
            }
        });
    }

    // EFFECTS: prints event log to console
    private void printEventLog() {
        for (model.Event e : EventLog.getInstance()) {
            System.out.println(e.getDescription());
        }
    }

    // EFFECTS: sets home screen
    private void setUpHomePanel() {
        homePanel.setLayout(null);
        homePanel.setBackground(new Color(204, 153, 255));
        mainButton.setBounds(175, 250, 620, 160);
        mainButton.setFont(new Font("Arial", Font.BOLD, 40));
        homePanel.add(mainButton);
        try {
            BufferedImage bufferedStickPic = ImageIO.read(new File("./images/stickFigure.jpg"));
            Image imageStickPic = bufferedStickPic.getScaledInstance(300, 300, Image.SCALE_DEFAULT);
            
            JLabel stickLabel = new JLabel();
            stickLabel.setIcon(new ImageIcon(imageStickPic));
            stickLabel.setBounds(720, 300, 400, 400);
            homePanel.add(stickLabel);
        } catch (IOException e) {
            System.out.println("IOException caught");
        }
    }

    // EFFECTS: sets up main screen
    private void setUpMainPanel() {
        mainPanel.setLayout(null);
        mainPanel.setBackground(new Color(204, 153, 255));
        addMainButtons();
        addTextToMain();
        setUpListScroll();

    }
    
    // EFFECTS: adds text on the main screen
    private void addTextToMain() {
        setUpTextField();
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

        teamlistText.setBounds(50, 50, 250, 60);
        teamlistText.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(teamlistText);

        confirmationText.setBounds(350, 600, 400, 60);
        confirmationText.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(confirmationText);

    }
    
    // EFFECTS: sets up text field
    private void setUpTextField() {
        enterTextField.setBounds(350, 550, 400, 60);
        enterTextField.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(enterTextField);
        enterTextField.setEditable(false);

        enterText.setBounds(350, 500, 200, 60);
        enterText.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(enterText);
    }
    
    // EFFECTS: sets up scroll panel for list of player/teams
    private void setUpListScroll() {
        listArea.setText(teamlist.getTeamNameString(0));
        listArea.setFont(new Font("Arial", Font.BOLD, 19));
        listArea.setEditable(false);
        listScroll.setBounds(50, 100, 250, 525);
        mainPanel.add(listScroll);
    }

    
    // EFFECTS: adds buttons to main screen
    private void addMainButtons() {
        setUpTeamOptionsButton();

        setUpPlayerButtons();

        enterButton.setBounds(760, 552, 120, 55);
        enterButton.setFont(new Font("Arial", Font.BOLD, 18));
        mainPanel.add(enterButton);

        showTeamsButton.setBounds(350, 275, 200, 60);
        showTeamsButton.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(showTeamsButton);

        save.setBounds(350, 350, 200, 60);
        save.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(save);

        load.setBounds(350, 425, 200, 60);
        load.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(load);
    }
    
    // EFFECTS: sets up player related buttons
    private void setUpPlayerButtons() {
        addPlayer.setBounds(350, 200, 200, 60);
        addPlayer.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(addPlayer);

        addToTeamButton.setBounds(375, 615, 170, 35);
        addToTeamButton.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(addToTeamButton);
        addToTeamButton.setVisible(false);

        undraftedButton.setBounds(555, 615, 170, 35);
        undraftedButton.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(undraftedButton);
        undraftedButton.setVisible(false);
    }
    
    // EFFECTS: sets up team options
    private void setUpTeamOptionsButton() {
        teamOptions.setBounds(350, 125, 200, 60);
        teamOptions.setFont(new Font("Arial", Font.BOLD, 20));
        mainPanel.add(teamOptions);

        addTeamButton.setBounds(575, 125, 200, 30);
        addTeamButton.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(addTeamButton);
        addTeamButton.setVisible(false);

        seePlayersButton.setBounds(575, 155, 200, 30);
        seePlayersButton.setFont(new Font("Arial", Font.BOLD, 16));
        mainPanel.add(seePlayersButton);
        seePlayersButton.setVisible(false);
    }
    
    // EFFECTS: sets up save state button
    private void setUpSaveButton() {
        save.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    jsonWriter.open();
                    jsonWriter.tlWrite(teamlist);
                    jsonWriter.close();
                    confirmationText.setText("Saved current state");
                } catch (FileNotFoundException n) {
                    confirmationText.setText("Unable to save file");
                }

            }
        });
    }
    
    // EFFECTS: sets up load state button
    private void setUpLoadButton() {
        load.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    teamlist = jsonReader.read();
                    showTeamsButton.doClick();
                    confirmationText.setText("Loaded saved state");
                } catch (IOException n) {
                    confirmationText.setText("Unable to load file");
                }

            }
        });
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
                setEditableOff();
                playerBool = true;
                enterText.setVisible(false);
                playerEnterText.setVisible(true);
                enterTextField.setEditable(true);
            }
        });

        setUpEnterButton();
        setUpShowTeamsButton();
        setUpSaveButton();
        setUpLoadButton();
    }
    
    // EFFECTS: sets up show teams button
    private void setUpShowTeamsButton() {
        showTeamsButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setEditableOff();
                listArea.setText(updateTeamList());
            }
        });
    }
    
    // EFFECTS: sets up team options button
    private void setUpteamOptionsButton() {
        teamOptions.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                setEditableOff();
                addTeamButton.setVisible(true);
                seePlayersButton.setVisible(true);
            }
        });
        teamOptionsHelper();
    }
    
    // EFFECTS: setUpteamOptionsButton helper ~ to make shorter
    private void teamOptionsHelper() {
        addTeamButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                teamOptions.doClick();
                createTeamBool = true;
                teamEnterText.setVisible(true);
                enterTextField.setEditable(true);
                enterText.setVisible(false);
            }
        });
        seePlayersButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                teamOptions.doClick();
                seePlayerBool = true;
                teamEnterText.setVisible(true);
                enterTextField.setEditable(true);
                enterText.setVisible(false);
            }
        });
    }

    // EFFECTS: sets up enter button
    private void setUpEnterButton() {
        enterButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String text = enterTextField.getText();
                if (!text.equals("")) {
                    if (createTeamBool) {
                        createTeamEnter(new Team(text));
                        setEditableOff();
                        confirmationText.setText(text + " was added");
                    }
                    if (seePlayerBool) {
                        listArea.setText(seeTeamEnter(text));
                        setEditableOff();
                        confirmationText.setText("Showing " + text + " roster list");
                    }
                    if (playerBool) {
                        playerOptionsEnter(new Player(text));
                    }
                }
                enterTextField.setText("");
            }
        });
    }

    // EFFECTS: handles create team enter button
    private void createTeamEnter(Team t) {
        teamlist.addToList(t);
        listArea.setText(updateTeamList());

    }
    
    // EFFECTS: handles see players enter button
    private String seeTeamEnter(String s) {
        String text = updatePlayerList(teamlist.teamStringToTeam(s));
        return text;

    }
    
    // EFFECTS: handles create player options
    private void playerOptionsEnter(Player p) {
        setUpPlayerOptionsText();
        enterButton.setVisible(false);
        while (enterTextField.getText().equals("")) {
            enterTextField.setText("");
        }

        undraftedButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                teamlist.getUndrafted().addPlayer(p);
                setEditableOff();
                confirmationText.setText(p.getName() + " was added to Undrafted");
            }
        });

        addToTeamButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String teamName = enterTextField.getText();
                teamlist.teamStringToTeam(teamName).addPlayer(p);
                setEditableOff();
                confirmationText.setText(p.getName() + " was added to " + teamName);
            }
        });
    }

    // EFFECTS: sets up player options texts
    private void setUpPlayerOptionsText() {
        addToTeamButton.setVisible(true);
        undraftedButton.setVisible(true);
        playerEnterText.setVisible(false);
        playerOptionText.setVisible(true);
    }

    // EFFECTS: updates scroll list with team names
    private String updateTeamList() {
        String s = "";
        List<Team> tlist = teamlist.getTeamsList();
        for (Team t : tlist) {
            s += t.getTeamName() + "\n";
        }
        return s;
    }

    // EFFECTS: updates scroll list with player names of given team
    private String updatePlayerList(Team t) {
        String s = "";

        for (Player p : t.getRosterList()) {
            s += p.getName() + "\n";
        }
        return s;
    }

    // EFFECTS: turns all editable buttons/text invisible
    private void setEditableOff() {
        enterButton.setVisible(true);
        enterText.setVisible(true);
        addTeamButton.setVisible(false);
        seePlayersButton.setVisible(false);
        teamEnterText.setVisible(false);
        playerEnterText.setVisible(false);
        playerOptionText.setVisible(false);
        addToTeamButton.setVisible(false);
        undraftedButton.setVisible(false);
        enterTextField.setText("");
        enterTextField.setEditable(false);
        confirmationText.setText("");
        createTeamBool = false;
        seePlayerBool = false;
        playerBool = false;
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