package com.cliniccare.controller;

import com.cliniccare.model.Appointment;
import com.cliniccare.service.AppointmentService;
import com.cliniccare.service.PatientService;
import com.cliniccare.service.DoctorService;
import com.cliniccare.model.Patient;
import com.cliniccare.model.Doctor;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class AddAppointmentController {
    @FXML private ComboBox<String> patientComboBox;
    @FXML private ComboBox<String> doctorComboBox;
    @FXML private DatePicker appointmentDatePicker;
    @FXML private ComboBox<String> durationComboBox;
    @FXML private TextField reasonField;

    private Stage dialogStage;
    private Runnable onSaveCallback;
    private AppointmentService appointmentService = new AppointmentService();
    private PatientService patientService = new PatientService();
    private DoctorService doctorService = new DoctorService();

    // Map من الاسم إلى الـ ID للمرضى والأطباء
    private Map<String, Integer> patientIdMap = new HashMap<>();
    private Map<String, Integer> doctorIdMap = new HashMap<>();

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setOnSaveCallback(Runnable onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    @FXML
    public void initialize() {
        // تحميل قائمة المرضى
        List<Patient> patients = patientService.getAllPatients();
        for (Patient p : patients) {
            patientComboBox.getItems().add(p.getFullName() + " (ID: " + p.getPatientId() + ")");
            patientIdMap.put(p.getFullName() + " (ID: " + p.getPatientId() + ")", p.getPatientId());
        }

        // تحميل قائمة الأطباء
        List<Doctor> doctors = doctorService.getAllDoctors();
        for (Doctor d : doctors) {
            doctorComboBox.getItems().add(d.getFullName() + " (ID: " + d.getDoctorId() + ")");
            doctorIdMap.put(d.getFullName() + " (ID: " + d.getDoctorId() + ")", d.getDoctorId());
        }

        // تحميل خيارات المدة
        durationComboBox.setItems(FXCollections.observableArrayList("15", "30", "45", "60", "90"));
        durationComboBox.getSelectionModel().select("30"); // قيمة افتراضية
    }

    @FXML
    private void handleSave() {
        try {
            // التحقق من اختيار المريض
            String selectedPatient = patientComboBox.getSelectionModel().getSelectedItem();
            if (selectedPatient == null) {
                throw new RuntimeException("يرجى اختيار المريض");
            }

            // التحقق من اختيار الطبيب
            String selectedDoctor = doctorComboBox.getSelectionModel().getSelectedItem();
            if (selectedDoctor == null) {
                throw new RuntimeException("يرجى اختيار الطبيب");
            }

            // التحقق من اختيار التاريخ
            LocalDate selectedDate = appointmentDatePicker.getValue();
            if (selectedDate == null) {
                throw new RuntimeException("يرجى اختيار تاريخ الموعد");
            }

            // التحقق من اختيار المدة
            String selectedDuration = durationComboBox.getSelectionModel().getSelectedItem();
            if (selectedDuration == null) {
                throw new RuntimeException("يرجى اختيار مدة الزيارة");
            }

            Appointment appointment = new Appointment();
            appointment.setPatientId(patientIdMap.get(selectedPatient));
            appointment.setDoctorId(doctorIdMap.get(selectedDoctor));
            appointment.setAppointmentDate(LocalDateTime.of(selectedDate, LocalTime.now()));
            appointment.setDurationMin(Integer.parseInt(selectedDuration));
            appointment.setReason(reasonField.getText());
            appointment.setStatus("Pending");
            appointment.setCreatedBy(1); // يمكن استبداله بـ logged user id

            appointmentService.bookAppointment(appointment);

            if (onSaveCallback != null) {
                onSaveCallback.run();
            }
            dialogStage.close();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("خطأ في الحجز");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }
}