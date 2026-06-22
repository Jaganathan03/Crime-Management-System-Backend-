package com.hexaware.cms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cms.model.IncidentStatusHistory;

@Repository
public interface IncidentStatusHistoryRepository extends JpaRepository<IncidentStatusHistory, Integer> {

    // Get full status timeline for an incident — sorted latest first
    List<IncidentStatusHistory> findByIncidentIdOrderByChangedAtDesc(int incidentId);

}