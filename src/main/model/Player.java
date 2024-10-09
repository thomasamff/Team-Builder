package model;

import model.Team;

// Creates a player with a Name and an assigned Team
public class Player {

    private String name;        // Name of the Player
    private Team team;          // Name of Team Player is on



    //EFFECTS: Creates a player and assigns name and team from parameters
    public Player(String name) {
        this.name = name;
    }


    //MODIFIES: this
    //EFFECTS: updates player's name with newName
    public String changeName(String newName){
        this.name = newName;
        return name;
    } 
    


    public String getName(){
        return name;
    }

}
