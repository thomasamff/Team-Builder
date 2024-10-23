package persistence;

import model.Team;
import model.TeamList;

import static org.junit.jupiter.api.Assertions.assertEquals;

import model.Player;

public class TestJson {
    protected TeamList createIteration(TeamList tlist) {
        Team t1 = new Team("Team 1");
        Player p1 = new Player("Player 1");
        t1.addPlayer(p1);

        Team t2 = new Team("Team 2");
        tlist.addToList(t1);
        tlist.addToList(t2);
        return tlist;
    }

    protected void testTeamList(TeamList tlist) {
        assertEquals(3, tlist.getSize());
        assertEquals("Undrafted", tlist.getTeamNameString(0));
        assertEquals("Team 1", tlist.getTeamNameString(1));
        assertEquals("Player 1", tlist.getTeamNum(1).getRosterNum(0));
        assertEquals("Team 2", tlist.getTeamNameString(2));
    }

}
