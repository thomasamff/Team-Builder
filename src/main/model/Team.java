package model;

import java.util.ArrayList;

public class Team {
    private String name;                    // Name of the team
    private ArrayList<Player> players;      // List of Player Objects on a team

    public Team(String name, ArrayList<Player> players) {
        this.name = name;
        this.players = players;
    }


    //MODIFIES: this
    //EFFECTS: changes name of team to newName;
    public String changeTeamName(String newName) {
        this.name = newName;
        return name; 
    }

    public String getTeam(){
        return name; 
    }


    //MODIFIES: this
    //EFFECTS: adds player to team 
    public void addPlayer(Player p){
        //stub
    }

}
