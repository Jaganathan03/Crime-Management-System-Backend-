package com.hexaware.cms.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cms.dto.IncidentStatusHistoryDTO;
import com.hexaware.cms.exception.ResourceNotFoundException;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.IncidentStatusHistory;
import com.hexaware.cms.model.User;
import com.hexaware.cms.repository.IncidentRepository;
import com.hexaware.cms.repository.IncidentStatusHistoryRepository;
import com.hexaware.cms.repository.UserRepository;

@Service
public class IncidentStatusHistoryServiceImpl implements IncidentStatusHistoryService {

    @Autowired
    private IncidentStatusHistoryRepository statusHistoryRepository;

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private UserRepository userRepository;

    @Override
    public IncidentStatusHistory addStatusHistory(IncidentStatusHistoryDTO dto) {
        Incident incident = incidentRepository.findById(dto.getIncidentId())
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found with id: " + dto.getIncidentId()));

        User changedBy = userRepository.findById(dto.getChangedById())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + dto.getChangedById()));

        IncidentStatusHistory history = new IncidentStatusHistory();
        history.setIncident(incident);
        history.setChangedBy(changedBy);
        history.setOldStatus(dto.getOldStatus());
        history.setNewStatus(dto.getNewStatus());
        history.setRemarks(dto.getRemarks());

        return statusHistoryRepository.save(history);
    }

    @Override
    public List<IncidentStatusHistory> getHistoryByIncident(int incidentId) {
        return statusHistoryRepository.findByIncidentIdOrderByChangedAtDesc(incidentId);
    }

}