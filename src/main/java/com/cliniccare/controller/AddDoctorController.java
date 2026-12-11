package com.cliniccare.controller;

import com.cliniccare.model.Doctor;
import com.cliniccare.service.DoctorService;
import com.cliniccare.dao.DoctorDAO;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public class AddDoctorController {
    @FXML private TextField nameField;
    @FXML private ComboBox<String> specialtyComboBox;
    @FXML private ComboBox<String> userComboBox; // إضافة حقل اختيار المستخدم
    @FXML private TextField phoneField;
    @FXML private TextField feeField;
    @FXML private ComboBox<String> workStartComboBox;
    @FXML private ComboBox<String> workEndComboBox;
    
    private Stage dialogStage;
    private Runnable onSaveCallback;
    private DoctorService doctorService = new DoctorService();
    private DoctorDAO doctorDAO = new DoctorDAO();

    @FXML
    public void initialize() {
        specialtyComboBox.getItems().addAll(doctorDAO.getAllSpecialtyNames());
        userComboBox.getItems().addAll(getAvailableUsers());
        populateTimeComboBoxes();
    }

    private List<String> getAvailableUsers() {
        List<String> users = new ArrayList<>();
        String sql = "SELECT user_id, username FROM users WHERE user_id NOT IN (SELECT user_id FROM doctors)";
        try (java.sql.Connection conn = com.cliniccare.dao.DatabaseConnection.getConnection();
             java.sql.PreparedStatement ps = conn.prepareStatement(sql);
             java.sql.ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                users.add(rs.getInt("user_id") + " - " + rs.getString("username"));
            }
        } catch (java.sql.SQLException e) {
            e.printStackTrace();
        }
        return users;
    }

    private int getSelectedUserId() {
        String selected = userComboBox.getValue();
        if (selected == null) return -1;
        return Integer.parseInt(selected.split(" - ")[0]);
    }

    private void populateTimeComboBoxes() {
        List<String> times = new ArrayList<>();
        for (int hour = 8; hour <= 22; hour++) {
            times.add(String.format("%02d:00", hour));
            times.add(String.format("%02d:30", hour));
        }
        workStartComboBox.setItems(FXCollections.observableArrayList(times));
        workEndComboBox.setItems(FXCollections.observableArrayList(times));
    }

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setOnSaveCallback(Runnable onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    @FXML
    private void handleSave() {
        try {
            Doctor doctor = new Doctor();
            doctor.setFullName(nameField.getText());
            doctor.setPhone(phoneField.getText());
            
            String specialtyName = specialtyComboBox.getValue();
            if (specialtyName == null) throw new RuntimeException("يجب اختيار التخصص");
            doctor.setSpecialtyId(doctorDAO.getSpecialtyIdByName(specialtyName));
            
            doctor.setConsultationFee(new BigDecimal(feeField.getText()));
            doctor.setWorkStart(LocalTime.parse(workStartComboBox.getValue()));
            doctor.setWorkEnd(LocalTime.parse(workEndComboBox.getValue()));
            doctor.setAvailable(true);

            int selectedUserId = getSelectedUserId();
            if (selectedUserId == -1) throw new RuntimeException("يجب اختيار المستخدم");
            doctor.setUserId(selectedUserId);

            doctorService.addDoctor(doctor);
            
            if (onSaveCallback != null) onSaveCallback.run();
            dialogStage.close();
        } catch (NumberFormatException e) {
            showError("تأكد من إدخال أرقام صحيحة للأجرة");
        } catch (Exception e) {
            showError(e.getMessage());
        }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(message);
        alert.showAndWait();
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }
}