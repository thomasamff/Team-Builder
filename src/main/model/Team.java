package model;

import java.util.ArrayList;

public class Team {
    private String name;                    // Name of the team
    private ArrayList<Player> players;

    //EFFECTS: creates a team with a name and an empty list of players
    public Team(String name) {
        this.name = name;
        this.players = new ArrayList<Player>();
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
        players.add(p);
    }

    //REQUIRES: player is on the team
    //MODIFIES: this
    //EFFECTS: removes player from team
    public void dropPlayer(Player p){
        players.remove(p);

    }

    //EFFECTS: returns true if player is on team
    public boolean isPlayerOnTeam(Player p) {
        return (players.contains(p));
    }

    //EFFECTS: changes name from string to type Team 
    public Team convertToTeam(String s) {
        return team;
    }

    //EFFECTS: returns team name
    public String getTeam(){
        return name; 
    }

    //REQUIRES: number called needs to be in size of players index
    //EFFECTS: returns player's name 
    public String getRosterNum(int n){
        Player p = players.get(n);
        return p.getName(); //stub
    }

    //EFFECTS: returns size of team
    public int getTeamSize(){
        return players.size(); // stub
    }

}
