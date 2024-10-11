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
        System.out.println("p --> Player options");
        System.out.println("l --> See listed teams");
        System.out.println("q --> Quit\n");

    }

    // MODIFIES: this
    // EFFECTS: changes
    public void menuChoice(String choice) {
        if (choice.equals("t")) {
            createTeam();
        } else if (choice.equals("p")) {
            playerMenu();
        } else if (choice.equals("l")){
            showTeams();
        }
        else {
            System.out.println("Selection is invalid, try again.\n");
        }

    }

    // EFFECTS: shows player menu options to use
    public void playerMenu() {
        System.out.println("\nChoose from: ");
        System.out.println("c --> Create Player ");
        System.out.println("e --> Edit Player \n");
        String choice = input.next();
        playerMenuChoice(choice);

    }

    // MODIFIES: this
    // EFFECTS: changes
    public void playerMenuChoice(String choice) {
        if (choice.equals("c")) {
            createPlayer();
        } else if (choice.equals("e")) {
            editPlayer();
        }
        else {
            System.out.println("Selection is invalid, try again.\n");
            playerMenu();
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
        }
        else {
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

        while (masterList.isTeamInList(answer)){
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
        for(Team team : activeTeams){
            System.out.println(Integer.toString(i) + ") " + team.getTeam());
            i++;
        }

    }


}
