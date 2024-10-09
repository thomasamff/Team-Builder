package ui;

import java.util.Scanner;

import model.Team;




// Team Maker Application
public class TeamMakerApp {
    private Scanner input;

     // runs the teamMaker
    public TeamMakerApp() {
        runTeamMaker();
    }
    
    // MODIFIES: this
    // EFFECTS: processes user's inputs for menu
    public void runTeamMaker(){
        boolean keepRunning = true;
        String choice = null;

        while(keepRunning){
            showMenu();
            choice = input.next();
            choice = input.toLowerCase();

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
        System.out.println("Choose from: \n");
        System.out.println("Create a Team: --> t\n");
        System.out.println("Create a Player: -- p");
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
    







}
