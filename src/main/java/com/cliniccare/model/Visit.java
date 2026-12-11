package com.cliniccare.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class Visit {
    private int visitId;
    private int appointmentId;
    private LocalDateTime visitDate;
    private String complaint;
    private String diagnosis;
    private String notes;
    private LocalDate followUpDate;
    private BigDecimal totalFee;
    private BigDecimal discount;

    public Visit() {}
    public Visit(int visitId, int appointmentId, LocalDateTime visitDate, String complaint, String diagnosis, String notes, LocalDate followUpDate, BigDecimal totalFee, BigDecimal discount) {
        this.visitId = visitId; this.appointmentId = appointmentId; this.visitDate = visitDate;
        this.complaint = complaint; this.diagnosis = diagnosis; this.notes = notes;
        this.followUpDate = followUpDate; this.totalFee = totalFee; this.discount = discount;
    }
    public Visit(int appointmentId, LocalDateTime visitDate, String complaint, String diagnosis, String notes, LocalDate followUpDate, BigDecimal totalFee, BigDecimal discount) {
        this.appointmentId = appointmentId; this.visitDate = visitDate; this.complaint = complaint;
        this.diagnosis = diagnosis; this.notes = notes; this.followUpDate = followUpDate;
        this.totalFee = totalFee; this.discount = discount;
    }
    public int getVisitId() { return visitId; }
    public void setVisitId(int visitId) { this.visitId = visitId; }
    public int getAppointmentId() { return appointmentId; }
    public void setAppointmentId(int appointmentId) { this.appointmentId = appointmentId; }
    public LocalDateTime getVisitDate() { return visitDate; }
    public void setVisitDate(LocalDateTime visitDate) { this.visitDate = visitDate; }
    public String getComplaint() { return complaint; }
    public void setComplaint(String complaint) { this.complaint = complaint; }
    public String getDiagnosis() { return diagnosis; }
    public void setDiagnosis(String diagnosis) { this.diagnosis = diagnosis; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public LocalDate getFollowUpDate() { return followUpDate; }
    public void setFollowUpDate(LocalDate followUpDate) { this.followUpDate = followUpDate; }
    public BigDecimal getTotalFee() { return totalFee; }
    public void setTotalFee(BigDecimal totalFee) { this.totalFee = totalFee; }
    public BigDecimal getDiscount() { return discount; }
    public void setDiscount(BigDecimal discount) { this.discount = discount; }
    @Override
    public String toString() { return "Visit{visitId=" + visitId + ", appointmentId=" + appointmentId + "}"; }
}
