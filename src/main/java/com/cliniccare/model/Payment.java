package com.cliniccare.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Payment {
    private int paymentId;
    private int visitId;
    private BigDecimal amountPaid;
    private String method;
    private LocalDateTime paidAt;
    private int receivedBy;
    private String note;

    public Payment() {}
    public Payment(int paymentId, int visitId, BigDecimal amountPaid, String method, LocalDateTime paidAt, int receivedBy, String note) {
        this.paymentId = paymentId; this.visitId = visitId; this.amountPaid = amountPaid;
        this.method = method; this.paidAt = paidAt; this.receivedBy = receivedBy; this.note = note;
    }
    public Payment(int visitId, BigDecimal amountPaid, String method, LocalDateTime paidAt, int receivedBy, String note) {
        this.visitId = visitId; this.amountPaid = amountPaid; this.method = method;
        this.paidAt = paidAt; this.receivedBy = receivedBy; this.note = note;
    }
    public int getPaymentId() { return paymentId; }
    public void setPaymentId(int paymentId) { this.paymentId = paymentId; }
    public int getVisitId() { return visitId; }
    public void setVisitId(int visitId) { this.visitId = visitId; }
    public BigDecimal getAmountPaid() { return amountPaid; }
    public void setAmountPaid(BigDecimal amountPaid) { this.amountPaid = amountPaid; }
    public String getMethod() { return method; }
    public void setMethod(String method) { this.method = method; }
    public LocalDateTime getPaidAt() { return paidAt; }
    public void setPaidAt(LocalDateTime paidAt) { this.paidAt = paidAt; }
    public int getReceivedBy() { return receivedBy; }
    public void setReceivedBy(int receivedBy) { this.receivedBy = receivedBy; }
    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }
    @Override
    public String toString() { return "Payment{paymentId=" + paymentId + ", visitId=" + visitId + "}"; }
}
