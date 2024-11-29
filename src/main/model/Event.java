package model;

import java.util.Calendar;
import java.util.Date;

// Modeled from Alarm System https://github.students.cs.ubc.ca/CPSC210/AlarmSystem

// Represents a Team Maker event

public class Event {
    private static final int HASH_CONSTANT = 13;
    private Date dateLogged;
    private String description;


    // Creates event with given description desc, and current date/time stamp
    public Event(String description) {
        this.description = description;
        dateLogged = Calendar.getInstance().getTime();
    }


    // EFFECTS: returns the date/time of event
    public Date getDate() {
        return dateLogged;
    }

    // EFFECTS: returns description of event
    public String getDescription() {
        return description;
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

        return(this.dateLogged.equals(otherEvent.dateLogged) &&
                this.description.equals(otherEvent.description));
    }

    @Override
    public int hashCode() {
        return (HASH_CONSTANT * dateLogged.hashCode() + description.hashCode());
    }


    @Override
    public String toString() {
        return dateLogged.toString() + "\n" + description;
    }
}
