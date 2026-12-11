package com.cliniccare.controller;

import com.cliniccare.model.User;
import com.cliniccare.service.AuthService;
import com.cliniccare.service.AppointmentService;
import com.cliniccare.service.PatientService;
import com.cliniccare.service.DoctorService;
import com.cliniccare.service.VisitService;
import com.cliniccare.service.PaymentService;
import com.cliniccare.service.ReportService;

public class AppController {
    private static AppController instance;
    private final AuthService authService = new AuthService();
    private final AppointmentService appointmentService = new AppointmentService();
    private final PatientService patientService = new PatientService();
    private final DoctorService doctorService = new DoctorService();
    private final VisitService visitService = new VisitService();
    private final PaymentService paymentService = new PaymentService();
    private final ReportService reportService = new ReportService();

    private User currentUser;

    public static AppController getInstance() {
        if (instance == null) instance = new AppController();
        return instance;
    }

    public User getCurrentUser() { return currentUser; }
    public void setCurrentUser(User user) { this.currentUser = user; }

    public AuthService getAuthService() { return authService; }
    public AppointmentService getAppointmentService() { return appointmentService; }
    public PatientService getPatientService() { return patientService; }
    public DoctorService getDoctorService() { return doctorService; }
    public VisitService getVisitService() { return visitService; }
    public PaymentService getPaymentService() { return paymentService; }
    public ReportService getReportService() { return reportService; }
}
