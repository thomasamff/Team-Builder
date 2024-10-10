package model;

import static org.junit.Assert.assertEquals;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;


public class TestPlayer {
    private Player testPlayer; 

    @BeforeEach
    void runBefore() {
        testPlayer = new Player("Zay Flowers");

    }

    @Test
    void testConstructor() {
        assertEquals("Zay Flowers", testPlayer.getName());
        

    }

    @Test
    void testChangeName(){
        testPlayer.changeName("Travis Kelcee");
        assertEquals("Travis Kelcee", testPlayer.getName());
    }

        
}
