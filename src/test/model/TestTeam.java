package model;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestTeam {
    private Team testTeam;
    
    @BeforeEach
    void runBefore() {
        testTeam = new Team("Ravens");
    }

    @Test
    void testConstructor() {
        assertEquals("Ravens", testTeam.getTeam());

    }

    @Test
    void testChangeName() {
        testTeam.changeTeamName("Chiefs");
        assertEquals("Chiefs", testTeam.getTeam());

    }
}
