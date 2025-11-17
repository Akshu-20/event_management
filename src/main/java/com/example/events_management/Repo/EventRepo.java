package com.example.events_management.Repo;

import com.example.events_management.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

public interface EventRepo extends JpaRepository<Event, Long> {

    Optional<Event> findByEventTime(LocalTime eventTime);

    List<Event> findByCityIgnoreCase(String city);

    List<Event> findEventsByEventDateBefore(LocalDate Date);
    List<Event> findEventsByEventDate(LocalDate Date);

    List<Event> findEventsByEventDateAfter(LocalDate Date);

   boolean existsByEventId(long eventId);



}

