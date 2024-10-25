package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTeam {
    private TeamList masterlist;
    private Team testTeam;
    private Player p1;
    private Player p2;
    private Player p3;


    @BeforeEach
    void runBefore() {
        testTeam = new Team("Ravens");
        p1 = new Player("Zay Flowers");
        p2 = new Player("Josh Allen");
        p3 = new Player("Tee Higgins");
        masterlist = new TeamList();
    }

    @Test
    void testConstructor() {
        assertEquals("Ravens", testTeam.getTeamName());
        assertEquals(0, testTeam.getTeamSize());

    }

    @Test
    void testAddPlayer(){
        testTeam.addPlayer(p1);
        assertEquals(1, testTeam.getTeamSize());
        assertEquals("Zay Flowers", testTeam.getRosterNum(0));
    }

    @Test
    void testAddMorePlayers(){
        testTeam.addPlayer(p1);
        testTeam.addPlayer(p2);
        assertEquals(2, testTeam.getTeamSize());
        testTeam.addPlayer(p3);
        assertEquals(3, testTeam.getTeamSize());

        assertEquals("Josh Allen", testTeam.getRosterNum(1));
        assertEquals("Tee Higgins", testTeam.getRosterNum(2));
        

    }

    @Test
    void testDropPlayer(){
        testTeam.addPlayer(p1);
        assertEquals(1, testTeam.getTeamSize());

        testTeam.dropPlayer(p1);
        assertEquals(0, testTeam.getTeamSize());
    }

    @Test
    void testDropPlayerWithTeammates(){
        testTeam.addPlayer(p1);
        testTeam.addPlayer(p2);
        assertEquals(2, testTeam.getTeamSize());

        testTeam.dropPlayer(p1);
        assertEquals(1, testTeam.getTeamSize());
        assertEquals("Josh Allen", testTeam.getRosterNum(0));
    }

    @Test
    void testIsPlayerOnTeam(){
        testTeam.addPlayer(p1);
        assertTrue(testTeam.isPlayerOnTeam(p1));
        assertFalse(testTeam.isPlayerOnTeam(p2));
    }

    @Test
    void testChangeName() {
        testTeam.changeTeamName("Chiefs");
        assertEquals("Chiefs", testTeam.getTeamName());

    }

    @Test
    void testAddToUndrafted() {
        Team undrafted = masterlist.getUndrafted();
        testTeam.addPlayer(p1);
        assertTrue(testTeam.isPlayerOnTeam(p1));
        testTeam.addToUndrafted(p1, masterlist);
        assertTrue(undrafted.isPlayerOnTeam(p1));

    }

    @Test 
    void testGetRosterList() {
        testTeam.addPlayer(p1);
        ArrayList<Player> plist = testTeam.getRosterList();
        assertEquals(p1, plist.get(0));
    }

}
