package model;

import java.util.Calendar;
import java.util.Date;

// Modeled from Alarm System https://github.students.cs.ubc.ca/CPSC210/AlarmSystem

// Represents a Team Maker event

public class Event {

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



}
