package model;

import java.util.ArrayList;

import org.json.JSONArray;
import org.json.JSONObject;

import persistence.Writable;

// Represents the Masterlist that holds all objects of Team created
public class TeamList implements Writable {
    private ArrayList<Team> masterlist;     // Masterlist that holds all Team objects
    private static Team undrafted;          // Undrafted Team that is automatically created when constructing TeamList

    // EFFECTS: constructor, creates a teamlist with "Undrafted" Team 
    public TeamList() {
        this.masterlist = new ArrayList<Team>();
        undrafted = new Team("Undrafted");
        masterlist.add(undrafted);

    }


    // MODIFIES: this
    // EFFECTS: adds team to masterlist of teams
    public void addToList(Team newTeam) {
        masterlist.add(newTeam);
        EventLog.getInstance().logEvent(new Event(newTeam.getTeamName() + " was added to TeamList"));
    }


    //EFFECTS: takes string s and returns true if team name is in TeamList
    public boolean isTeamInList(String s) {
        for (Team t : masterlist) {
            if (s.equals(t.getTeamName())) {
                return true;
            }
        }
        return false;
    }


    //REQUIRES: string s must match a team in masterlist
    //EFFECTS: looks through masterlist for team with matching name and returns Team, 
    //         returns null if Team is not in list.
    public Team teamStringToTeam(String s) {
        for (Team t : masterlist) {
            if (s.equals(t.getTeamName())) {
                return t;
            }
        }
        return null;
    }

    // REQUIRES: masterlist.getSize() < i
    // MODIFIES: this
    // EFEFCTS: deletes team at given index
    public void deleteTeam(int i) {
        masterlist.remove(i);
    }

    @Override
    public JSONObject toJson() {
        JSONObject jsonObj = new JSONObject();
        jsonObj.put("TeamList", toJsonArray());
        return jsonObj;
    }


    // EFFECTS: converts Team list to JSON array
    public JSONArray toJsonArray() {
        JSONArray jsonArray = new JSONArray();
        
        for (Team t : masterlist) {
            jsonArray.put(t.toJson());
        }

        return jsonArray;
    }


// ---- GETTERS / SETTERS ----
    public int getSize() {
        return masterlist.size();
    }


    // REQUIRES: n >= 0 && n < number of Teams in list
    // EFFECTS: returns Team name in spot n
    public String getTeamNameString(int n) {
        Team t = masterlist.get(n);
        String name = t.getTeamName();
        return name;
    }

    // EFFECTS: returns Team at index n
    public Team getTeamNum(int n) {
        return masterlist.get(n);
    }


    // EFFECTS: returns ArrayList of teams in league
    public ArrayList<Team> getTeamsList() {
        return masterlist;
    }


    // EFFECTS: returns Undraftedteam
    public Team getUndrafted() {
        return masterlist.get(0);
    }
}
