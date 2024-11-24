package model;

import java.util.Calendar;
import java.util.Date;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class TestEvent {

    private Event e;
    private Date d;
    


    @BeforeEach
    void runBefore() {
        e = new Event("Added Team to Team Maker");
        d = Calendar.getInstance().getTime();
    }

    @Test
    void testEvent() {
        assertEquals("Added Team to Team Maker", e.getDescription());
        assertEquals(d, e.getDate());
    }

    

}
