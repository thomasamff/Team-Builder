package persistence;

import java.io.IOException;

import model.Player;
import model.Team;
import model.TeamList;

// PARTS OF JSONSERILIZATIONDEMO WAS USED AS REFERENCE
// Writes the JSON representative of TeamList to a file
public class JsonWriter {

    // EFFECTS: construtor, creates a writer to write to the location file
    public JsonWriter(String location) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: opens the writer, throws IOException when invalid file is created
    public void open() throws IOException{
        // stub
    }


    // MODIFIES: this
    // EFFECTS: writes a JSON version of TeamList to the file
    public void tlWrite(TeamList tlist) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: writes a JSON version of Team to the file
    public void tWrite(Team t) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: writes a JSON version of Player to the file
    public void pWrite(Player p) {
        // stub
    }


    // MODIFIES: this
    // EFFECTS: closes the writer
    public void close() {
        // stub
    }


    // MODIFIES: this
    // EFFECTS: writes string to the file
    public void saveFile() {
        // stub
    }

}
