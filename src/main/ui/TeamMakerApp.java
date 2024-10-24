package ui;

import java.util.Scanner;

import model.Team;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import model.Player;
import model.TeamList;
import persistence.JsonReader;
import persistence.JsonWriter;

// Team Maker Application
public class TeamMakerApp {
    private Scanner input;
    private TeamList masterList;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;
    private static final String jsonFile = "./data/teamlistFile.json";

    // EFFECTS: runs the teamMaker
    public TeamMakerApp() {
        input = new Scanner(System.in);
        masterList = new TeamList();
        jsonWriter = new JsonWriter("./data/teamlistFile.json");
        jsonReader = new JsonReader("./data/teamlistFile.json");
        runTeamMaker();
    }

    // MODIFIES: this
    // EFFECTS: processes user's inputs for menu
    private void runTeamMaker() {
        boolean keepRunning = true;
        String choice = null;
        input.useDelimiter("\r?\n|\r");
        System.out.println("\nINPUTS MUST BE CASE-SENSITIVE AND INCLUDE ANY CHARACTERS/SPACES PREVIOUSLY USED");
        while (keepRunning) {
            showMenu();
            choice = input.nextLine();
            System.out.println(" ");
            if (choice.equals("q")) {
                keepRunning = false;
            } else {
                menuChoice(choice);
            }

        }

    }

    // EFFECTS: shows main menu options to user
    private void showMenu() {
        System.out.println("\nChoose from: ");
        System.out.println("t --> Team options");
        System.out.println("p --> Create Player");
        System.out.println("l --> See listed teams");
        System.out.println("s --> Save state");
        System.out.println("o --> Open previous saved state");
        System.out.println("q --> Quit\n");

    }

    // MODIFIES: this
    // EFFECTS: takes user input to desired function
    private void menuChoice(String choice) {
        if (choice.equals("t")) {
            showTeamMenu();
        } else if (choice.equals("p")) {
            createPlayer();
        } else if (choice.equals("l")) {
            System.out.println("Teams in the league: ");
            showTeams();
        } else if (choice.equals("s")) {
            saveState();
        } else if (choice.equals("o")) {
            loadState();
        } else {
            System.out.println("Selection is invalid, try again.\n");
        }

    }

    // EFFECTS: shows team menu options to user
    private void showTeamMenu() {
        System.out.println("\nChoose from: ");
        System.out.println("c --> Create Team");
        System.out.println("e --> Edit Team");
        System.out.println("b --> Back\n");
        String choice = input.nextLine();
        teamMenuChoice(choice);
    }

    // MODIFIES: this
    // EFFECTS: takes user input to desired function
    private void teamMenuChoice(String choice) {
        if (choice.equals("c")) {
            createTeam();
        } else if (choice.equals("e")) {
            editTeam();
        } else if (choice.equals("b")) {
            System.out.println(" ");
        } else {
            System.out.println("Selection is invalid, try again.\n");
            showTeamMenu();
        }

    }

    // MODIFIES: this
    // EFFECTS: creates new team named by user input
    private void createTeam() {
        System.out.println("\nEnter a name for Team: ");
        String name = input.nextLine();
        Team team = new Team(name);
        System.out.println("\nNew team " + team.getTeamName() + " created.\n");
        masterList.addToList(team);

    }

    // MODIFIES: this
    // EFFECTS: displays Teams to edit and options for Teams by users
    private void editTeam() {
        System.out.println("\nEnter Team to edit: ");
        showTeams();
        String choice = input.nextLine();
        Team team = masterList.teamStringToTeam(choice);
        showTeamEditChoices(team);


    }

    // REQUIRES: team choice must exist in masterList
    // MODIFIES: this
    // EFFECTS: displays edit choices menu to user
    private void showTeamEditChoices(Team team) {
        System.out.println("\nChoose from: ");
        System.out.println("p --> Show players on " + team.getTeamName());
        System.out.println(" ");
        String choice = input.nextLine();
        teamEditChoice(choice, team);
        
    }

    // REQUIRES: team choice must exist in masterList
    // MODIFIES: this
    // EFFECTS: goes to next branch of editTeam choices
    private void teamEditChoice (String c, Team t) {
        if (c.equals("p")) {
            showPlayersOnTeam(t);
        }
        else {
            System.out.println("Selection is invalid, try again.\n");
            showTeamEditChoices(t);
        }
    }

    // MODIFIES: this
    // EFFECTS: creates new Player
    private void createPlayer() {
        System.out.println("Enter a name for Player: ");
        String name = input.nextLine();
        Player player = new Player(name);
        System.out.println("\nNew player " + player.getName() + " created.");
        System.out.println("y/n --> Add new player to a team?\n");

        String answer = input.nextLine();
        if (answer.equals("y")) {
            addPlayerToTeam(player);
        } else {
            Team ud = masterList.getUndrafted();
            ud.addToUndrafted(player, masterList);
            System.out.println("\n" + name + " is undrafted");
        }

    }

    // MODIFIES: this, team
    // EFFECTS: adds player to specified team
    private void addPlayerToTeam(Player p) {
        String name = p.getName();
        System.out.println("\nEnter team to draft " + name + " to");
        showTeams();
        System.out.println("\n");
        String answer = input.nextLine();

        while (!masterList.isTeamInList(answer)) {
            System.out.println("\nThat team doesn't exist. Try another team.");
            answer = input.nextLine();
        }
        Team team = masterList.teamStringToTeam(answer);
        team.addPlayer(p);

        System.out.println("\n" + name + " was drafted to " + answer);

    }


    // EFFECTS: lists teams created so far
    private void showTeams() {
        ArrayList<Team> activeTeams = masterList.getTeamsList();
        for (Team team : activeTeams) {
            System.out.println("- " + team.getTeamName());
        }
        System.out.println(" ");

    }


    // EFFECTS: lists players on given team
    private void showPlayersOnTeam(Team t) {
        ArrayList<Player> players = t.getRosterList();
        if (players.isEmpty()) {
            System.out.println("\nThere are no players on " + t.getTeamName() + ". ");
        } else {
            System.out.println("\nPlayers on team " + t.getTeamName() + ": ");
            for (Player player : players) {
                System.out.println("- " + player.getName());
                
            }
        }
        System.out.println(" ");
    }

    
    // EFFECTS: saves state 
    private void saveState() {
        try  {
            jsonWriter.open();
            jsonWriter.tlWrite(masterList);
            jsonWriter.close();
            System.out.println("Saved state to " + jsonFile);
        } catch(FileNotFoundException e) {
            System.out.println("Unable to save to file: " + jsonFile);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads state
    private void loadState() {
        try  {
            masterList = jsonReader.read();
            System.out.println("Loaded saved state from " + jsonFile);
        } catch(IOException e) {
            System.out.println("Cannot read from file: " + jsonFile);

        }
    }
    
}
