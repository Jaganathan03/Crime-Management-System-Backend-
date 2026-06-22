package com.hexaware.cms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cms.model.IncidentDetails;

@Repository
public interface IncidentDetailsRepository extends JpaRepository<IncidentDetails, Integer> {

    // Get details by incident id — used when viewing incident details
    Optional<IncidentDetails> findByIncidentId(int incidentId);

}