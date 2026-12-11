package com.cliniccare.model;

import java.time.LocalDateTime;

public class Appointment {
    private int appointmentId;
    private int patientId;
    private int doctorId;
    private String patientName;
    private String doctorName;
    private LocalDateTime appointmentDate;
    private int durationMin;
    private String status;
    private String reason;
    private int createdBy;
    private LocalDateTime createdAt;

    public Appointment() {}
    public Appointment(int appointmentId, int patientId, int doctorId, LocalDateTime appointmentDate, int durationMin, String status, String reason, int createdBy, LocalDateTime createdAt) {
        this.appointmentId = appointmentId; this.patientId = patientId; this.doctorId = doctorId;
        this.appointmentDate = appointmentDate; this.durationMin = durationMin; this.status = status;
        this.reason = reason; this.createdBy = createdBy; this.createdAt = createdAt;
    }
    public Appointment(int patientId, int doctorId, LocalDateTime appointmentDate, int durationMin, String status, String reason, int createdBy) {
        this.patientId = patientId; this.doctorId = doctorId; this.appointmentDate = appointmentDate;
        this.durationMin = durationMin; this.status = status; this.reason = reason; this.createdBy = createdBy;
    }
    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
    public int getPatientId() { return patientId; }
    public void setPatientId(int patientId) { this.patientId = patientId; }
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    public String getPatientName() { return patientName; }
    public void setPatientName(String patientName) { this.patientName = patientName; }
    public String getDoctorName() { return doctorName; }
    public void setDoctorName(String doctorName) { this.doctorName = doctorName; }
    public LocalDateTime getAppointmentDate() { return appointmentDate; }
    public void setAppointmentDate(LocalDateTime appointmentDate) { this.appointmentDate = appointmentDate; }
    public int getDurationMin() { return durationMin; }
    public void setDurationMin(int durationMin) { this.durationMin = durationMin; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public int getCreatedBy() { return createdBy; }
    public void setCreatedBy(int createdBy) { this.createdBy = createdBy; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    @Override
    public String toString() { return "Appointment{appointmentId=" + appointmentId + ", patientId=" + patientId + ", doctorId=" + doctorId + "}"; }
}
