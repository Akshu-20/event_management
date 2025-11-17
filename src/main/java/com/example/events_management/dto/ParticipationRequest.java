package com.example.events_management.dto;

import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalTime;

public class ParticipationRequest {

    private long userId;
    private long eventId;



    public long getUserId() {
        return userId;
    }

    public void setUserId(long userId) {
        this.userId = userId;
    }

    public long getEventId() {
        return eventId;
    }

    public void setEventId(long eventId) {
        this.eventId = eventId;
    }


}
