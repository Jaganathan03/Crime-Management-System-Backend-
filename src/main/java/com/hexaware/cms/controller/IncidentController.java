package com.hexaware.cms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.hexaware.cms.dto.IncidentDTO;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.service.IncidentService;

@RestController
@RequestMapping("/api/incidents")
public class IncidentController {

    @Autowired
    private IncidentService incidentService;

    // Citizen creates a new incident
    // POST /api/incidents
    @PostMapping
    public ResponseEntity<Incident> createIncident(@Valid @RequestBody IncidentDTO incidentDTO) {
        Incident incident = incidentService.createIncident(incidentDTO);
        return new ResponseEntity<>(incident, HttpStatus.CREATED);
    }

    // Citizen views all their own incidents
    // GET /api/incidents/user/{userId}
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<Incident>> getIncidentsByUser(@PathVariable int userId) {
        List<Incident> incidents = incidentService.getIncidentsByUser(userId);
        return new ResponseEntity<>(incidents, HttpStatus.OK);
    }

    // View a single incident's details
    // GET /api/incidents/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Incident> getIncidentById(@PathVariable int id) {
        Incident incident = incidentService.getIncidentById(id);
        return new ResponseEntity<>(incident, HttpStatus.OK);
    }

    // Station Head views all incidents
    // GET /api/incidents
    @GetMapping
    public ResponseEntity<List<Incident>> getAllIncidents() {
        List<Incident> incidents = incidentService.getAllIncidents();
        return new ResponseEntity<>(incidents, HttpStatus.OK);
    }

    // Station Head assigns an officer to an incident
    // PUT /api/incidents/{id}/assign?officerId=xxx
    @PutMapping("/{id}/assign")
    public ResponseEntity<Incident> assignOfficer(@PathVariable int id,
                                                   @RequestParam int officerId) {
        Incident incident = incidentService.assignOfficer(id, officerId);
        return new ResponseEntity<>(incident, HttpStatus.OK);
    }

    // Officer closes an incident
    // PUT /api/incidents/{id}/close?remarks=xxx
    @PutMapping("/{id}/close")
    public ResponseEntity<Incident> closeIncident(@PathVariable int id,
                                                   @RequestParam String remarks) {
        Incident incident = incidentService.closeIncident(id, remarks);
        return new ResponseEntity<>(incident, HttpStatus.OK);
    }

    // Station Head verifies a closed incident
    // PUT /api/incidents/{id}/verify
    @PutMapping("/{id}/verify")
    public ResponseEntity<Incident> verifyIncident(@PathVariable int id) {
        Incident incident = incidentService.verifyIncident(id);
        return new ResponseEntity<>(incident, HttpStatus.OK);
    }

    // Generate and download incident PDF
    // GET /api/incidents/{id}/pdf
    @GetMapping("/{id}/pdf")
    public ResponseEntity<String> generateIncidentPdf(@PathVariable int id) {
        String pdfPath = incidentService.generateIncidentPdf(id);
        return new ResponseEntity<>(pdfPath, HttpStatus.OK);
    }

}