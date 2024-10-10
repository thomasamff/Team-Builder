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

    //REQUIRES: n > 0 && n < number of Teams in list
    //EFFECTS: returns Team name in spot n
    public String getTeamSpot(int n){
        return ""; //stub
    }
}
