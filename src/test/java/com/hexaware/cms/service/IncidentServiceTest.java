package com.hexaware.cms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.hexaware.cms.dto.IncidentDTO;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.Incident.IncidentStatus;
import com.hexaware.cms.model.Incident.IncidentType;
import com.hexaware.cms.model.Officer;
import com.hexaware.cms.model.User;
import com.hexaware.cms.model.User.Role;
import com.hexaware.cms.repository.IncidentRepository;
import com.hexaware.cms.repository.IncidentStatusHistoryRepository;
import com.hexaware.cms.repository.OfficerRepository;
import com.hexaware.cms.repository.UserRepository;

public class IncidentServiceTest {

    @Mock
    private IncidentRepository incidentRepository;

    @Mock
    private UserRepository userRepository;

    @Mock
    private OfficerRepository officerRepository;

    @Mock
    private IncidentStatusHistoryRepository statusHistoryRepository;

    @InjectMocks
    private IncidentServiceImpl incidentService;

    private User mockUser;
    private Officer mockOfficer;
    private Incident mockIncident;
    private IncidentDTO mockIncidentDTO;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        mockUser = new User();
        mockUser.setId(1);
        mockUser.setName("John Doe");
        mockUser.setEmail("john@example.com");
        mockUser.setRole(Role.CITIZEN);

        mockOfficer = new Officer();
        mockOfficer.setId(1);
        mockOfficer.setUser(mockUser);
        mockOfficer.setBadgeNumber("BDG001");
        mockOfficer.setActiveCaseCount(2);

        mockIncident = new Incident();
        mockIncident.setId(1);
        mockIncident.setIncidentNumber("INC-202406-00001");
        mockIncident.setReportedBy(mockUser);
        mockIncident.setType(IncidentType.LOST_PROPERTY);
        mockIncident.setStatus(IncidentStatus.INITIATED);
        mockIncident.setTitle("Lost Wallet");
        mockIncident.setDescription("Lost my wallet in the bus");
        mockIncident.setLocation("Chennai Central");
        mockIncident.setIncidentDate(LocalDate.now());

        mockIncidentDTO = new IncidentDTO();
        mockIncidentDTO.setReportedById(1);
        mockIncidentDTO.setType("LOST_PROPERTY");
        mockIncidentDTO.setTitle("Lost Wallet");
        mockIncidentDTO.setDescription("Lost my wallet in the bus");
        mockIncidentDTO.setLocation("Chennai Central");
        mockIncidentDTO.setIncidentDate(LocalDate.now());
    }

    // Test 1: Create incident successfully
    @Test
    public void testCreateIncident_Success() {
        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));
        when(incidentRepository.count()).thenReturn(0L);
        when(incidentRepository.save(any(Incident.class))).thenReturn(mockIncident);
        when(statusHistoryRepository.save(any())).thenReturn(null);

        Incident result = incidentService.createIncident(mockIncidentDTO);

        assertNotNull(result);
        assertEquals("Lost Wallet", result.getTitle());
        assertEquals(IncidentStatus.INITIATED, result.getStatus());
    }

    // Test 2: Create incident with invalid user
    @Test
    public void testCreateIncident_UserNotFound() {
        when(userRepository.findById(99)).thenReturn(Optional.empty());
        mockIncidentDTO.setReportedById(99);

        assertThrows(RuntimeException.class, () -> {
            incidentService.createIncident(mockIncidentDTO);
        });
    }

    // Test 3: Get incidents by user
    @Test
    public void testGetIncidentsByUser_Success() {
        when(incidentRepository.findByReportedById(1))
                .thenReturn(Arrays.asList(mockIncident));

        List<Incident> result = incidentService.getIncidentsByUser(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("Lost Wallet", result.get(0).getTitle());
    }

    // Test 4: Get incident by id successfully
    @Test
    public void testGetIncidentById_Success() {
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));

        Incident result = incidentService.getIncidentById(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
    }

    // Test 5: Get incident by id not found
    @Test
    public void testGetIncidentById_NotFound() {
        when(incidentRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            incidentService.getIncidentById(99);
        });
    }

    // Test 6: Get all incidents
    @Test
    public void testGetAllIncidents_Success() {
        when(incidentRepository.findAll()).thenReturn(Arrays.asList(mockIncident));

        List<Incident> result = incidentService.getAllIncidents();

        assertNotNull(result);
        assertEquals(1, result.size());
    }

    // Test 7: Assign officer to incident
    @Test
    public void testAssignOfficer_Success() {
        mockIncident.setStatus(IncidentStatus.INITIATED);
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));
        when(officerRepository.findById(1)).thenReturn(Optional.of(mockOfficer));
        when(incidentRepository.save(any(Incident.class))).thenReturn(mockIncident);
        when(officerRepository.save(any(Officer.class))).thenReturn(mockOfficer);
        when(statusHistoryRepository.save(any())).thenReturn(null);

        Incident result = incidentService.assignOfficer(1, 1);

        assertNotNull(result);
    }

    // Test 8: Assign officer — incident not found
    @Test
    public void testAssignOfficer_IncidentNotFound() {
        when(incidentRepository.findById(99)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            incidentService.assignOfficer(99, 1);
        });
    }

    // Test 9: Close incident successfully
    @Test
    public void testCloseIncident_Success() {
        mockIncident.setStatus(IncidentStatus.ACTIVE);
        mockIncident.setAssignedOfficer(mockOfficer);
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));
        when(incidentRepository.save(any(Incident.class))).thenReturn(mockIncident);
        when(statusHistoryRepository.save(any())).thenReturn(null);

        Incident result = incidentService.closeIncident(1, "Case resolved");

        assertNotNull(result);
    }

    // Test 10: Close incident that is not ACTIVE
    @Test
    public void testCloseIncident_NotActive() {
        mockIncident.setStatus(IncidentStatus.INITIATED);
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));

        assertThrows(RuntimeException.class, () -> {
            incidentService.closeIncident(1, "Case resolved");
        });
    }

    // Test 11: Verify incident successfully
    @Test
    public void testVerifyIncident_Success() {
        mockIncident.setStatus(IncidentStatus.CLOSED);
        mockIncident.setAssignedOfficer(mockOfficer);
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));
        when(incidentRepository.save(any(Incident.class))).thenReturn(mockIncident);
        when(officerRepository.save(any(Officer.class))).thenReturn(mockOfficer);
        when(statusHistoryRepository.save(any())).thenReturn(null);

        Incident result = incidentService.verifyIncident(1);

        assertNotNull(result);
    }

    // Test 12: Verify incident that is not CLOSED
    @Test
    public void testVerifyIncident_NotClosed() {
        mockIncident.setStatus(IncidentStatus.ACTIVE);
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));

        assertThrows(RuntimeException.class, () -> {
            incidentService.verifyIncident(1);
        });
    }

}