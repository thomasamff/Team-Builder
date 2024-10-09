package model;

import model.Team;

// Creates a player with a Name and an assigned Team
public class Player {

    private String name;        // Name of the Player
    private Team team;          // Name of Team Player is on



    //EFFECTS: Creates a player and assigns name and team from parameters
    public Player(String name) {
        this.name = name;
        team = new Team("No team");
    }


    //MODIFIES: this
    //EFFECTS: updates player's name with newName
    public String changeName(String newName){
        this.name = newName;
        return name; 
    }

    //REQUIRES: team needs to exist
    //MODIFIES: this
    //EFFECTS: adds Player to team
    public void addToTeam(Team team){
        //stub
    }


    //REQUIRES: newTeam to exist
    //MODIFIES: this
    //EFFECTS: changes player's current team to newTeam
    public void changeTeam(Team newTeam) {
        this.team = newTeam;
    }


    public String getName(){
        return name;
    }

    public String getTeamName(Team team){
        return ""; //stub
    }

}
