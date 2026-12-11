package com.cliniccare.service;

import com.cliniccare.dao.AppointmentDAO;
import com.cliniccare.dao.PaymentDAO;
import com.cliniccare.dao.VisitDAO;
import com.cliniccare.model.Payment;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.List;

public class ReportService {
    private final AppointmentDAO appointmentDAO = new AppointmentDAO();
    private final PaymentDAO paymentDAO = new PaymentDAO();
    private final VisitDAO visitDAO = new VisitDAO();

    public long getTodayAppointmentCount() {
        return appointmentDAO.getAllAppointments().stream()
                .filter(a -> a.getAppointmentDate().toLocalDate().equals(LocalDate.now()))
                .count();
    }

    public BigDecimal getTodayRevenue() {
        LocalDate today = LocalDate.now();
        LocalDateTime startOfDay = today.atStartOfDay();
        LocalDateTime endOfDay = today.atTime(LocalTime.MAX);

        List<Payment> allPayments = paymentDAO.getAllPayments();
        return allPayments.stream()
                .filter(p -> p.getPaidAt() != null && !p.getPaidAt().isBefore(startOfDay) && !p.getPaidAt().isAfter(endOfDay))
                .map(Payment::getAmountPaid)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public BigDecimal getMonthRevenue() {
        LocalDate now = LocalDate.now();
        LocalDateTime startOfMonth = now.withDayOfMonth(1).atStartOfDay();
        LocalDateTime endOfMonth = now.withDayOfMonth(now.lengthOfMonth()).atTime(LocalTime.MAX);

        List<Payment> allPayments = paymentDAO.getAllPayments();
        return allPayments.stream()
                .filter(p -> p.getPaidAt() != null && !p.getPaidAt().isBefore(startOfMonth) && !p.getPaidAt().isAfter(endOfMonth))
                .map(Payment::getAmountPaid)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }
}
