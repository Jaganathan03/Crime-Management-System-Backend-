package com.hexaware.cms.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class OfficerDTO {

    private int id;

    // Only userId is needed — User object fetched from DB using this id
    @NotNull(message = "User ID is required")
    private int userId;

    @NotBlank(message = "Badge number is required")
    @Size(max = 20, message = "Badge number must not exceed 20 characters")
    private String badgeNumber;

    @NotBlank(message = "Department is required")
    @Size(max = 100, message = "Department must not exceed 100 characters")
    private String department;

    // Read only — not taken from user input
    private int activeCaseCount;

    // Default Constructor
    public OfficerDTO() {
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getBadgeNumber() { return badgeNumber; }
    public void setBadgeNumber(String badgeNumber) { this.badgeNumber = badgeNumber; }

    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }

    public int getActiveCaseCount() { return activeCaseCount; }
    public void setActiveCaseCount(int activeCaseCount) { this.activeCaseCount = activeCaseCount; }

    @Override
    public String toString() {
        return "OfficerDTO{" +
                "id=" + id +
                ", userId=" + userId +
                ", badgeNumber='" + badgeNumber + '\'' +
                ", department='" + department + '\'' +
                ", activeCaseCount=" + activeCaseCount +
                '}';
    }
}