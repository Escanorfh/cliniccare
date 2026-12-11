package com.cliniccare.service;

import com.cliniccare.dao.AppointmentDAO;
import com.cliniccare.dao.VisitDAO;
import com.cliniccare.model.Visit;

import java.time.LocalDateTime;
import java.util.List;

public class VisitService {
    private final VisitDAO visitDAO = new VisitDAO();
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();

    public List<Visit> getAllVisits() {
        return visitDAO.getAllVisits();
    }

    public Visit getVisitById(int visitId) {
        return visitDAO.getVisitById(visitId);
    }

    public int createVisit(Visit visit) {
        validateVisit(visit);
        int visitId = visitDAO.insertVisit(visit);
        appointmentDAO.updateStatus(visit.getAppointmentId(), "Completed");
        return visitId;
    }

    private void validateVisit(Visit visit) {
        if (visit.getComplaint() == null || visit.getComplaint().trim().isEmpty()) {
            throw new RuntimeException("يجب إدخال الشكوى الطبية للمريض");
        }
        if (visit.getDiagnosis() == null || visit.getDiagnosis().trim().isEmpty()) {
            throw new RuntimeException("يجب إدخال التشخيص الطبي");
        }
        if (visit.getVisitDate() == null || visit.getVisitDate().isAfter(LocalDateTime.now())) {
            throw new RuntimeException("تاريخ الزيارة غير صحيح");
        }
    }
}
