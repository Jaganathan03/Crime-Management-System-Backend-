package com.hexaware.cms.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import com.hexaware.cms.dto.IncidentDetailsDTO;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.Incident.IncidentType;
import com.hexaware.cms.model.IncidentDetails;
import com.hexaware.cms.repository.IncidentDetailsRepository;
import com.hexaware.cms.repository.IncidentRepository;

public class IncidentDetailsServiceTest {

    @Mock
    private IncidentDetailsRepository incidentDetailsRepository;

    @Mock
    private IncidentRepository incidentRepository;

    @InjectMocks
    private IncidentDetailsServiceImpl incidentDetailsService;

    private Incident mockIncident;
    private IncidentDetails mockDetails;
    private IncidentDetailsDTO mockDTO;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);

        mockIncident = new Incident();
        mockIncident.setId(1);
        mockIncident.setTitle("Stolen Bike");
        mockIncident.setType(IncidentType.PETIT_LARCENY);

        mockDetails = new IncidentDetails();
        mockDetails.setId(1);
        mockDetails.setIncident(mockIncident);
        mockDetails.setPropertyDescription("Red Honda Activa");
        mockDetails.setEstimatedValue(800.00);

        mockDTO = new IncidentDetailsDTO();
        mockDTO.setIncidentId(1);
        mockDTO.setPropertyDescription("Red Honda Activa");
        mockDTO.setEstimatedValue(800.00);
    }

    // Test 1: Add incident details successfully
    @Test
    public void testAddIncidentDetails_Success() {
        when(incidentRepository.findById(1)).thenReturn(Optional.of(mockIncident));
        when(incidentDetailsRepository.save(any(IncidentDetails.class))).thenReturn(mockDetails);

        IncidentDetails result = incidentDetailsService.addIncidentDetails(mockDTO);

        assertNotNull(result);
        assertEquals("Red Honda Activa", result.getPropertyDescription());
        assertEquals(800.00, result.getEstimatedValue());
    }

    // Test 2: Add details with invalid incident id
    @Test
    public void testAddIncidentDetails_IncidentNotFound() {
        when(incidentRepository.findById(99)).thenReturn(Optional.empty());
        mockDTO.setIncidentId(99);

        assertThrows(RuntimeException.class, () -> {
            incidentDetailsService.addIncidentDetails(mockDTO);
        });
    }

    // Test 3: Get incident details by incident id
    @Test
    public void testGetIncidentDetailsByIncidentId_Success() {
        when(incidentDetailsRepository.findByIncidentId(1))
                .thenReturn(Optional.of(mockDetails));

        IncidentDetails result = incidentDetailsService.getIncidentDetailsByIncidentId(1);

        assertNotNull(result);
        assertEquals(1, result.getId());
    }

    // Test 4: Get details — incident not found
    @Test
    public void testGetIncidentDetailsByIncidentId_NotFound() {
        when(incidentDetailsRepository.findByIncidentId(99)).thenReturn(Optional.empty());

        assertThrows(RuntimeException.class, () -> {
            incidentDetailsService.getIncidentDetailsByIncidentId(99);
        });
    }

    // Test 5: Update incident details
    @Test
    public void testUpdateIncidentDetails_Success() {
        when(incidentDetailsRepository.findByIncidentId(1))
                .thenReturn(Optional.of(mockDetails));
        when(incidentDetailsRepository.save(any(IncidentDetails.class)))
                .thenReturn(mockDetails);

        mockDTO.setPropertyDescription("Blue Honda Activa");
        IncidentDetails result = incidentDetailsService.updateIncidentDetails(1, mockDTO);

        assertNotNull(result);
    }

}