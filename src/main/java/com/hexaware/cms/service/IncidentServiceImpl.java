package com.hexaware.cms.service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.hexaware.cms.dto.IncidentDTO;
import com.hexaware.cms.exception.InvalidStatusTransitionException;
import com.hexaware.cms.exception.ResourceNotFoundException;
import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.Incident.IncidentStatus;
import com.hexaware.cms.model.Incident.IncidentType;
import com.hexaware.cms.model.IncidentStatusHistory;
import com.hexaware.cms.model.Officer;
import com.hexaware.cms.model.User;
import com.hexaware.cms.repository.IncidentRepository;
import com.hexaware.cms.repository.IncidentStatusHistoryRepository;
import com.hexaware.cms.repository.OfficerRepository;
import com.hexaware.cms.repository.UserRepository;

@Service
public class IncidentServiceImpl implements IncidentService {

    @Autowired
    private IncidentRepository incidentRepository;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private OfficerRepository officerRepository;

    @Autowired
    private IncidentStatusHistoryRepository statusHistoryRepository;

    @Override
    public Incident createIncident(IncidentDTO incidentDTO) {
        // Fetch citizen who is reporting
        User reportedBy = userRepository.findById(incidentDTO.getReportedById())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + incidentDTO.getReportedById()));

        // Generate unique incident number e.g. INC-202406-00001
        String incidentNumber = generateIncidentNumber();

        // Map DTO to Entity
        Incident incident = new Incident();
        incident.setIncidentNumber(incidentNumber);
        incident.setReportedBy(reportedBy);
        incident.setType(IncidentType.valueOf(incidentDTO.getType()));
        incident.setStatus(IncidentStatus.INITIATED);
        incident.setTitle(incidentDTO.getTitle());
        incident.setDescription(incidentDTO.getDescription());
        incident.setLocation(incidentDTO.getLocation());
        incident.setIncidentDate(incidentDTO.getIncidentDate());

        Incident saved = incidentRepository.save(incident);

        // Log initial status history
        IncidentStatusHistory history = new IncidentStatusHistory();
        history.setIncident(saved);
        history.setChangedBy(reportedBy);
        history.setOldStatus("NONE");
        history.setNewStatus("INITIATED");
        history.setRemarks("Incident created");
        statusHistoryRepository.save(history);

        return saved;
    }

    @Override
    public List<Incident> getIncidentsByUser(int userId) {
        return incidentRepository.findByReportedById(userId);
    }

    @Override
    public Incident getIncidentById(int incidentId) {
        return incidentRepository.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found with id: " + incidentId));
    }

    @Override
    public List<Incident> getAllIncidents() {
        return incidentRepository.findAll();
    }

    @Override
    public Incident assignOfficer(int incidentId, int officerId) {
        // Fetch incident
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found with id: " + incidentId));

        // Fetch officer
        Officer officer = officerRepository.findById(officerId)
                .orElseThrow(() -> new ResourceNotFoundException("Officer not found with id: " + officerId));

        // Save old status for history
        String oldStatus = incident.getStatus().name();

        // Assign officer and change status to ACTIVE
        incident.setAssignedOfficer(officer);
        incident.setStatus(IncidentStatus.ACTIVE);
        Incident updated = incidentRepository.save(incident);

        // Update officer active case count
        officer.setActiveCaseCount(officer.getActiveCaseCount() + 1);
        officerRepository.save(officer);

        // Log status change
        IncidentStatusHistory history = new IncidentStatusHistory();
        history.setIncident(updated);
        history.setChangedBy(officer.getUser());
        history.setOldStatus(oldStatus);
        history.setNewStatus("ACTIVE");
        history.setRemarks("Officer assigned: " + officer.getBadgeNumber());
        statusHistoryRepository.save(history);

        return updated;
    }

    @Override
    public Incident closeIncident(int incidentId, String remarks) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found with id: " + incidentId));

        if (incident.getStatus() != IncidentStatus.ACTIVE) {
            throw new InvalidStatusTransitionException("Only ACTIVE incidents can be closed");
        }

        String oldStatus = incident.getStatus().name();
        incident.setStatus(IncidentStatus.CLOSED);
        Incident updated = incidentRepository.save(incident);

        // Log status change
        IncidentStatusHistory history = new IncidentStatusHistory();
        history.setIncident(updated);
        history.setChangedBy(incident.getAssignedOfficer().getUser());
        history.setOldStatus(oldStatus);
        history.setNewStatus("CLOSED");
        history.setRemarks(remarks);
        statusHistoryRepository.save(history);

        return updated;
    }

    @Override
    public Incident verifyIncident(int incidentId) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found with id: " + incidentId));

        if (incident.getStatus() != IncidentStatus.CLOSED) {
            throw new InvalidStatusTransitionException("Only CLOSED incidents can be verified");
        }

        String oldStatus = incident.getStatus().name();
        incident.setStatus(IncidentStatus.VERIFIED);
        Incident updated = incidentRepository.save(incident);

        // Decrease officer active case count
        Officer officer = incident.getAssignedOfficer();
        officer.setActiveCaseCount(Math.max(officer.getActiveCaseCount() - 1, 0));
        officerRepository.save(officer);

        // Log status change
        IncidentStatusHistory history = new IncidentStatusHistory();
        history.setIncident(updated);
        history.setChangedBy(incident.getReportedBy());
        history.setOldStatus(oldStatus);
        history.setNewStatus("VERIFIED");
        history.setRemarks("Case verified by Station Head");
        statusHistoryRepository.save(history);

        return updated;
    }

    @Override
    public String generateIncidentPdf(int incidentId) {
        Incident incident = incidentRepository.findById(incidentId)
                .orElseThrow(() -> new ResourceNotFoundException("Incident not found with id: " + incidentId));
        // TODO: Use iText or Apache PDFBox to generate PDF
        // Return the file path where PDF is saved
        String pdfPath = "pdfs/" + incident.getIncidentNumber() + ".pdf";
        incident.setPdfPath(pdfPath);
        incidentRepository.save(incident);
        return pdfPath;
    }

    // Helper: Generate unique incident number INC-YYYYMM-XXXXX
    private String generateIncidentNumber() {
        String prefix = "INC-" + LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyyMM")) + "-";
        long count = incidentRepository.count() + 1;
        return prefix + String.format("%05d", count);
    }

}