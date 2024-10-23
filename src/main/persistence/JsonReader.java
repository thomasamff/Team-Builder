package persistence;

import java.io.IOException;
import org.json.JSONObject;

import model.TeamList;

// PARTS OF JSONSERILIZATIONDEMO WAS USED AS REFERENCE
// Reads the JSON representative of TeamList stored in file
public class JsonReader {

    // EFFECTS: constructor, reads from the source file
    public JsonReader(String source) {
        // stub
    }

    // EFFECTS: reads the TeamList file and returns it
    public TeamList read() throws IOException{
        return null;
    }


    // EFFECTS: reads the source file as a string and returns it
    public String readSFile(String source) {
        return "";
    }

    
    // EFFECTS: parses TeamList from jsonObj and returns it
    public TeamList parseTeamList(JSONObject jsonObj) {
        return null;
    }


}
