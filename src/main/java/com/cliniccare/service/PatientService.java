package com.cliniccare.service;

import com.cliniccare.dao.PatientDAO;
import com.cliniccare.model.Patient;

import java.time.LocalDate;
import java.util.List;

public class PatientService {
    private final PatientDAO patientDAO = new PatientDAO();

    public List<Patient> getAllPatients() {
        return patientDAO.getAllPatients();
    }

    public Patient getPatientById(int patientId) {
        return patientDAO.getPatientById(patientId);
    }

    public int registerPatient(Patient patient) {
        if (patient.getFullName() == null || patient.getFullName().trim().isEmpty()) {
            throw new RuntimeException("اسم المريض مطلوب");
        }
        if (patient.getGender() == null || (!patient.getGender().equals("M") && !patient.getGender().equals("F"))) {
            throw new RuntimeException("يجب تحديد الجنس (ذكر/أنثى)");
        }
        if (patient.getDateOfBirth() == null || patient.getDateOfBirth().isAfter(LocalDate.now())) {
            throw new RuntimeException("تاريخ الميلاد غير صحيح");
        }
        return patientDAO.insertPatient(patient);
    }
}
