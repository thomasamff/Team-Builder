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
            assertEquals(3, tlist.getSize());
            assertEquals("Undrafted", tlist.getTeamNameString(0));
            assertEquals("Team 1", tlist.getTeamNameString(1));
            assertEquals("Player 1",tlist.getTeamNum(1).getRosterNum(0));
            assertEquals("Team 2", tlist.getTeamNameString(2));
        } catch (IOException e) {
            fail("Should not have thrown IOException");
        }
    }
        
}
