package com.hexaware.cms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cms.dto.EmailLogDTO;
import com.hexaware.cms.exception.ResourceNotFoundException;
import com.hexaware.cms.model.EmailLog;
import com.hexaware.cms.model.EmailLog.EmailStatus;
import com.hexaware.cms.model.EmailLog.EmailType;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.User;
import com.hexaware.cms.repository.EmailLogRepository;
import com.hexaware.cms.repository.IncidentRepository;
import com.hexaware.cms.repository.UserRepository;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private EmailLogRepository emailLogRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Override
    public boolean sendEmail(EmailLogDTO dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + dto.getUserId()));

        Incident incident = null;
        if (dto.getIncidentId() > 0) {
            incident = incidentRepository.findById(dto.getIncidentId()).orElse(null);
        }

        // TODO: Configure JavaMailSender in application.properties
        // TODO: Build email content based on type and send via JavaMailSender
        // For now we log the email
        System.out.println("Sending email to: " + dto.getEmailTo()
                + " | Type: " + dto.getType()
                + " | Subject: " + dto.getSubject());

        // Save email log to DB
        EmailLog emailLog = new EmailLog();
        emailLog.setUser(user);
        emailLog.setIncident(incident);
        emailLog.setEmailTo(dto.getEmailTo());
        emailLog.setSubject(dto.getSubject());
        emailLog.setType(EmailType.valueOf(dto.getType()));
        emailLog.setStatus(EmailStatus.SENT);

        emailLogRepository.save(emailLog);
        return true;
    }

}