package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import model.Player;
import model.Team;
import model.TeamList;

public class TestJsonWriter {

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
            Team t1 = new Team("Team 1");
            Player p1 = new Player("Player 1");
            t1.addPlayer(p1);
            tlist.addToList(t1);
            tlist.addToList(new Team("Team 2"));
            JsonWriter w = new JsonWriter("./data/testGeneralTeamList");
            w.open();
            w.tlWrite(tlist);
            w.close();

            JsonReader r = new JsonReader("./data/testGeneralTeamList");
            tlist = r.read();

            assertEquals(3, tlist.getSize());
            assertEquals("Undrafted", tlist.getTeamNameString(0));
            assertEquals("Team 1", tlist.getTeamNameString(1));
            assertTrue(tlist.getTeamNum(1).isPlayerOnTeam(p1));
            assertEquals("Team 2", tlist.getTeamNameString(2));


        }
    }
        
}
