package com.cliniccare.service;

import com.cliniccare.dao.PaymentDAO;
import com.cliniccare.dao.VisitDAO;
import com.cliniccare.model.Payment;
import com.cliniccare.model.Visit;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class PaymentService {
    private final PaymentDAO paymentDAO = new PaymentDAO();
    private final VisitDAO visitDAO = new VisitDAO();

    public List<Payment> getAllPayments() {
        return paymentDAO.getAllPayments();
    }

    public List<Payment> getPaymentsByVisit(int visitId) {
        return paymentDAO.getPaymentsByVisit(visitId);
    }

    public Payment getPaymentById(int paymentId) {
        return paymentDAO.getPaymentById(paymentId);
    }

    public int recordPayment(Payment payment) {
        validatePayment(payment);
        return paymentDAO.insertPayment(payment);
    }

    public BigDecimal calculateRemainingBalance(int visitId) {
        Visit visit = visitDAO.getVisitById(visitId);
        if (visit == null) {
            throw new RuntimeException("الزيارة غير موجودة");
        }

        BigDecimal totalFee = visit.getTotalFee() != null ? visit.getTotalFee() : BigDecimal.ZERO;
        BigDecimal discount = visit.getDiscount() != null ? visit.getDiscount() : BigDecimal.ZERO;

        List<Payment> payments = paymentDAO.getPaymentsByVisit(visitId);
        BigDecimal totalPaid = payments.stream()
                .map(Payment::getAmountPaid)
                .filter(p -> p != null)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return totalFee.subtract(discount).subtract(totalPaid);
    }

    private void validatePayment(Payment payment) {
        if (payment.getAmountPaid() == null || payment.getAmountPaid().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("مبلغ الدفعة يجب أن يكون أكبر من صفر");
        }
        if (payment.getMethod() == null || payment.getMethod().trim().isEmpty()) {
            throw new RuntimeException("يجب تحديد طريقة الدفع");
        }
        if (payment.getPaidAt() == null) {
            payment.setPaidAt(LocalDateTime.now());
        }
    }
}
