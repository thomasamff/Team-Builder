package ui;

import java.util.Scanner;

import model.Team;

// Team Maker Application
public class TeamMakerApp {
    private Scanner input;

     // EFFECTS: runs the teamMaker
    public TeamMakerApp() {
        runTeamMaker();
    }
    
    // MODIFIES: this
    // EFFECTS: processes user's inputs for menu
    public void runTeamMaker(){
        boolean keepRunning = true;
        String choice = null;
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");

        while(keepRunning){
            showMenu();
            choice = input.next();
            choice = choice.toLowerCase();

            if (choice.equals("q")){
                keepRunning = false;
            }
            else {
                processInput(choice);
            }

        }

    }

    //EFFECTS: shows menu options to user
    public void showMenu(){
        System.out.println("Choose from:\n");
        System.out.println("t --> Create a Team");
        System.out.println("p --> Create a Player");
        System.out.println("l --> See listed teams");
        System.out.println("q --> Quit\n");

    }


    //MODIFIES: this
    //EFFECTS: changes 
    public void processInput(String choice){
        if (choice.equals("t")) {
            createTeam();
        }
        else if (choice.equals("p")) {
            createPlayer();
        }
        else {
            System.out.println("Selection is invalid, try again.");
        }

    }

    //EFFECTS: creates new team named by user input
    public void createTeam(){
        System.out.println("Enter a name for Team: ");
        String name = input.next();
        Team team = new Team(name);
        
        System.out.println("New team" + team.getTeam() + " created.\n");

    }

    //EFFECTS: list teams created so far
    public void showTeams(){
        //stub
    }

    //EFFECTS: creates new Player
    public void createPlayer(){
        //stub
    }








}
