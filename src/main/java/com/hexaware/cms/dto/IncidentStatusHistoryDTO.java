package com.hexaware.cms.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class IncidentStatusHistoryDTO {

    private int id;

    @NotNull(message = "Incident ID is required")
    private int incidentId;

    @NotNull(message = "Changed by (User ID) is required")
    private int changedById;

    @NotBlank(message = "Old status is required")
    private String oldStatus;

    @NotBlank(message = "New status is required")
    private String newStatus;

    private String remarks;

    // Read only — set by system
    private LocalDateTime changedAt;

    // Default Constructor
    public IncidentStatusHistoryDTO() {
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIncidentId() { return incidentId; }
    public void setIncidentId(int incidentId) { this.incidentId = incidentId; }

    public int getChangedById() { return changedById; }
    public void setChangedById(int changedById) { this.changedById = changedById; }

    public String getOldStatus() { return oldStatus; }
    public void setOldStatus(String oldStatus) { this.oldStatus = oldStatus; }

    public String getNewStatus() { return newStatus; }
    public void setNewStatus(String newStatus) { this.newStatus = newStatus; }

    public String getRemarks() { return remarks; }
    public void setRemarks(String remarks) { this.remarks = remarks; }

    public LocalDateTime getChangedAt() { return changedAt; }
    public void setChangedAt(LocalDateTime changedAt) { this.changedAt = changedAt; }

    @Override
    public String toString() {
        return "IncidentStatusHistoryDTO{" +
                "id=" + id +
                ", incidentId=" + incidentId +
                ", oldStatus='" + oldStatus + '\'' +
                ", newStatus='" + newStatus + '\'' +
                ", changedAt=" + changedAt +
                '}';
    }
}