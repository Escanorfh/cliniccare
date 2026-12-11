package com.cliniccare.dao;

import com.cliniccare.model.Payment;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class PaymentDAO {
    public List<Payment> getAllPayments() {
        String sql = "SELECT * FROM payments ORDER BY paid_at DESC";
        List<Payment> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public List<Payment> getPaymentsByVisit(int visitId) {
        String sql = "SELECT * FROM payments WHERE visit_id = ? ORDER BY paid_at DESC";
        List<Payment> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, visitId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public Payment getPaymentById(int paymentId) {
        String sql = "SELECT * FROM payments WHERE payment_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, paymentId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public int insertPayment(Payment p) {
        String sql = "INSERT INTO payments (visit_id, amount_paid, method, paid_at, received_by, note) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, p.getVisitId());
            ps.setBigDecimal(2, p.getAmountPaid());
            ps.setString(3, p.getMethod());
            ps.setTimestamp(4, Timestamp.valueOf(p.getPaidAt()));
            ps.setInt(5, p.getReceivedBy());
            ps.setString(6, p.getNote());
            int affected = ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
            return affected;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Payment mapRow(ResultSet rs) throws SQLException {
        Payment p = new Payment();
        p.setPaymentId(rs.getInt("payment_id"));
        p.setVisitId(rs.getInt("visit_id"));
        p.setAmountPaid(rs.getBigDecimal("amount_paid"));
        p.setMethod(rs.getString("method"));
        p.setPaidAt(rs.getTimestamp("paid_at").toLocalDateTime());
        p.setReceivedBy(rs.getInt("received_by"));
        p.setNote(rs.getString("note"));
        return p;
    }
}
