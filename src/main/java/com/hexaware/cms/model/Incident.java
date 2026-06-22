package com.hexaware.cms.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.PreUpdate;
import jakarta.persistence.Table;

@Entity
@Table(name = "incidents")
public class Incident {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "incident_number", nullable = false, unique = true, length = 20)
    private String incidentNumber;

    // Many-to-One mapping with User (many incidents reported by one user)
    @ManyToOne
    @JoinColumn(name = "reported_by", nullable = false)
    private User reportedBy;

    // Many-to-One mapping with Officer (many incidents assigned to one officer)
    @ManyToOne
    @JoinColumn(name = "assigned_officer_id", nullable = true)
    private Officer assignedOfficer;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private IncidentType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private IncidentStatus status;

    @Column(name = "title", nullable = false, length = 200)
    private String title;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "location", nullable = false, length = 300)
    private String location;

    @Column(name = "incident_date", nullable = false)
    private LocalDate incidentDate;

    @Column(name = "pdf_path")
    private String pdfPath;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    public enum IncidentType {
        LOST_PROPERTY,
        PETIT_LARCENY,
        CRIMINAL_MISCHIEF,
        GRAFFITI
    }

    public enum IncidentStatus {
        INITIATED,
        ACTIVE,
        CLOSED,
        VERIFIED
    }

    @PrePersist
    public void prePersist() {
        this.status = IncidentStatus.INITIATED;
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }

    // Default Constructor
    public Incident() {
    }

    // Parameterized Constructor
    public Incident(int id, String incidentNumber, User reportedBy,
                    IncidentType type, String title, String description,
                    String location, LocalDate incidentDate) {
        this.id = id;
        this.incidentNumber = incidentNumber;
        this.reportedBy = reportedBy;
        this.type = type;
        this.title = title;
        this.description = description;
        this.location = location;
        this.incidentDate = incidentDate;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getIncidentNumber() { return incidentNumber; }
    public void setIncidentNumber(String incidentNumber) { this.incidentNumber = incidentNumber; }

    public User getReportedBy() { return reportedBy; }
    public void setReportedBy(User reportedBy) { this.reportedBy = reportedBy; }

    public Officer getAssignedOfficer() { return assignedOfficer; }
    public void setAssignedOfficer(Officer assignedOfficer) { this.assignedOfficer = assignedOfficer; }

    public IncidentType getType() { return type; }
    public void setType(IncidentType type) { this.type = type; }

    public IncidentStatus getStatus() { return status; }
    public void setStatus(IncidentStatus status) { this.status = status; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public LocalDate getIncidentDate() { return incidentDate; }
    public void setIncidentDate(LocalDate incidentDate) { this.incidentDate = incidentDate; }

    public String getPdfPath() { return pdfPath; }
    public void setPdfPath(String pdfPath) { this.pdfPath = pdfPath; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Incident{" +
                "id=" + id +
                ", incidentNumber='" + incidentNumber + '\'' +
                ", type=" + type +
                ", status=" + status +
                ", reportedBy=" + reportedBy +
                ", assignedOfficer=" + assignedOfficer +
                '}';
    }
}