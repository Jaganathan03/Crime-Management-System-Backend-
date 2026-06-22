package com.hexaware.cms.model;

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
import jakarta.persistence.Table;

@Entity
@Table(name = "email_logs")
public class EmailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // Many-to-One mapping with User (recipient)
    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private User user;

    // Many-to-One mapping with Incident (nullable - some emails not related to incident)
    @ManyToOne
    @JoinColumn(name = "incident_id", nullable = true)
    private Incident incident;

    @Column(name = "email_to", nullable = false, length = 150)
    private String emailTo;

    @Column(name = "subject", nullable = false, length = 300)
    private String subject;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false)
    private EmailType type;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private EmailStatus status;

    @Column(name = "sent_at")
    private LocalDateTime sentAt;

    public enum EmailType {
        INCIDENT_CREATED,
        OFFICER_ASSIGNED,
        CASE_CLOSED,
        CASE_VERIFIED,
        LOGIN_ALERT
    }

    public enum EmailStatus {
        SENT, FAILED
    }

    @PrePersist
    public void prePersist() {
        this.sentAt = LocalDateTime.now();
        this.status = EmailStatus.SENT;
    }

    // Default Constructor
    public EmailLog() {
    }

    // Parameterized Constructor
    public EmailLog(int id, User user, Incident incident, String emailTo,
                    String subject, EmailType type) {
        this.id = id;
        this.user = user;
        this.incident = incident;
        this.emailTo = emailTo;
        this.subject = subject;
        this.type = type;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public Incident getIncident() { return incident; }
    public void setIncident(Incident incident) { this.incident = incident; }

    public String getEmailTo() { return emailTo; }
    public void setEmailTo(String emailTo) { this.emailTo = emailTo; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public EmailType getType() { return type; }
    public void setType(EmailType type) { this.type = type; }

    public EmailStatus getStatus() { return status; }
    public void setStatus(EmailStatus status) { this.status = status; }

    public LocalDateTime getSentAt() { return sentAt; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }

    @Override
    public String toString() {
        return "EmailLog{" +
                "id=" + id +
                ", user=" + user +
                ", emailTo='" + emailTo + '\'' +
                ", type=" + type +
                ", status=" + status +
                ", sentAt=" + sentAt +
                '}';
    }
}
