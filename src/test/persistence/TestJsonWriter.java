package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import model.Player;
import model.Team;
import model.TeamList;

public class TestJsonWriter extends TestJson{

    @Test
    void testWriterInvalidFile() {
        try {
            TeamList tlist = new TeamList();
            JsonWriter w = new JsonWriter("./data/\0invalid:fileName.json");
            w.open();
            fail("IOException expected");
        } catch (IOException e) {
            // passes
        }
    }

    @Test
    void testBaseTeamList() {
        try {
            TeamList tlist = new TeamList();
            JsonWriter w = new JsonWriter("./data/testBaseTeamList");
            w.open();
            w.tlWrite(tlist);
            w.close();

            JsonReader r = new JsonReader("./data/testBaseTeamList");
            tlist = r.read();

            assertEquals(1, tlist.getSize());
            assertTrue(tlist.isTeamInList("Undrafted"));
        } catch (IOException e) {
            fail("Should not have thrown IOException");
        }
    }

    @Test
    void testGeneralTeamList() {
        try {
            TeamList tlist = new TeamList();
            tlist = createIteration(tlist);
            JsonWriter w = new JsonWriter("./data/testGeneralTeamList");
            w.open();
            w.tlWrite(tlist);
            w.close();
            JsonReader r = new JsonReader("./data/testGeneralTeamList");
            tlist = r.read();
            testTeamList(tlist);
        } catch (IOException e) {
            fail("Should not have thrown IOException");
        }
    }
        
}
