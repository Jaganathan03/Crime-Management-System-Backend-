package com.hexaware.cms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.hexaware.cms.dto.IncidentStatusHistoryDTO;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.IncidentStatusHistory;
import com.hexaware.cms.model.User;
import com.hexaware.cms.model.User.Role;
import com.hexaware.cms.repository.IncidentRepository;
import com.hexaware.cms.repository.IncidentStatusHistoryRepository;
import com.hexaware.cms.repository.UserRepository;

public class IncidentStatusHistoryServiceTest {

    @Mock
    private IncidentStatusHistoryRepository statusHistoryRepository;

    @Mock
    private IncidentRepository incidentRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private IncidentStatusHistoryServiceImpl statusHistoryService;

    private Incident mockIncident;
    private User mockUser;
    private IncidentStatusHistory mockHistory;
    private IncidentStatusHistoryDTO mockDTO;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        mockUser = new User();
        mockUser.setId(1);
        mockUser.setName("Station Head");
        mockUser.setRole(Role.STATION_HEAD);

        mockIncident = new Incident();
        mockIncident.setId(1);
        mockIncident.setTitle("Lost Wallet");

        mockHistory = new IncidentStatusHistory();
        mockHistory.setId(1);
        mockHistory.setIncident(mockIncident);
        mockHistory.setChangedBy(mockUser);
        mockHistory.setOldStatus("INITIATED");
        mockHistory.setNewStatus("ACTIVE");
        mockHistory.setRemarks("Officer assigned");

        mockDTO = new IncidentStatusHistoryDTO();
        mockDTO.setIncidentId(1);
        mockDTO.setChangedById(1);
        mockDTO.setOldStatus("INITIATED");
        mockDTO.setNewStatus("ACTIVE");
        mockDTO.setRemarks("Officer assigned");
    }

    // Test 1: Add status history successfully
    @Test
    public void testAddStatusHistory_Success() {
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));
        when(userRepository.findById(1)).thenReturn(Optional.of(mockUser));
        when(statusHistoryRepository.save(any(IncidentStatusHistory.class)))
                .thenReturn(mockHistory);

        IncidentStatusHistory result = statusHistoryService.addStatusHistory(mockDTO);

        assertNotNull(result);
        assertEquals("INITIATED", result.getOldStatus());
        assertEquals("ACTIVE", result.getNewStatus());
    }

    // Test 2: Add status history — incident not found
    @Test
    public void testAddStatusHistory_IncidentNotFound() {
        when(incidentRepository.findById(99)).thenReturn(Optional.empty());
        mockDTO.setIncidentId(99);

        assertThrows(RuntimeException.class, () -> {
            statusHistoryService.addStatusHistory(mockDTO);
        });
    }

    // Test 3: Add status history — user not found
    @Test
    public void testAddStatusHistory_UserNotFound() {
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));
        when(userRepository.findById(99)).thenReturn(Optional.empty());
        mockDTO.setChangedById(99);

        assertThrows(RuntimeException.class, () -> {
            statusHistoryService.addStatusHistory(mockDTO);
        });
    }

    // Test 4: Get history by incident id
    @Test
    public void testGetHistoryByIncident_Success() {
        when(statusHistoryRepository.findByIncidentIdOrderByChangedAtDesc(1))
                .thenReturn(Arrays.asList(mockHistory));

        List<IncidentStatusHistory> result = statusHistoryService.getHistoryByIncident(1);

        assertNotNull(result);
        assertEquals(1, result.size());
        assertEquals("ACTIVE", result.get(0).getNewStatus());
    }

    // Test 5: Get history — empty list
    @Test
    public void testGetHistoryByIncident_EmptyList() {
        when(statusHistoryRepository.findByIncidentIdOrderByChangedAtDesc(99))
                .thenReturn(Arrays.asList());

        List<IncidentStatusHistory> result = statusHistoryService.getHistoryByIncident(99);

        assertNotNull(result);
        assertEquals(0, result.size());
    }

}