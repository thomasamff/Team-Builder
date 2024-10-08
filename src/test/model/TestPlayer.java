package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestPlayer {
    private Player testPlayer; 
    @BeforeEach
    void runBefore() {
        testPlayer = new Player("Zay Flowers", "Ravens");
    }

    @Test
    void testConstructor() {
        assertEquals("Zay Flowers", testPlayer.getName());
        assertEquals("Ravens", testPlayer.getTeam());
    }

    @Test
    void testChangeName(){
        testPlayer.changeName("Travis Kelcee");
        assertEquals("Travis Kelcee", testPlayer.getName());
    }

    @Test
    void testChangeTeam(){
        testPlayer.changeTeam("Kansas City");
        assertEquals("Kansas City", testPlayer.getTeam());
    }
}
