package com.cliniccare.controller;

import com.cliniccare.model.Visit;
import com.cliniccare.service.VisitService;
import com.cliniccare.service.AppointmentService;
import com.cliniccare.model.Appointment;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddVisitController {
    @FXML private ComboBox<String> appointmentComboBox;
    @FXML private TextField complaintField;
    @FXML private TextField diagnosisField;
    @FXML private TextField notesField;
    @FXML private TextField totalFeeField;

    private Stage dialogStage;
    private Runnable onSaveCallback;
    private VisitService visitService = new VisitService();
    private AppointmentService appointmentService = new AppointmentService();

    // Map من نص الموعد المعروض إلى معرف الموعد
    private Map<String, Integer> appointmentIdMap = new HashMap<>();

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setOnSaveCallback(Runnable onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    @FXML
    public void initialize() {
        // جلب المواعيد المتاحة (Pending)
        List<Appointment> appointments = appointmentService.getAllAppointments();
        for (Appointment a : appointments) {
            String displayText = "معرّف: " + a.getAppointmentId() + " - التاريخ: " + a.getAppointmentDate() + " - المريض: " + (a.getPatientName() != null ? a.getPatientName() : "غير محدد");
            appointmentComboBox.getItems().add(displayText);
            appointmentIdMap.put(displayText, a.getAppointmentId());
        }
    }

    @FXML
    private void handleSave() {
        try {
            String selectedAppointment = appointmentComboBox.getSelectionModel().getSelectedItem();
            if (selectedAppointment == null) {
                throw new RuntimeException("يرجى اختيار الموعد");
            }

            Visit visit = new Visit();
            visit.setAppointmentId(appointmentIdMap.get(selectedAppointment));
            // يتم أخذ تاريخ الزيارة من تاريخ الموعد المحدد (أو يمكن إضافة DatePicker إذا لزم الأمر)
            visit.setVisitDate(getSelectedAppointmentDate(selectedAppointment));
            visit.setComplaint(complaintField.getText());
            visit.setDiagnosis(diagnosisField.getText());
            visit.setNotes(notesField.getText());
            String feeText = totalFeeField.getText();
            visit.setTotalFee(feeText.isEmpty() ? BigDecimal.ZERO : new BigDecimal(feeText));
            visit.setDiscount(BigDecimal.ZERO);

            visitService.createVisit(visit);

            if (onSaveCallback != null) {
                onSaveCallback.run();
            }
            dialogStage.close();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("خطأ في إضافة الزيارة");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    private java.time.LocalDateTime getSelectedAppointmentDate(String selectedAppointment) {
        List<Appointment> appointments = appointmentService.getAllAppointments();
        for (Appointment a : appointments) {
            String displayText = "معرّف: " + a.getAppointmentId() + " - التاريخ: " + a.getAppointmentDate() + " - المريض: " + (a.getPatientName() != null ? a.getPatientName() : "غير محدد");
            if (displayText.equals(selectedAppointment)) {
                return a.getAppointmentDate();
            }
        }
        return java.time.LocalDateTime.now();
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }
}