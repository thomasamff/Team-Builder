package model;

import java.util.ArrayList;

public class TeamList {
    private ArrayList<Team> masterlist;
    private static Team undrafted;

    // EFFECTS: constructs a teamlist starting with 1 team, undrafted
    public TeamList() {
        this.masterlist = new ArrayList<Team>();
        undrafted = new Team("Undrafted");
        masterlist.add(undrafted);

    }

    // MODIFIES: this
    // EFFECTS: adds team to masterlist of teams
    public void addToList(Team newTeam) {
        masterlist.add(newTeam);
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

    // REQUIRES: i >=0 , i < masterlist.size();
    // EFFECTS: returns team object at index i of masterlist
    public Team getTeam(int i) {
        return masterlist.get(i);
    }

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

    // EFFECTS: returns ArrayList of teams in league
    public ArrayList<Team> getTeamsList() {
        return masterlist;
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

    // EFFECTS: returns Undraftedteam
    public Team getUndrafted(){
        return masterlist.get(0);
    }


}
