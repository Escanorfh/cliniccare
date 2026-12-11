package com.cliniccare.service;

import com.cliniccare.dao.AppointmentDAO;
import com.cliniccare.dao.DoctorDAO;
import com.cliniccare.dao.PatientDAO;
import com.cliniccare.model.Appointment;
import com.cliniccare.model.Doctor;
import com.cliniccare.model.Patient;

import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class AppointmentService {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final PatientDAO patientDAO = new PatientDAO();
    private final DoctorDAO doctorDAO = new DoctorDAO();

    public List<Appointment> getAllAppointments() {
        return appointmentDAO.getAllAppointments();
    }

    public Appointment getAppointmentById(int appointmentId) {
        return appointmentDAO.getAppointmentById(appointmentId);
    }

    public int bookAppointment(Appointment appointment) {
        validateAppointment(appointment);
        return appointmentDAO.insertAppointment(appointment);
    }

    public boolean cancelAppointment(int appointmentId) {
        return appointmentDAO.updateStatus(appointmentId, "Cancelled");
    }

    public boolean completeAppointment(int appointmentId) {
        return appointmentDAO.updateStatus(appointmentId, "Completed");
    }

    private void validateAppointment(Appointment appointment) {
        Patient patient = patientDAO.getPatientById(appointment.getPatientId());
        if (patient == null || !patient.isActive()) {
            throw new RuntimeException("المريض غير موجود أو غير نشط");
        }

        Doctor doctor = doctorDAO.getDoctorById(appointment.getDoctorId());
        if (doctor == null || !doctor.isAvailable()) {
            throw new RuntimeException("الطبيب غير متاح للحجز");
        }

        LocalTime appointmentTime = appointment.getAppointmentDate().toLocalTime();
        if (appointmentTime.isBefore(doctor.getWorkStart()) || appointmentTime.isAfter(doctor.getWorkEnd())) {
            throw new RuntimeException("الموعد خارج ساعات عمل الطبيب");
        }

        List<Appointment> doctorAppointments = appointmentDAO.getAllAppointments();
        for (Appointment existing : doctorAppointments) {
            if (existing.getDoctorId() == appointment.getDoctorId()
                    && existing.getAppointmentDate().toLocalDate().equals(appointment.getAppointmentDate().toLocalDate())
                    && existing.getAppointmentId() != appointment.getAppointmentId()
                    && ("Pending".equals(existing.getStatus()) || "Completed".equals(existing.getStatus()))) {
                long existingStart = existing.getAppointmentDate().toLocalTime().toNanoOfDay();
                long existingEnd = existingStart + (existing.getDurationMin() * 60_000_000_000L);
                long newStart = appointmentTime.toNanoOfDay();
                long newEnd = newStart + (appointment.getDurationMin() * 60_000_000_000L);
                if (newStart < existingEnd && newEnd > existingStart) {
                    throw new RuntimeException("يوجد موعد متعارض في هذا التوقيت للطبيب نفسه");
                }
            }
        }
    }
}
