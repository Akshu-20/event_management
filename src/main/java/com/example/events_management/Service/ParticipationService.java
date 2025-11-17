package com.example.events_management.Service;

import ch.qos.logback.classic.spi.IThrowableProxy;
import com.example.events_management.Exception.*;
import com.example.events_management.Repo.CategoryRepo;
import com.example.events_management.Repo.EventRepo;
import com.example.events_management.Repo.ParticipationRepo;
import com.example.events_management.Repo.UserRepo;
import com.example.events_management.dto.EventRequest;
import com.example.events_management.dto.EventResponse;
import com.example.events_management.dto.ParticipationRequest;
import com.example.events_management.dto.ParticipationResponse;
import com.example.events_management.entities.Event;
import com.example.events_management.entities.Participation;
import com.example.events_management.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cglib.core.Local;
import org.springframework.stereotype.Service;

import java.lang.classfile.instruction.ThrowInstruction;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class ParticipationService {
    @Autowired
    public CategoryRepo categoryRepo;
    @Autowired
    public EventRepo eventRepo;
    @Autowired
    public UserRepo userRepo;
    @Autowired
    private ParticipationRepo participationRepo;


    public ParticipationResponse createParticipation(ParticipationRequest req) {
        Event event = eventRepo.findById(req.getEventId())
                .orElseThrow(() -> new EventNotFound("Event not found"));
        User user = userRepo.findById(req.getUserId())
                .orElseThrow(() -> new UserNotFound("User not found"));

        LocalDate eventdate = event.getEventDate();
        LocalTime eventtime = event.getEventTime();

        LocalDate currentdate = LocalDate.now();
        LocalTime currenttime = LocalTime.now();

        if ( currentdate.isEqual(eventdate) && currenttime.isAfter(eventtime) || currentdate.isEqual(eventdate) && currenttime.isAfter(eventtime.minusHours(4))) {
            throw new RegistrationsClosed("Sorry, registrations are closed");
        }

        if (participationRepo.findByEvent_EventIdAndUser_UserId(req.getEventId(), req.getUserId()).isPresent()) {
            throw new DuplicateParticipation("You are already participating");
        }
        if (participationRepo.findByUser_UserIdAndEvent_EventDateAndEvent_EventTime(req.getUserId(), eventdate, eventtime).isPresent()) {
            throw new TimeConflict("You have registered to a event at this time");
        }
        if(currentdate.isAfter(eventdate)) {
            throw new RegistrationsClosed("Sorry, event is already done");
        }

        Participation participation = new Participation();
        participation.setEvent(event);
        participation.setUser(user);
        participation.setJoinedAt(LocalDateTime.now());
        Participation savedParticipation = participationRepo.save(participation);

        ParticipationResponse participationResponse = new ParticipationResponse();
        participationResponse.setEventName(savedParticipation.getEvent().getEventName());
        participationResponse.setName(savedParticipation.getUser().getName());
        participationResponse.setTimestamp(savedParticipation.getJoinedAt());
        return participationResponse;
    }


    public ParticipationResponse getParticipationByID(long participationId) {
        Optional<Participation> participation = participationRepo.findById(participationId);
        if (participation.isPresent()) {
            Participation participation1 = participation.get();
            ParticipationResponse participationResponse = new ParticipationResponse();
            participationResponse.setTimestamp(participation1.getJoinedAt());
            if (participation1.getEvent() != null) {
                participationResponse.setEventName(participation1.getEvent().getEventName());
            } else {
                throw new EventNotFound("No Event is there");
            }
            if (participation1.getUser() != null) {
                participationResponse.setName(participation1.getUser().getName());
            } else {
                throw new UserNotFound("No User is there");
            }
            return participationResponse;
        }


        throw new CategoryNotFound("No Category found");
    }

    public List<ParticipationResponse> getAllParticipation() {

        return participationRepo.findAll().stream()
                .map(p -> new ParticipationResponse(p))
                .collect(Collectors.toList());
    }


    public String deleteParticipationByID(ParticipationRequest req) {
        Optional<Participation> p = participationRepo.findByEvent_EventIdAndUser_UserId(req.getEventId(), req.getUserId());

        if (p.isPresent()) {
            LocalDate eventDate = p.get().getEvent().getEventDate();
            LocalTime eventTime = p.get().getEvent().getEventTime();

            LocalDate currentDate = LocalDate.now();
            LocalTime currentTime = LocalTime.now();

            if (currentDate.isAfter(eventDate) ||
                    (currentDate.isEqual(eventDate) && currentTime.isAfter(eventTime.minusHours(4)))) {
                throw new RegistrationsClosed("Cannot cancel participation within 4 hours of event start or after event.");
            }

            participationRepo.delete(p.get());
            return "Successfully cancelled your participation.";
        } else {
            throw new ParticipationNotFound("No participation found.");
        }
    }


    public String deleteParicipationByEventId(ParticipationRequest req) {

        Event event = eventRepo.findById(req.getEventId())
                .orElseThrow(() -> new EventNotFound("Event not found with ID"));
        boolean isUserParticipated = eventRepo.existsById(req.getEventId());
        if (isUserParticipated) {
            throw new UserNotFound("User is already participated.SO you cannot register");

        } else {
            participationRepo.deleteById(req.getEventId());
        }

     return "Successfully deleted participation.";
    }
}


