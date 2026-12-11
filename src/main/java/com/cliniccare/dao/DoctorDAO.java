package com.cliniccare.dao;

import com.cliniccare.model.Doctor;
import java.math.BigDecimal;
import java.sql.*;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class DoctorDAO {
    public List<Doctor> getAllDoctors() {
        String sql = "SELECT d.*, s.name AS specialty_name FROM doctors d LEFT JOIN specialties s ON d.specialty_id = s.specialty_id WHERE d.is_available = TRUE ORDER BY d.full_name";
        List<Doctor> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(mapRow(rs));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public Doctor getDoctorById(int doctorId) {
        String sql = "SELECT d.*, s.name AS specialty_name FROM doctors d LEFT JOIN specialties s ON d.specialty_id = s.specialty_id WHERE d.doctor_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, doctorId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapRow(rs);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return null;
    }

    private Doctor mapRow(ResultSet rs) throws SQLException {
        Doctor d = new Doctor();
        d.setDoctorId(rs.getInt("doctor_id"));
        d.setUserId(rs.getInt("user_id"));
        d.setFullName(rs.getString("full_name"));
        d.setSpecialtyId(rs.getInt("specialty_id"));
        
        // التحقق من وجود العمود لتجنب الخطأ
        try {
            d.setSpecialtyName(rs.getString("specialty_name"));
        } catch (SQLException e) {
            d.setSpecialtyName("غير محدد");
        }
        
        d.setPhone(rs.getString("phone"));
        d.setConsultationFee(rs.getBigDecimal("consultation_fee"));
        
        Time workStart = rs.getTime("work_start");
        d.setWorkStart(workStart != null ? workStart.toLocalTime() : null);
        
        Time workEnd = rs.getTime("work_end");
        d.setWorkEnd(workEnd != null ? workEnd.toLocalTime() : null);
        
        d.setAvailable(rs.getBoolean("is_available"));
        return d;
    }

    public List<String> getAllSpecialtyNames() {
        String sql = "SELECT name FROM specialties ORDER BY name";
        List<String> list = new ArrayList<>();
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) list.add(rs.getString("name"));
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public int getSpecialtyIdByName(String name) {
        String sql = "SELECT specialty_id FROM specialties WHERE name = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, name);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt("specialty_id");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return -1;
    }

    public void insertDoctor(Doctor doctor) {
        String sql = "INSERT INTO doctors (user_id, full_name, specialty_id, phone, consultation_fee, work_start, work_end, is_available) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, doctor.getUserId());
            ps.setString(2, doctor.getFullName());
            ps.setInt(3, doctor.getSpecialtyId());
            ps.setString(4, doctor.getPhone());
            ps.setBigDecimal(5, doctor.getConsultationFee());
            ps.setTime(6, java.sql.Time.valueOf(doctor.getWorkStart()));
            ps.setTime(7, java.sql.Time.valueOf(doctor.getWorkEnd()));
            ps.setBoolean(8, doctor.isAvailable());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
}
