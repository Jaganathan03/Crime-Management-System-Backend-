package com.hexaware.cms.service;

import java.util.List;

import com.hexaware.cms.dto.IncidentStatusHistoryDTO;
import com.hexaware.cms.model.IncidentStatusHistory;

public interface IncidentStatusHistoryService {

    IncidentStatusHistory addStatusHistory(IncidentStatusHistoryDTO dto);

    List<IncidentStatusHistory> getHistoryByIncident(int incidentId);

}