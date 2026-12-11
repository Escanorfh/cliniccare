package com.cliniccare.service;

import com.cliniccare.dao.DoctorDAO;
import com.cliniccare.model.Doctor;

import java.util.List;

public class DoctorService {
    private final DoctorDAO doctorDAO = new DoctorDAO();

    public List<Doctor> getAllDoctors() {
        return doctorDAO.getAllDoctors();
    }

    public Doctor getDoctorById(int doctorId) {
        return doctorDAO.getDoctorById(doctorId);
    }

    public void addDoctor(Doctor doctor) {
        doctorDAO.insertDoctor(doctor);
    }
}
