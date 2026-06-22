package com.hexaware.cms.dto;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;

public class IncidentDetailsDTO {

    private int id;

    // Only id is passed — Incident object fetched from DB
    @NotNull(message = "Incident ID is required")
    private int incidentId;

    // Used for LOST_PROPERTY and PETIT_LARCENY
    private String propertyDescription;

    // Used for PETIT_LARCENY only
    @DecimalMin(value = "0.0", message = "Estimated value must be positive")
    @DecimalMax(value = "1000.0", message = "Estimated value must not exceed Rs.1000")
    private double estimatedValue;

    // Used for GRAFFITI only
    private String graffitiImagePath;

    // Used for CRIMINAL_MISCHIEF
    private String additionalNotes;

    // Default Constructor
    public IncidentDetailsDTO() {
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIncidentId() { return incidentId; }
    public void setIncidentId(int incidentId) { this.incidentId = incidentId; }

    public String getPropertyDescription() { return propertyDescription; }
    public void setPropertyDescription(String propertyDescription) {
        this.propertyDescription = propertyDescription;
    }

    public double getEstimatedValue() { return estimatedValue; }
    public void setEstimatedValue(double estimatedValue) { this.estimatedValue = estimatedValue; }

    public String getGraffitiImagePath() { return graffitiImagePath; }
    public void setGraffitiImagePath(String graffitiImagePath) {
        this.graffitiImagePath = graffitiImagePath;
    }

    public String getAdditionalNotes() { return additionalNotes; }
    public void setAdditionalNotes(String additionalNotes) { this.additionalNotes = additionalNotes; }

    @Override
    public String toString() {
        return "IncidentDetailsDTO{" +
                "id=" + id +
                ", incidentId=" + incidentId +
                ", estimatedValue=" + estimatedValue +
                '}';
    }
}