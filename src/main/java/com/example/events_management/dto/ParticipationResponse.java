package com.example.events_management.dto;

import com.example.events_management.entities.Participation;

import java.time.Instant;
import java.time.LocalDateTime;

public class ParticipationResponse {

    private String eventName;
    private String name;
    private LocalDateTime timestamp;

    public ParticipationResponse(String eventName, String name, LocalDateTime timestamp) {
        this.eventName = eventName;
        this.name = name;
        this.timestamp = timestamp;
    }
    public ParticipationResponse() {

    }

    public ParticipationResponse(Participation participation) {
        this.eventName = participation.getEvent().getEventName();
        this.name = participation.getUser().getName();
        this.timestamp = participation.getJoinedAt();
    }

    public String getEventName() {
        return eventName;
    }

    public void setEventName(String eventName) {
        this.eventName = eventName;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}

