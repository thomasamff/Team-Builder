package persistence;

import java.io.*;
import org.json.JSONObject;

import model.TeamList;


// MODELED FROM JSON SEREALIZATION DEMO: https://github.students.cs.ubc.ca/CPSC210/JsonSerializationDemo

// Writes the JSON representative of TeamList to a file
public class JsonWriter {
    private String location;
    private PrintWriter printWriter;


    // EFFECTS: construtor, creates a writer to write to the location file
    public JsonWriter(String location) {
        this.location = location;
    }

    // MODIFIES: this
    // EFFECTS: opens the writer, throws FileNotFoundException when invalid file is created
    public void open() throws FileNotFoundException {
        printWriter = new PrintWriter(new File(location));
    }


    // MODIFIES: this
    // EFFECTS: writes a JSON version of TeamList to the file
    public void tlWrite(TeamList tlist) {
        JSONObject jsonObj = tlist.toJson();
        saveFile(jsonObj.toString());      
    }

    

    // MODIFIES: this
    // EFFECTS: closes the writer
    public void close() {
        printWriter.close();
    }


    // MODIFIES: this
    // EFFECTS: writes string to the file
    public void saveFile(String jsonObj) {
        printWriter.print(jsonObj);
    }

}
