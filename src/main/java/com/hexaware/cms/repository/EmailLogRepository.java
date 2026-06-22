package com.hexaware.cms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hexaware.cms.model.EmailLog;

@Repository
public interface EmailLogRepository extends JpaRepository<EmailLog, Integer> {

    // Get all emails sent to a specific user
    List<EmailLog> findByUserId(int userId);

    // Get all emails related to a specific incident
    List<EmailLog> findByIncidentId(int incidentId);

}