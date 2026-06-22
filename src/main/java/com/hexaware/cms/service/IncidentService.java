package com.hexaware.cms.service;

import java.util.List;

import com.hexaware.cms.dto.IncidentDTO;
import com.hexaware.cms.model.Incident;

public interface IncidentService {

    Incident createIncident(IncidentDTO incidentDTO);

    List<Incident> getIncidentsByUser(int userId);

    Incident getIncidentById(int incidentId);

    List<Incident> getAllIncidents();

    Incident assignOfficer(int incidentId, int officerId);

    Incident closeIncident(int incidentId, String remarks);

    Incident verifyIncident(int incidentId);

    String generateIncidentPdf(int incidentId);

}