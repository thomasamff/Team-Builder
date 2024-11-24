package model;

import java.util.Calendar;
import java.util.Date;

// Modeled from Alarm System https://github.students.cs.ubc.ca/CPSC210/AlarmSystem

// Represents a Team Maker event

public class Event {
    private static final int HASH_CONSTANT = 13;
    private Date logDate;
    private String desc;


    // Creates event with given description desc, and current date/time stamp
    public Event(String desc) {
        this.desc = desc;
        logDate = Calendar.getInstance().getTime();
    }


    // EFFECTS: returns the date/time of event
    public Date getDate() {
        return logDate;
    }

    // EFFECTS: returns description of event
    public String getDescription() {
        return desc;
    }


    @Override
    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        
        if (obj.getClass() != this.getClass()) {
            return false;
        }

        Event otherEvent = (Event) obj;

        return(this.logDate.equals(otherEvent.logDate) &&
                this.desc.equals(otherEvent.desc));
    }

    @Override
    public int hashCode() {
        return (HASH_CONSTANT * logDate.hashCode() + desc.hashCode());
    }


    @Override
    public String toString() {
        return logDate.toString() + "\n" + desc;
    }
}
