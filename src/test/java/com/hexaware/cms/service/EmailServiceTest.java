package com.hexaware.cms.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.hexaware.cms.dto.EmailLogDTO;
import com.hexaware.cms.model.EmailLog;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.User;
import com.hexaware.cms.model.User.Role;
import com.hexaware.cms.repository.EmailLogRepository;
import com.hexaware.cms.repository.IncidentRepository;
import com.hexaware.cms.repository.UserRepository;

public class EmailServiceTest {

    @Mock
    private EmailLogRepository emailLogRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private IncidentRepository incidentRepository;

    @InjectMocks
    private EmailServiceImpl emailService;

    private User mockUser;
    private Incident mockIncident;
    private EmailLog mockEmailLog;
    private EmailLogDTO mockDTO;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        mockUser = new User();
        mockUser.setId(1);
        mockUser.setName("John Doe");
        mockUser.setEmail("john@example.com");
        mockUser.setRole(Role.CITIZEN);

        mockIncident = new Incident();
        mockIncident.setId(1);
        mockIncident.setTitle("Lost Wallet");

        mockEmailLog = new EmailLog();
        mockEmailLog.setId(1);
        mockEmailLog.setUser(mockUser);
        mockEmailLog.setIncident(mockIncident);
        mockEmailLog.setEmailTo("john@example.com");
        mockEmailLog.setSubject("Incident Created");
        mockEmailLog.setType(EmailLog.EmailType.INCIDENT_CREATED);
        mockEmailLog.setStatus(EmailLog.EmailStatus.SENT);

        mockDTO = new EmailLogDTO();
        mockDTO.setUserId(1);
        mockDTO.setIncidentId(1);
        mockDTO.setEmailTo("john@example.com");
        mockDTO.setSubject("Incident Created");
        mockDTO.setType("INCIDENT_CREATED");
    }

    // Test 1: Send email successfully
    @Test
    public void testSendEmail_Success() {
        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));
        when(emailLogRepository.save(any(EmailLog.class))).thenReturn(mockEmailLog);

        boolean result = emailService.sendEmail(mockDTO);

        assertTrue(result);
    }

    // Test 2: Send email — user not found
    @Test
    public void testSendEmail_UserNotFound() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());
        mockDTO.setUserId(99);

        assertThrows(RuntimeException.class, () -> {
            emailService.sendEmail(mockDTO);
        });
    }

    // Test 3: Send email without incident (LOGIN_ALERT type)
    @Test
    public void testSendEmail_WithoutIncident() {
        mockDTO.setIncidentId(0);
        mockDTO.setType("LOGIN_ALERT");
        mockDTO.setSubject("New login detected");

        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));
        when(emailLogRepository.save(any(EmailLog.class))).thenReturn(mockEmailLog);

        boolean result = emailService.sendEmail(mockDTO);

        assertTrue(result);
    }

}
