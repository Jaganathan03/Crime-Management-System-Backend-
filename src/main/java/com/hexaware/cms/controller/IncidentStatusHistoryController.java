package com.hexaware.cms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.hexaware.cms.dto.IncidentStatusHistoryDTO;
import com.hexaware.cms.model.IncidentStatusHistory;
import com.hexaware.cms.service.IncidentStatusHistoryService;

@RestController
@RequestMapping("/api/status-history")
public class IncidentStatusHistoryController {

    @Autowired
    private IncidentStatusHistoryService statusHistoryService;

    // Log a new status change
    // POST /api/status-history
    @PostMapping
    public ResponseEntity<IncidentStatusHistory> addStatusHistory(
            @Valid @RequestBody IncidentStatusHistoryDTO dto) {
        IncidentStatusHistory history = statusHistoryService.addStatusHistory(dto);
        return new ResponseEntity<>(history, HttpStatus.CREATED);
    }

    // Get full status timeline for an incident — used in "Track Progress"
    // GET /api/status-history/incident/{incidentId}
    @GetMapping("/incident/{incidentId}")
    public ResponseEntity<List<IncidentStatusHistory>> getHistoryByIncident(
            @PathVariable int incidentId) {
        List<IncidentStatusHistory> history = statusHistoryService.getHistoryByIncident(incidentId);
        return new ResponseEntity<>(history, HttpStatus.OK);
    }

}