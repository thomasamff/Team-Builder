package persistence;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.TeamList;
import static org.junit.jupiter.api.Assertions.*;

public class TestJsonReader extends TestJson{
    @Test
    void testNoFile() {
        JsonReader reader = new JsonReader("./data/noFile.json");
        try {
            TeamList tlist = reader.read();
            fail("expected IOException");   
        } catch (IOException e) {
            // passed 
        }
        
    }

    @Test
    void testBaseTeamList() {
        JsonReader reader = new JsonReader("./data/testReaderBaseTeamList.json");
        try {
            TeamList tlist = reader.read();
            assertEquals(1, tlist.getSize());
            assertEquals("Undrafted",tlist.getTeamNum(0).getTeamName());
        } catch (IOException e) {
            fail("Could not read file");
        }
    }

    @Test
    void testGeneralTeamList() {
        JsonReader reader = new JsonReader("./data/testGeneralTeamList.json");
        try {
            TeamList tlist = reader.read();
            testTeamList(tlist);
        } catch (IOException e) {
            fail("Could not read file");
        }
    
    }
}


