package model;

import java.util.Calendar;
import java.util.Date;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TestEvent {

    private Event e;
    private Date d;
    

    /* NOTE: tests will fail if the time that line (1) and (2)
     * are executed at different times
     */


    @BeforeEach
    void runBefore() {
        e = new Event("Added Team to Team Maker"); //(1)
        d = Calendar.getInstance().getTime();           //(2)
    }

    @Test
    void testEvent() {
        assertEquals("Added Team to Team Maker", e.getDescription());
        assertEquals(d, e.getDate());
    }

    @Test
    void testToString() {
        assertEquals(d.toString() + "\n" + "Added Team to Team Maker", e.toString());
    }

    

}
