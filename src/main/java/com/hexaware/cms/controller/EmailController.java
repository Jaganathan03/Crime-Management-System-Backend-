package com.hexaware.cms.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

import com.hexaware.cms.dto.EmailLogDTO;
import com.hexaware.cms.service.EmailService;

@RestController
@RequestMapping("/api/emails")
public class EmailController {

    @Autowired
    private EmailService emailService;

    // Send email and log it
    // POST /api/emails/send
    @PostMapping("/send")
    public ResponseEntity<String> sendEmail(@Valid @RequestBody EmailLogDTO emailLogDTO) {
        emailService.sendEmail(emailLogDTO);
        return new ResponseEntity<>("Email sent successfully", HttpStatus.OK);
    }

}