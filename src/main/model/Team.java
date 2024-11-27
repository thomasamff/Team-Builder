package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;
import persistence.Writable;

// Represents a Team that holds an ArrayList of Players. Team can be added to Teamlist
public class Team implements Writable {
    private String name;                    // Name of the Team
    private ArrayList<Player> team;         // ArrayList of Player on Team

    //EFFECTS: constructor, creates a team with a name and an empty list of players
    public Team(String name) {
        this.name = name;
        this.team = new ArrayList<Player>();
    }


    //MODIFIES: this
    //EFFECTS: changes name of team to newName;
    public String changeTeamName(String newName) {
        this.name = newName;
        return name; 
    }

    //MODIFIES: this
    //EFFECTS: adds player to team 
    public void addPlayer(Player p) {
        team.add(p);
        EventLog.getInstance().logEvent(new Event(p.getName() + " was added to " + name));
    }

    //REQUIRES: player must already exist
    //EFFECTS: adds player to undrafted team
    public void addToUndrafted(Player p, TeamList ms) {
        Team t = ms.getUndrafted();
        t.addPlayer(p);

        EventLog.getInstance().logEvent(new Event(p.getName() + " was added to Undrafted"));
    }

    //REQUIRES: player is on the team
    //MODIFIES: this
    //EFFECTS: removes player from team and adds to team undrafted
    public void dropPlayer(Player p) {
        team.remove(p);
    }


    //EFFECTS: returns true if player is on team
    public boolean isPlayerOnTeam(Player p) {
        return (team.contains(p));
    }


    @Override
    public JSONObject toJson() {
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("teamname", name);
        jsonObj.put("players", playersToJson());
        return jsonObj;
    }

    // EFFECTS: converts Player list to JSON array
    public JSONArray playersToJson() {
        JSONArray jsonArray = new JSONArray();
        
        for (Player p : team) {
            jsonArray.put(p.toJson());
        }
        return jsonArray;
    }

// ---- GETTERS / SETTERS ----

    //EFFECTS: returns team name
    public String getTeamName() {
        return name; 
    }

    //EFFECTS: gets Team object
    public ArrayList<Player> getRosterList() {
        return this.team;
    }

    //REQUIRES: number called needs to be in size of players index
    //EFFECTS: returns player's name 
    public String getRosterNum(int n) {
        Player p = team.get(n);
        return p.getName(); //stub
    }

    //EFFECTS: returns size of team
    public int getTeamSize() {
        return team.size(); // stub
    }



}
