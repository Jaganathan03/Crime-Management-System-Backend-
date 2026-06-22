package com.hexaware.cms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cms.model.Incident;
import com.hexaware.cms.model.Incident.IncidentStatus;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Integer> {

    // Get all incidents reported by a specific citizen
    List<Incident> findByReportedById(int userId);

    // Get all incidents assigned to a specific officer
    List<Incident> findByAssignedOfficerId(int officerId);

    // Get all incidents by status — used by Station Head
    List<Incident> findByStatus(IncidentStatus status);

    // Get all incidents by officer and status
    List<Incident> findByAssignedOfficerIdAndStatus(int officerId, IncidentStatus status);

    // Find incident by incident number — used for tracking
    Optional<Incident> findByIncidentNumber(String incidentNumber);

    // Check if incident number already exists
    boolean existsByIncidentNumber(String incidentNumber);

}