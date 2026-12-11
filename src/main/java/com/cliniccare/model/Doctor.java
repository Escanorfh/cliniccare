package com.cliniccare.model;

import java.math.BigDecimal;
import java.time.LocalTime;

public class Doctor {
    private int doctorId;
    private int userId;
    private String fullName;
    private int specialtyId;
    private String specialtyName;
    private String phone;
    private BigDecimal consultationFee;
    private LocalTime workStart;
    private LocalTime workEnd;
    private boolean isAvailable;

    public Doctor() {}
    public Doctor(int doctorId, int userId, String fullName, int specialtyId, String phone, BigDecimal consultationFee, LocalTime workStart, LocalTime workEnd, boolean isAvailable) {
        this.doctorId = doctorId; this.userId = userId; this.fullName = fullName;
        this.specialtyId = specialtyId; this.phone = phone; this.consultationFee = consultationFee;
        this.workStart = workStart; this.workEnd = workEnd; this.isAvailable = isAvailable;
    }
    public Doctor(int userId, String fullName, int specialtyId, String phone, BigDecimal consultationFee, LocalTime workStart, LocalTime workEnd, boolean isAvailable) {
        this.userId = userId; this.fullName = fullName; this.specialtyId = specialtyId;
        this.phone = phone; this.consultationFee = consultationFee;
        this.workStart = workStart; this.workEnd = workEnd; this.isAvailable = isAvailable;
    }
    public int getDoctorId() { return doctorId; }
    public void setDoctorId(int doctorId) { this.doctorId = doctorId; }
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public int getSpecialtyId() { return specialtyId; }
    public void setSpecialtyId(int specialtyId) { this.specialtyId = specialtyId; }
    public String getSpecialtyName() { return specialtyName; }
    public void setSpecialtyName(String specialtyName) { this.specialtyName = specialtyName; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public BigDecimal getConsultationFee() { return consultationFee; }
    public void setConsultationFee(BigDecimal consultationFee) { this.consultationFee = consultationFee; }
    public LocalTime getWorkStart() { return workStart; }
    public void setWorkStart(LocalTime workStart) { this.workStart = workStart; }
    public LocalTime getWorkEnd() { return workEnd; }
    public void setWorkEnd(LocalTime workEnd) { this.workEnd = workEnd; }
    public boolean isAvailable() { return isAvailable; }
    public void setAvailable(boolean available) { isAvailable = available; }
    @Override
    public String toString() { return "Doctor{doctorId=" + doctorId + ", fullName='" + fullName + "'}"; }
}
