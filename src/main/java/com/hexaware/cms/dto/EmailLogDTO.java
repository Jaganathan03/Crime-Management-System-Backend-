package com.hexaware.cms.dto;

import java.time.LocalDateTime;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class EmailLogDTO {

    private int id;

    @NotNull(message = "User ID is required")
    private int userId;

    // Nullable — some emails not related to an incident
    private int incidentId;

    @NotBlank(message = "Email address is required")
    @Email(message = "Invalid email format")
    private String emailTo;

    @NotBlank(message = "Subject is required")
    private String subject;

    @NotNull(message = "Email type is required")
    private String type;

    // Read only — set by system
    private String status;

    // Read only — set by system
    private LocalDateTime sentAt;

    // Default Constructor
    public EmailLogDTO() {
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public int getIncidentId() { return incidentId; }
    public void setIncidentId(int incidentId) { this.incidentId = incidentId; }

    public String getEmailTo() { return emailTo; }
    public void setEmailTo(String emailTo) { this.emailTo = emailTo; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }

    @Override
    public String toString() {
        return "EmailLogDTO{" +
                "id=" + id +
                ", userId=" + userId +
                ", emailTo='" + emailTo + '\'' +
                ", type='" + type + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}