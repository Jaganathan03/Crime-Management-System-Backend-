package com.hexaware.cms.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cms.dto.IncidentDetailsDTO;
import com.hexaware.cms.exception.ResourceNotFoundException;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.IncidentDetails;
import com.hexaware.cms.repository.IncidentDetailsRepository;
import com.hexaware.cms.repository.IncidentRepository;

@Service
public class IncidentDetailsServiceImpl implements IncidentDetailsService {

    @Autowired
    private IncidentDetailsRepository incidentDetailsRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Override
    public IncidentDetails addIncidentDetails(IncidentDetailsDTO dto) {
        // Fetch incident
        Incident incident = incidentRepository.findById(dto.getIncidentId())
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found with id: " + dto.getIncidentId()));

        // Map DTO to Entity
        IncidentDetails details = new IncidentDetails();
        details.setIncident(incident);
        details.setPropertyDescription(dto.getPropertyDescription());
        details.setEstimatedValue(dto.getEstimatedValue());
        details.setGraffitiImagePath(dto.getGraffitiImagePath());
        details.setAdditionalNotes(dto.getAdditionalNotes());

        return incidentDetailsRepository.save(details);
    }

    @Override
    public IncidentDetails getIncidentDetailsByIncidentId(int incidentId) {
        return incidentDetailsRepository.findByIncidentId(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Details not found for incident id: " + incidentId));
    }

    @Override
    public IncidentDetails updateIncidentDetails(int incidentId, IncidentDetailsDTO dto) {
        IncidentDetails details = incidentDetailsRepository.findByIncidentId(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Details not found for incident id: " + incidentId));

        details.setPropertyDescription(dto.getPropertyDescription());
        details.setEstimatedValue(dto.getEstimatedValue());
        details.setGraffitiImagePath(dto.getGraffitiImagePath());
        details.setAdditionalNotes(dto.getAdditionalNotes());

        return incidentDetailsRepository.save(details);
    }

}