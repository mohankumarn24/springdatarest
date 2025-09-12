package com.bharath.eventmanagement.entities;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Set;

public class Event extends AbstractEntity {

	private String name;

	private String description;

	private ZonedDateTime startTime;

	private ZonedDateTime endTime;

	private ZoneId zoneId;

	private Boolean started;

	private Organizer organizer;

	private Set<Participant> participants;

	private Venue venue;
}
