package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import model.Player;

public class TestTeam {
    private Team testTeam;
    private Player p1;
    private Player p2;


    @BeforeEach
    void runBefore() {
        testTeam = new Team("Ravens");
        p1 = new Player("Zay Flowers");
        p2 = new Player("Josh Allen");
    }

    @Test
    void testConstructor() {
        assertEquals("Ravens", testTeam.getTeam());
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
        assertEquals(1, testTeam.getTeamSize());
        assertEquals("Zay Flowers", testTeam.getRosterNum(0));
    }

    @Test
    void testChangeName() {
        testTeam.changeTeamName("Chiefs");
        assertEquals("Chiefs", testTeam.getTeam());

    }
    
}
