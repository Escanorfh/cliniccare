package com.cliniccare.model;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Patient {
    private int patientId;
    private String fullName;
    private String gender;
    private LocalDate dateOfBirth;
    private String phone;
    private String email;
    private String address;
    private String bloodType;
    private boolean isActive;
    private LocalDateTime createdAt;

    public Patient() {}
    public Patient(int patientId, String fullName, String gender, LocalDate dateOfBirth, String phone, String email, String address, String bloodType, boolean isActive, LocalDateTime createdAt) {
        this.patientId = patientId; this.fullName = fullName; this.gender = gender;
        this.dateOfBirth = dateOfBirth; this.phone = phone; this.email = email;
        this.address = address; this.bloodType = bloodType; this.isActive = isActive; this.createdAt = createdAt;
    }
    public Patient(String fullName, String gender, LocalDate dateOfBirth, String phone, String email, String address, String bloodType, boolean isActive) {
        this.fullName = fullName; this.gender = gender; this.dateOfBirth = dateOfBirth;
        this.phone = phone; this.email = email; this.address = address;
        this.bloodType = bloodType; this.isActive = isActive;
    }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public String getBloodType() { return bloodType; }
    public void setBloodType(String bloodType) { this.bloodType = bloodType; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    @Override
    public String toString() { return "Patient{patientId=" + patientId + ", fullName='" + fullName + "'}"; }
}
