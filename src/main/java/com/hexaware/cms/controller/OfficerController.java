package com.hexaware.cms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.hexaware.cms.dto.OfficerDTO;
import com.hexaware.cms.model.Officer;
import com.hexaware.cms.service.OfficerService;

@RestController
@RequestMapping("/api/officers")
public class OfficerController {

    @Autowired
    private OfficerService officerService;

    // Station Head adds a new officer
    // POST /api/officers
    @PostMapping
    public ResponseEntity<Officer> addOfficer(@Valid @RequestBody OfficerDTO officerDTO) {
        Officer officer = officerService.addOfficer(officerDTO);
        return new ResponseEntity<>(officer, HttpStatus.CREATED);
    }

    // Station Head removes an officer
    // DELETE /api/officers/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<String> removeOfficer(@PathVariable int id) {
        officerService.removeOfficer(id);
        return new ResponseEntity<>("Officer removed successfully", HttpStatus.OK);
    }

    // View all officers (with active case count)
    // GET /api/officers
    @GetMapping
    public ResponseEntity<List<Officer>> getAllOfficers() {
        List<Officer> officers = officerService.getAllOfficers();
        return new ResponseEntity<>(officers, HttpStatus.OK);
    }

    // View a single officer's details
    // GET /api/officers/{id}
    @GetMapping("/{id}")
    public ResponseEntity<Officer> getOfficerById(@PathVariable int id) {
        Officer officer = officerService.getOfficerById(id);
        return new ResponseEntity<>(officer, HttpStatus.OK);
    }

    // Get officer with least active cases (for smart assignment)
    // GET /api/officers/least-cases
    @GetMapping("/least-cases")
    public ResponseEntity<Officer> getOfficerWithLeastCases() {
        Officer officer = officerService.getOfficerWithLeastCases();
        return new ResponseEntity<>(officer, HttpStatus.OK);
    }

}