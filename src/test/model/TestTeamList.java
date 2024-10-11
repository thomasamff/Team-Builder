package model;

import org.junit.jupiter.api.Test;



import org.junit.jupiter.api.BeforeEach;
import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;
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
        assertEquals("Undrafted", testTeamList.getTeamSpot(0));

    }

    @Test
    void testAddToList() {
        testTeamList.addToList(t1);
        assertEquals(2, testTeamList.getSize());
        assertEquals("Baltimore Ravens", testTeamList.getTeamSpot(1));
    }

    @Test
    void testAddMultipleToList() {
        testTeamList.addToList(t1);
        testTeamList.addToList(t2);
        testTeamList.addToList(t3);
        assertEquals(4, testTeamList.getSize());
        assertEquals("Baltimore Ravens", testTeamList.getTeamSpot(1));
        assertEquals("Dallas Cowboys", testTeamList.getTeamSpot(2));
        assertEquals("New York Jets", testTeamList.getTeamSpot(3));
    }

    @Test
    void testChangeToTeam() {
        testTeamList.addToList(t1);
        assertEquals(null,testTeamList.changeToTeam("Dallas Cowboys"));
        assertEquals(t1,testTeamList.changeToTeam("Baltimore Ravens"));
        testTeamList.addToList(t2);
        assertEquals(t2,testTeamList.changeToTeam("Dallas Cowboys"));
    }

    @Test
    void testIsTeamInList() {
        testTeamList.addToList(t1);
        assertTrue(testTeamList.isTeamInList("Dallas Cowboys"));
        assertFalse(testTeamList.isTeamInList("Baltimore Ravens"));
        testTeamList.addToList(t2);
        assertFalse(testTeamList.isTeamInList("Dallas Cowboys"));
    }

    @Test
    void testTeamStringToTeam() {
        assertTrue(testTeamList.isTeamInList("Baltimore Ravens"));
        assertEquals(t1, testTeamList.teamStringToTeam("Baltimore Ravens"));

    }

}

    
