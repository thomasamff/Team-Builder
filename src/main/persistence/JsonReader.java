package persistence;

import java.io.IOException;
import java.nio.file.Paths;
import java.nio.file.Files;
import java.nio.charset.StandardCharsets;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.Player;
import model.Team;
import model.TeamList;


// MODELED FROM JSON SEREALIZATION DEMO: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Reads the JSON representative of TeamList stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructor, reads from the source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads the TeamList file and returns it
    public TeamList read() throws IOException {
        String jsonFile = readSFile(source);
        JSONObject jsonObj = new JSONObject(jsonFile);
        return parseTeamList(jsonObj);
    }

    // EFFECTS: reads the source file as a string and returns it...
    //          throws IOException if there's an error reading data 
    //          from this file
    private String readSFile(String source) throws IOException {
        StringBuilder builder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> builder.append(s));
        }
        return builder.toString();
    }
    
    // EFFECTS: parses TeamList from jsonObj and returns it
    private TeamList parseTeamList(JSONObject jsonObj) {
        TeamList tlist = new TeamList();
        tlist.deleteTeam(0);
        addTeams(tlist, jsonObj);
        return tlist;
    }

    // MODIFIES: tlist
    // EFFECTS: parses TeamList from JSONObj and adds them to TeamList
    private void addTeams(TeamList tlist, JSONObject jsonObj) {
        JSONArray jsonArray = jsonObj.getJSONArray("TeamList");
        for (Object json : jsonArray) {
            JSONObject nextTeam  = (JSONObject) json;
            addTeam(tlist, nextTeam);
        }
    }

    // MODIFIES: tlist
    // EFFECTS: parses Team from JSONObj and adds them to TeamList
    private void addTeam(TeamList tlist, JSONObject jsonObj) {
        String name = jsonObj.getString("teamname"); 
        Team t = new Team(name); 
        addPlayers(t, jsonObj);
        tlist.addToList(t);
    }

    // MODIFIES: team
    // EFFECTS: parses Players from JSONObj and adds them to team
    private void addPlayers(Team t, JSONObject jsonObj) {
        JSONArray jsonArray = jsonObj.getJSONArray("players");
        for (Object json : jsonArray) {
            JSONObject nextPlayer  = (JSONObject) json;
            addPlayer(t, nextPlayer);
        }

    }

    // MODIFIES: team
    // EFFECTS: parses Player from JSONObject and adds them to team
    private void addPlayer(Team t, JSONObject jsonObj) {
        Player p = new Player(jsonObj.getString("name"));
        t.addPlayer(p);
    }




}
