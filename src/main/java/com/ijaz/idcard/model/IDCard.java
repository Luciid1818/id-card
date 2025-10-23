package com.ijaz.idcard.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class IDCard {
    private String id;
    private String username;
    private String fullName;
    private String collegeName;
    private String department;
    private LocalDate joiningDate;
    private LocalDate leavingDate;
    private String contactNumber;
    private byte[] photoData;
    private LocalDateTime createdAt;

    public IDCard() {
    }

    public IDCard(String id, String username, String fullName, String collegeName,
            String department, LocalDate joiningDate, LocalDate leavingDate,
            String contactNumber, byte[] photoData, LocalDateTime createdAt) {
        this.id = id;
        this.username = username;
        this.fullName = fullName;
        this.collegeName = collegeName;
        this.department = department;
        this.joiningDate = joiningDate;
        this.leavingDate = leavingDate;
        this.contactNumber = contactNumber;
        this.photoData = photoData;
        this.createdAt = createdAt;
    }

    // Getters and setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getCollegeName() {
        return collegeName;
    }

    public void setCollegeName(String collegeName) {
        this.collegeName = collegeName;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public LocalDate getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDate joiningDate) {
        this.joiningDate = joiningDate;
    }

    public LocalDate getLeavingDate() {
        return leavingDate;
    }

    public void setLeavingDate(LocalDate leavingDate) {
        this.leavingDate = leavingDate;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public byte[] getPhotoData() {
        return photoData;
    }

    public void setPhotoData(byte[] photoData) {
        this.photoData = photoData;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
