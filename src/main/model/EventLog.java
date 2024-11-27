package model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

// Modeled from Alarm System https://github.students.cs.ubc.ca/CPSC210/AlarmSystem
// Represents event log of the program



public class EventLog implements Iterable<Event> {
	
	private static EventLog theLog;
	private Collection<Event> events;
	
	// constructs an EventLog
	private EventLog() {
		events = new ArrayList<Event>();
	}
	
	
     // EFFECTS: returns eventlog - creates one if there is not one already
	public static EventLog getInstance() {
		if (theLog == null)
			theLog = new EventLog();
		
		return theLog;
	}
	
	//MODIFIES: this
    //EFFECTS: adds event to events
	public void logEvent(Event e) {
		events.add(e);
	}
	
	//MODIFIES: this
    //EFFECTS: clears events
	public void clear() {
		events.clear();
		logEvent(new Event("Event log cleared."));
	}
	
	@Override
	public Iterator<Event> iterator() {
		return events.iterator();
	}
}
