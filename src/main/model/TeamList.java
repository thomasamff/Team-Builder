package model;

import java.util.ArrayList;

public class TeamList {
    private ArrayList<Team> teams;
    private static Team undrafted;

    // EFFECTS: constructs a teamlist starting with 1 team, undrafted
    public TeamList() {
        this.teams = new ArrayList<Team>();
        undrafted = new Team("Undrafted");
        teams.add(undrafted);

    }

    // MODIFIES: this
    // EFFECTS: adds team to masterlist of teams
    public void addToList(Team newTeam) {
        teams.add(newTeam);
    }


    //EFFECTS: takes string s and returns true if team name is in TeamList
    public boolean isTeamInList(String s) {
        for (Team t : teams) {
            if (s.equals(t.getTeam())) {
                return true;
            }
        }
        return false;
    }

    //EFFECTS: takes string s and returns true if team name is in TeamList
    public Team changeToTeam(String s) {
        for (Team t : teams) {
            if (s.equals(t.getTeam())) {
                return t;
            }
        }
        return null;
    }

    public int getSize() {
        return teams.size();
    }

    // REQUIRES: n > 0 && n < number of Teams in list
    // EFFECTS: returns Team name in spot n
    public String getTeamSpot(int n) {
        n -= 1;
        Team t = teams.get(n);
        String name = t.getTeam();
        return name;
    }

    // EFFECTS: returns ArrayList of teams in league
    public ArrayList<Team> getTeamsList() {
        return teams;
    }
}
