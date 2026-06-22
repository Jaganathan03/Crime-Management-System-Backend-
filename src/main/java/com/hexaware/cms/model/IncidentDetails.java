package com.hexaware.cms.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "incident_details")
public class IncidentDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // One-to-One mapping with Incident
    @OneToOne
    @JoinColumn(name = "incident_id", nullable = false, unique = true)
    private Incident incident;

    // Used for LOST_PROPERTY and PETIT_LARCENY
    @Column(name = "property_description")
    private String propertyDescription;

    // Used for PETIT_LARCENY only (max Rs.1000)
    @Column(name = "estimated_value")
    private double estimatedValue;

    // Used for GRAFFITI only
    @Column(name = "graffiti_image_path")
    private String graffitiImagePath;

    // Used for CRIMINAL_MISCHIEF
    @Column(name = "additional_notes")
    private String additionalNotes;

    // Default Constructor
    public IncidentDetails() {
    }

    // Parameterized Constructor
    public IncidentDetails(int id, Incident incident) {
        this.id = id;
        this.incident = incident;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public Incident getIncident() { return incident; }
    public void setIncident(Incident incident) { this.incident = incident; }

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
        return "IncidentDetails{" +
                "id=" + id +
                ", incident=" + incident +
                ", estimatedValue=" + estimatedValue +
                '}';
    }
}