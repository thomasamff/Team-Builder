package model;

import org.junit.jupiter.api.Test;



import org.junit.jupiter.api.BeforeEach;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

import java.util.ArrayList;

import static org.junit.Assert.assertFalse;

 
public class TestTeamList {
    private TeamList testTeamList;
    private Team t1;
    private Team t2;
    private Team t3;

    @BeforeEach
    void runBefore() {
        testTeamList = new TeamList();
        t1 = new Team("Baltimore Ravens");
        t2 = new Team("Dallas Cowboys");
        t3 = new Team("New York Jets");

    }

    @Test
    void testConstructor() {
        assertEquals(1, testTeamList.getSize());
        assertEquals("Undrafted", testTeamList.getTeamNameString(0));

    }

    @Test
    void testAddToList() {
        testTeamList.addToList(t1);
        assertEquals(2, testTeamList.getSize());
        assertEquals(t1, testTeamList.getTeamNum(1));
        assertEquals("Baltimore Ravens", testTeamList.getTeamNameString(1));
    }

    @Test
    void testAddMultipleToList() {
        testTeamList.addToList(t1);
        testTeamList.addToList(t2);
        testTeamList.addToList(t3);
        assertEquals(4, testTeamList.getSize());
        assertEquals("Baltimore Ravens", testTeamList.getTeamNameString(1));
        assertEquals("Dallas Cowboys", testTeamList.getTeamNameString(2));
        assertEquals("New York Jets", testTeamList.getTeamNameString(3));
    }

    @Test
    void testIsTeamInList() {
        testTeamList.addToList(t1);
        assertFalse(testTeamList.isTeamInList("Dallas Cowboys"));
        assertTrue(testTeamList.isTeamInList("Baltimore Ravens"));
        testTeamList.addToList(t2);
        assertTrue(testTeamList.isTeamInList("Dallas Cowboys"));
    }

    @Test
    void testTeamStringToTeam() {
        testTeamList.addToList(t1);
        assertEquals(t1, testTeamList.teamStringToTeam("Baltimore Ravens"));

        assertEquals(null, testTeamList.teamStringToTeam("BaltimoreRavens"));
    }

    
    @Test
    void testDeleteTeam() {
        assertEquals(1, testTeamList.getSize());
        testTeamList.deleteTeam(0);
        assertEquals(0, testTeamList.getSize());
    }
    
    @Test
    void testGetTeamsList() {
        testTeamList.addToList(t1);
        ArrayList<Team> tlist = testTeamList.getTeamsList();
        assertEquals(t1, tlist.get(1));
    }
    


}

    
