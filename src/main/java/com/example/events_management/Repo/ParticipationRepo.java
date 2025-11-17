package com.example.events_management.Repo;

import com.example.events_management.entities.Participation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface ParticipationRepo extends JpaRepository<Participation, Long> {


    static void deleteParticipationByID() {
    }

    Optional<Participation> findByEvent_EventIdAndUser_UserId(long userId, long eventId);


    Optional<Participation> findByUser_UserIdAndEvent_EventDateAndEvent_EventTime(long userId, LocalDate eventDate, LocalTime eventTime);


}


