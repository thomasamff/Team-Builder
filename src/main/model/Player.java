package model;


// Represents a Player that has a name and can be drafted to a Team
public class Player {
    private String name;        // Name of the Player

    //EFFECTS: Creates a player with a name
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
