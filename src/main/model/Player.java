package model;

import org.json.JSONObject;
import persistence.Writable;

// Represents a Player that has a name and can be drafted to a Team
public class Player implements Writable {
    private String name;        // Name of the Player

    //EFFECTS: constructor, creates a player with a name
    public Player(String name) {
        this.name = name;
    }


    //MODIFIES: this
    //EFFECTS: updates player's name with newName
    public String changeName(String newName) {
        this.name = newName;
        return name;
    } 
    
    @Override
    public JSONObject toJson() {
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("name", name);
        return jsonObj;
    }
    
// ---- GETTERS / SETTERS ----
    
    public String getName() { 
        return name;
    }

}
