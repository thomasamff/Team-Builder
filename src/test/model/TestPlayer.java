package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestPlayer {
    private Player testPlayer; 
    private Team t1;
    private Team t2;
    @BeforeEach
    void runBefore() {
        testPlayer = new Player("Zay Flowers");
        t1 = new Team("Baltimore Ravens");
        t2 = new Team("Chicago Bears");

    }

    @Test
    void testConstructor() {
        assertEquals("Zay Flowers", testPlayer.getName());
        assertEquals("No Team", testPlayer.getTeamName());

    }

    @Test
    void testChangeName(){
        testPlayer.changeName("Travis Kelcee");
        assertEquals("Travis Kelcee", testPlayer.getName());
    }

    @Test
    void testAddToTeam(){
        testPlayer.addToTeam(t1);
        assertEquals("Baltimore Ravens", testPlayer.getTeamName());

    }

    @Test
    void testChangeTeam(){
        testPlayer.addToTeam(t1);
        assertEquals("Baltimore Ravens", testPlayer.getTeamName());
        testPlayer.changeTeam(t2);
        assertEquals("Chicago Bears", testPlayer.getTeamName());
    }
        
}
