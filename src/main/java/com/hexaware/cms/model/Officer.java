package com.hexaware.cms.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;

@Entity
@Table(name = "officers")
public class Officer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    // One-to-One mapping with User
    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    @Column(name = "badge_number", nullable = false, unique = true, length = 20)
    private String badgeNumber;

    @Column(name = "department", nullable = false, length = 100)
    private String department;

    @Column(name = "active_case_count")
    private int activeCaseCount;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.activeCaseCount = 0;
    }

    // Default Constructor
    public Officer() {
    }

    // Parameterized Constructor
    public Officer(int id, User user, String badgeNumber, String department) {
        this.id = id;
        this.user = user;
        this.badgeNumber = badgeNumber;
        this.department = department;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }

    public String getBadgeNumber() { return badgeNumber; }
    public void setBadgeNumber(String badgeNumber) { this.badgeNumber = badgeNumber; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getActiveCaseCount() { return activeCaseCount; }
    public void setActiveCaseCount(int activeCaseCount) { this.activeCaseCount = activeCaseCount; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    @Override
    public String toString() {
        return "Officer{" +
                "id=" + id +
                ", user=" + user +
                ", badgeNumber='" + badgeNumber + '\'' +
                ", department='" + department + '\'' +
                ", activeCaseCount=" + activeCaseCount +
                '}';
    }
}
