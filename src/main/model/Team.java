package model;

import java.util.ArrayList;

public class Team {
    private String name;                    // Name of the team
    private ArrayList<Player> players;      // List of Player Objects on a team

    public Team(String name) {
        this.name = name;
        ArrayList<Player> players = new ArrayList<Player>();
    }


    //MODIFIES: this
    //EFFECTS: changes name of team to newName;
    public String changeTeamName(String newName) {
        this.name = newName;
        return name; 
    }

    //MODIFIES: this
    //EFFECTS: adds player to team 
    public void addPlayer(Player p){
        //stub
    }

    //EFFECTS: returns team name
    public String getTeam(){
        return name; 
    }

    //REQUIRES: number called needs to be in size of players index
    //EFFECTS: returns player's name 
    public String getRosterNum(int n){
        return ""; //stub
    }

    //EFFECTS: returns size of team
    public int getTeamSize(){
        return 0; // stub
    }

}
