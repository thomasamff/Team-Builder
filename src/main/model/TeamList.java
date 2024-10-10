package model;

import model.Team;

import java.util.ArrayList;

public class TeamList {
    private ArrayList<Team> teams;
    private static Team undrafted;

    //EFFECTS: constructs a teamlist starting with 1 team, undrafted
    public TeamList() {
        this.teams = new ArrayList<Team>();
        undrafted = new Team("Undrafted");
        teams.add(undrafted);
        
    }


    //MODIFIES: this
    //EFFECTS: adds team to masterlist of teams
    public void addToList(Team teamName) {
        //stub
    }

    public int getSize(){
        return 0; //stub
    }

    public String getTeamSpot(){
        return ""; //stub
    }
}
