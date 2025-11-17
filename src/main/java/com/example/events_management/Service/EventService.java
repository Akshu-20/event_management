package com.example.events_management.Service;

import com.example.events_management.Exception.EventNotFound;
import com.example.events_management.Exception.UserNotFound;
import com.example.events_management.Repo.CategoryRepo;
import com.example.events_management.Repo.ParticipationRepo;
import com.example.events_management.Repo.UserRepo;
import com.example.events_management.dto.EventRequest;
import com.example.events_management.dto.EventResponse;
import com.example.events_management.entities.Event;
import com.example.events_management.Repo.EventRepo;
import com.example.events_management.entities.Participation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class EventService {

    @Autowired
    public EventRepo eventRepo;

    @Autowired
    public CategoryRepo categoryRepo;
    @Autowired
    public UserRepo userRepo;

    @Autowired
    public ParticipationRepo participationRepo;

    public EventResponse createEvents(EventRequest req) {


        Event event = new Event();
        event.setEventName(req.getEventName());
        event.setEventDate(req.getEventDate());
        event.setEventTime(req.getEventTime());
        event.setDescription(req.getDescription());
        event.setLocation(req.getLocation());
        event.setCity(req.getCity());

        categoryRepo.findById(req.getCategoryId()).ifPresent(category -> event.setCategory(category));
        userRepo.findById(req.getUserId()).ifPresent(user -> event.setOwner(user));
        Event eventSaved = eventRepo.saveAndFlush(event);


        EventResponse response = new EventResponse();
        response.setEventName(eventSaved.getEventName());
        response.setEventDate(eventSaved.getEventDate());
        response.setEventTime(eventSaved.getEventTime());
        response.setDescription(eventSaved.getDescription());
        response.setLocation(eventSaved.getLocation());
        response.setCity(eventSaved.getCity());
        response.setCategoryName(eventSaved.getCategory().getCategoryName());
        response.setName(eventSaved.getOwner().getName());


        return  response;




    }

    public EventResponse getEventById(long eventId) {
        Optional<Event> event = eventRepo.findById(eventId);
        if (event.isPresent()) {
            Event e = event.get();
            EventResponse response = new EventResponse();
            response.setEventName(e.getEventName());
            response.setEventDate(e.getEventDate());
            response.setEventTime(e.getEventTime());
            response.setLocation(e.getLocation());
            response.setDescription(e.getDescription());
            response.setCity(e.getCity());
            if (e.getCategory() != null) {
                response.setCategoryName(e.getCategory().getCategoryName());
            } else {
                response.setCategoryName("No category assigned");
            }
            if (e.getOwner() != null) {
                response.setName(e.getOwner().getName());
            }
            else{
                response.setName("No user assigned");
            }
            return response;
        }

        throw new RuntimeException("Event not found");

    }

    public List<EventResponse> getAllEvents() {
        List<Event> events = eventRepo.findAll();
        List<EventResponse> responses = new ArrayList<>();

        for (Event event : events) {
            EventResponse response = new EventResponse();
            response.setEventName(event.getEventName());
            response.setEventDate(event.getEventDate());
            response.setEventTime(event.getEventTime());
            response.setDescription(event.getDescription());
            response.setLocation(event.getLocation());
            response.setCity(event.getCity());

            if (event.getCategory() != null) {
                response.setCategoryName(event.getCategory().getCategoryName());
            } else {
                throw new EventNotFound("No category assigned");
            }
            if (event.getOwner() != null) {
                response.setName(event.getOwner().getName());
            }
            else{
                throw new UserNotFound("No user assigned");
            }

            responses.add(response);
        }

        return responses;
    }

    public List<EventResponse> getEventsbyCity(String city) {
        List<Event> events = eventRepo.findByCityIgnoreCase(city);
        if (events.isEmpty()) {
            throw new EventNotFound("No events found in this city");
        }

        List<EventResponse> responses = new ArrayList<>();
        for (Event event : events) {
            EventResponse response = new EventResponse();
            response.setEventName(event.getEventName());
            response.setEventDate(event.getEventDate());
            response.setEventTime(event.getEventTime());
            response.setDescription(event.getDescription());
            response.setLocation(event.getLocation());

            if (event.getCategory() != null) {
                response.setCategoryName(event.getCategory().getCategoryName());
            } else {
                response.setCategoryName("Uncategorized");
            }

            responses.add(response);
        }
        return responses;
    }


    public List<EventResponse> getAllPastEvents() {

        LocalDate PastEvent= LocalDate.now();
        List<Event> events = eventRepo.findEventsByEventDateBefore(PastEvent);
        if (events.isEmpty()) {
            throw new EventNotFound("No events found in past");
        }
        List<EventResponse> responses = new ArrayList<>();
        for (Event event : events) {
            EventResponse response = new EventResponse();
            response.setEventName(event.getEventName());
            response.setEventDate(event.getEventDate());
            response.setEventTime(event.getEventTime());
            response.setDescription(event.getDescription());
            response.setLocation(event.getLocation());
            response.setCity(event.getCity());
            if (event.getCategory() != null) {
                response.setCategoryName(event.getCategory().getCategoryName());
            }
            else{
                response.setCategoryName("Uncategorized");
            }
            responses.add(response);
        }
        return responses;

    }

    public List<EventResponse> getEventsByCurrentDate() {
        LocalDate Todaydate = LocalDate.now();
        List<Event> events = eventRepo.findEventsByEventDate(Todaydate);
        if (events.isEmpty()) {
            throw new EventNotFound("No events found in this date");
        }
        List<EventResponse> responses = new ArrayList<>();
        for (Event event : events) {
            EventResponse response = new EventResponse();
            response.setEventName(event.getEventName());
            response.setEventDate(event.getEventDate());
            response.setEventTime(event.getEventTime());
            response.setDescription(event.getDescription());
            response.setLocation(event.getLocation());
            response.setCity(event.getCity());
            if (event.getCategory() != null) {
                response.setCategoryName(event.getCategory().getCategoryName());
            }
            else{
                response.setCategoryName("Uncategorized");
            }
            responses.add(response);
        }
        return responses;

    }

    public List<EventResponse> getAllFutureEvents() {

        LocalDate FutureEvent= LocalDate.now();
        List<Event> events = eventRepo.findEventsByEventDateAfter(FutureEvent);
        if (events.isEmpty()) {
            throw new EventNotFound("No events found in past");
        }
        List<EventResponse> responses = new ArrayList<>();
        for (Event event : events) {
            EventResponse response = new EventResponse();
            response.setEventName(event.getEventName());
            response.setEventDate(event.getEventDate());
            response.setEventTime(event.getEventTime());
            response.setDescription(event.getDescription());
            response.setLocation(event.getLocation());
            response.setCity(event.getCity());
            if (event.getCategory() != null) {
                response.setCategoryName(event.getCategory().getCategoryName());
            }
            else{
                response.setCategoryName("Uncategorized");
            }
            if (event.getOwner() != null) {
                response.setName(event.getOwner().getName());

            }
            responses.add(response);
        }
        return responses;

    }

    public String deleteEventById(Long eventId) {
        Event event = eventRepo.findById(eventId)
                .orElseThrow(() -> new EventNotFound("Event not found with ID"));
        Participation participation = new Participation();

        boolean hasParticipation = eventRepo.existsByEventId(eventId);
        if (hasParticipation) {
            throw new EventNotFound("Event already exists and user already registered");

        }
        eventRepo.delete(event);


        return "You have successfully deleted this event";
    }


    public String deleteEvent(Long eventId) {
        Event event= eventRepo.findById(eventId)
                .orElseThrow(() -> new EventNotFound("Event not found with ID"));

        eventRepo.deleteById(eventId);
        return "You have successfully deleted this event";

    }



    }












