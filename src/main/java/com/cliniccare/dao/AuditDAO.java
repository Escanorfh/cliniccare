package com.cliniccare.dao;

import com.cliniccare.model.User;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class AuditDAO {
    public void log(int userId, String action, String entity, int entityId, String details, LocalDateTime createdAt) {
        String sql = "INSERT INTO audit_logs (user_id, action, entity, entity_id, details, created_at) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, userId);
            ps.setString(2, action);
            ps.setString(3, entity);
            ps.setInt(4, entityId);
            ps.setString(5, details);
            ps.setTimestamp(6, Timestamp.valueOf(createdAt));
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public List<Object[]> getAuditLogs() {
        String sql = "SELECT al.log_id, u.full_name, al.action, al.entity, al.entity_id, al.details, al.created_at FROM audit_logs al JOIN users u ON al.user_id = u.user_id ORDER BY al.created_at DESC";
        List<Object[]> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new Object[]{rs.getInt("log_id"), rs.getString("full_name"), rs.getString("action"), rs.getString("entity"), rs.getInt("entity_id"), rs.getString("details"), rs.getTimestamp("created_at")});
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }
}
