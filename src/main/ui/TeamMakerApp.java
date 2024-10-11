package ui;

import java.util.Scanner;

import model.Team;
import java.util.ArrayList;
import model.Player;
import model.TeamList;

// Team Maker Application
public class TeamMakerApp {
    private Scanner input;
    private TeamList masterList;

    // EFFECTS: runs the teamMaker
    public TeamMakerApp() {
        runTeamMaker();
    }

    // MODIFIES: this
    // EFFECTS: processes user's inputs for menu
    public void runTeamMaker() {
        boolean keepRunning = true;
        String choice = null;
        masterList = new TeamList();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");

        while (keepRunning) {
            showMenu();
            choice = input.next();
            System.out.println("\n");
            if (choice.equals("q")) {
                keepRunning = false;
            } else {
                menuChoice(choice);
            }

        }

    }

    // EFFECTS: shows main menu options to user
    public void showMenu() {
        System.out.println("\nChoose from: ");
        System.out.println("t --> Team options");
        System.out.println("p --> Create Player");
        System.out.println("l --> See listed teams");
        System.out.println("q --> Quit\n");

    }

    // MODIFIES: this
    // EFFECTS: takes user input to desired function
    public void menuChoice(String choice) {
        if (choice.equals("t")) {
            createTeam();
        } else if (choice.equals("p")) {
            createPlayer();
        } else if (choice.equals("l")) {
            showTeams();
        } else {
            System.out.println("Selection is invalid, try again.\n");
        }

    }

    // EFFECTS: shows team menu options to user
    public void showTeamMenu() {
        System.out.println("\nChoose from: ");
        System.out.println("c --> Create Team");
        System.out.println("e --> Edit Team");
        System.out.println("b --> Back\n");
        String choice = input.next();
        teamMenuChoice(choice);
    }

    // MODIFIES: this
    // EFFECTS: takes user input to desired function
    public void teamMenuChoice(String choice) {
        if (choice.equals("c")) {
            createTeam();
        } else if (choice.equals("e")) {
            editTeam();
        } else if (choice.equals("b")) {
            System.out.println("\n");
        } else {
            System.out.println("Selection is invalid, try again.\n");
            showTeamMenu();
        }

    }

    // EFFECTS: creates new team named by user input
    public void createTeam() {
        System.out.println("\nEnter a name for Team: ");
        String name = input.next();
        Team team = new Team(name);
        System.out.println("\nNew team " + team.getTeam() + " created.\n");
        masterList.addToList(team);

    }

    public void editTeam() {
        showEditMenu();

    }

    public void showEditMenu() {
        
    }

    // EFFECTS: creates new Player
    public void createPlayer() {
        System.out.println("\nEnter a name for Player: ");
        String name = input.next();
        Player player = new Player(name);
        System.out.println("\nNew player " + player.getName() + " created.");
        System.out.println("y/n --> Add new player to a team?\n");

        String answer = input.next();
        if (answer.equals("y")) {
            addPlayerToTeam(player);
        } else {
            System.out.println("\n" + name + " is undrafted");
        }

    }

    // MODIFIES: this.team
    // EFFECTS: adds player to specified team
    public void addPlayerToTeam(Player p) {
        String name = p.getName();
        System.out.println("\nEnter team to draft " + name + " to");
        showTeams();
        System.out.println("\n");
        String answer = input.next();

        while (masterList.isTeamInList(answer)) {
            System.out.println("\nThat team doesn't exist. Try another team.");
            answer = input.next();
        }
        Team team = masterList.changeToTeam(answer);
        team.addPlayer(p);

        System.out.println("\n" + name + " was drafted to " + answer);

    }

    // EFFECTS: list teams created so far
    public void showTeams() {
        int i = 0;
        System.out.println("Teams in the league: \n");
        ArrayList<Team> activeTeams = masterList.getTeamsList();
        for (Team team : activeTeams) {
            System.out.println(Integer.toString(i) + ") " + team.getTeam());
            i++;
        }

    }

}
