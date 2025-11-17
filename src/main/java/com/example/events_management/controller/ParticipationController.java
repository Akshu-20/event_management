package com.example.events_management.controller;

import com.example.events_management.Service.ParticipationService;
import com.example.events_management.dto.ParticipationRequest;
import com.example.events_management.dto.ParticipationResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/participate")
public class ParticipationController {
    @Autowired
   public ParticipationService participationService;

    @PostMapping("/create")
    public ParticipationResponse createParticipation(@RequestBody ParticipationRequest participationRequest) {
        return participationService.createParticipation(participationRequest);
    }

    @GetMapping
    public List<ParticipationResponse> getAllParticipation() {
        return participationService.getAllParticipation();
    }

    @GetMapping("/{id}")
    public ParticipationResponse getParticipationById(@PathVariable long id) {
        return participationService.getParticipationByID(id);
    }

    @DeleteMapping("/cancel")
    public ResponseEntity<String> cancelParticipation(@RequestBody ParticipationRequest participationRequest) {
        String message= participationService.deleteParticipationByID(participationRequest);
        return ResponseEntity.ok(message);
    }



}
