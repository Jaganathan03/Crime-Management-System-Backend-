package com.hexaware.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.hexaware.cms.dto.IncidentDetailsDTO;
import com.hexaware.cms.model.IncidentDetails;
import com.hexaware.cms.service.IncidentDetailsService;

@RestController
@RequestMapping("/api/incident-details")
public class IncidentDetailsController {

    @Autowired
    private IncidentDetailsService incidentDetailsService;

    // Save extra details when incident is created
    // POST /api/incident-details
    @PostMapping
    public ResponseEntity<IncidentDetails> addIncidentDetails(
            @Valid @RequestBody IncidentDetailsDTO incidentDetailsDTO) {
        IncidentDetails details = incidentDetailsService.addIncidentDetails(incidentDetailsDTO);
        return new ResponseEntity<>(details, HttpStatus.CREATED);
    }

    // Get details of a particular incident
    // GET /api/incident-details/incident/{incidentId}
    @GetMapping("/incident/{incidentId}")
    public ResponseEntity<IncidentDetails> getIncidentDetailsByIncidentId(
            @PathVariable int incidentId) {
        IncidentDetails details = incidentDetailsService.getIncidentDetailsByIncidentId(incidentId);
        return new ResponseEntity<>(details, HttpStatus.OK);
    }

    // Update details if citizen edits the incident
    // PUT /api/incident-details/incident/{incidentId}
    @PutMapping("/incident/{incidentId}")
    public ResponseEntity<IncidentDetails> updateIncidentDetails(
            @PathVariable int incidentId,
            @Valid @RequestBody IncidentDetailsDTO incidentDetailsDTO) {
        IncidentDetails details = incidentDetailsService.updateIncidentDetails(incidentId, incidentDetailsDTO);
        return new ResponseEntity<>(details, HttpStatus.OK);
    }

}