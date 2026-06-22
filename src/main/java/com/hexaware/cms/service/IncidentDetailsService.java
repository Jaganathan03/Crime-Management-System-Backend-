package com.hexaware.cms.service;

import com.hexaware.cms.dto.IncidentDetailsDTO;
import com.hexaware.cms.model.IncidentDetails;

public interface IncidentDetailsService {

    IncidentDetails addIncidentDetails(IncidentDetailsDTO incidentDetailsDTO);

    IncidentDetails getIncidentDetailsByIncidentId(int incidentId);

    IncidentDetails updateIncidentDetails(int incidentId, IncidentDetailsDTO incidentDetailsDTO);

}