package model;

import org.junit.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.Assert.assertEquals;

import java.util.ArrayList;

public class TestTeamsList {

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
            assertEquals("Undrafted", testTeamList.getTeamSpot(1));

        }

        @Test
        void testAddToList() {
            testTeamList.addToList(t1);
            assertEquals(2, testTeamList.getSize());
            assertEquals("Baltimore Ravens", testTeamList.getTeamSpot(2));
        }

    }

}
