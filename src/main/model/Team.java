package model;

public class Team {
    private String name; // Name of the team

    public Team(String name) {
        this.name = name;
    }


    //MODIFIES: this
    //EFFECTS: changes name of team to newName;
    public String changeTeamName(String newName) {
        this.name = newName;
        return name; 
    }

    public String getTeam(){
        return name; 
    }

}
