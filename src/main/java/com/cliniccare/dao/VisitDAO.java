package com.cliniccare.dao;

import com.cliniccare.model.Visit;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class VisitDAO {
    public Visit getVisitById(int visitId) {
        String sql = "SELECT * FROM visits WHERE visit_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, visitId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    public List<Visit> getAllVisits() {
        String sql = "SELECT * FROM visits ORDER BY visit_date DESC";
        List<Visit> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public List<Visit> getVisitsByAppointment(int appointmentId) {
        String sql = "SELECT * FROM visits WHERE appointment_id = ? ORDER BY visit_date DESC";
        List<Visit> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, appointmentId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public int insertVisit(Visit v) {
        String sql = "INSERT INTO visits (appointment_id, visit_date, complaint, diagnosis, notes, follow_up_date, total_fee, discount) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setInt(1, v.getAppointmentId());
            ps.setTimestamp(2, Timestamp.valueOf(v.getVisitDate()));
            ps.setString(3, v.getComplaint());
            ps.setString(4, v.getDiagnosis());
            ps.setString(5, v.getNotes());
            ps.setDate(6, v.getFollowUpDate() != null ? Date.valueOf(v.getFollowUpDate()) : null);
            ps.setBigDecimal(7, v.getTotalFee());
            ps.setBigDecimal(8, v.getDiscount());
            int affected = ps.executeUpdate();
            ResultSet keys = ps.getGeneratedKeys();
            if (keys.next()) return keys.getInt(1);
            return affected;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private Visit mapRow(ResultSet rs) throws SQLException {
        Visit v = new Visit();
        v.setVisitId(rs.getInt("visit_id"));
        v.setAppointmentId(rs.getInt("appointment_id"));
        v.setVisitDate(rs.getTimestamp("visit_date").toLocalDateTime());
        v.setComplaint(rs.getString("complaint"));
        v.setDiagnosis(rs.getString("diagnosis"));
        v.setNotes(rs.getString("notes"));
        if (rs.getDate("follow_up_date") != null) v.setFollowUpDate(rs.getDate("follow_up_date").toLocalDate());
        v.setTotalFee(rs.getBigDecimal("total_fee"));
        v.setDiscount(rs.getBigDecimal("discount"));
        return v;
    }
}
