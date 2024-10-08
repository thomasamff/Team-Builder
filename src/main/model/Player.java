package model;


// Creates a player with a Name and an assigned Team

public class Player {
    private String name;        // Name of the Player
    private String team;        // Team Player is on



    //EFFECTS: Creates a player and assigns name and team from parameters
    public Player(String name, String team) {
        this.name = name;
        this.team = team;
    }



    //MODIFIES: this
    //EFFECTS: updates player's name with newName
    public String changeName(String newName){
        this.name = newName;
        return name; 
    }

    //MODIFIES: this
    //EFFECTS: updates player's team with newTeam
    public String changeTeam(String newTeam){
        this.team = newTeam;
        return name;
    }

    public String getName(){
        return name;
    }

    public String getTeam(){
        return team; 
    }
}
