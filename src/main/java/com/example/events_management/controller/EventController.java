package com.example.events_management.controller;


import com.example.events_management.dto.EventRequest;
import com.example.events_management.dto.EventResponse;
import com.example.events_management.entities.Event;
import com.example.events_management.Service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;

    @PostMapping("/create")
    public EventResponse createEvents(@RequestBody EventRequest eventRequest) {
        return eventService.createEvents(eventRequest);
    }

    @GetMapping
    public List<EventResponse> getEvents() {
        return eventService.getAllEvents();
    }

    @GetMapping("/{id}")
    public EventResponse getById(@PathVariable long id) {
        return eventService.getEventById(id);
    }

    @GetMapping("/city/{city}")
    public List<EventResponse> getBycity(@PathVariable String city) {
        return eventService.getEventsbyCity(city);
    }

    @GetMapping("/todayDate")
    public List<EventResponse> getTodaydate() {
        return eventService.getEventsByCurrentDate();
    }

    @GetMapping("/pastDate")
    public List<EventResponse> getPastEvents() {
        return eventService.getAllPastEvents();
    }

    @GetMapping("/futureDate")
    public List<EventResponse> getFutureEvents() {
        return eventService.getAllFutureEvents();
    }

    @DeleteMapping("/delete/{id}")
     public String deleteEvent(@PathVariable long id) {
        return eventService.deleteEventById(id);
    }

    @DeleteMapping("/deleteevent/{id}")
    public String deleteEventById(@PathVariable long id) {
        return eventService.deleteEvent(id);
    }



}


