package com.cliniccare.controller;

import com.cliniccare.model.Patient;
import com.cliniccare.service.PatientService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

public class AddPatientController {
    @FXML private TextField nameField;
    @FXML private DatePicker dobField;
    @FXML private ComboBox<String> genderComboBox;
    @FXML private TextField phoneField;
    
    private Stage dialogStage;
    private Runnable onSaveCallback;
    private PatientService patientService = new PatientService();

    @FXML
    public void initialize() {
        genderComboBox.setItems(FXCollections.observableArrayList("M", "F"));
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
            Patient patient = new Patient();
            patient.setFullName(nameField.getText());
            patient.setDateOfBirth(dobField.getValue());
            patient.setGender(genderComboBox.getValue());
            patient.setPhone(phoneField.getText());
            patient.setActive(true); // المريض مضاف ومنتفع افتراضياً
            
            patientService.registerPatient(patient);
            
            if (onSaveCallback != null) {
                onSaveCallback.run();
            }
            dialogStage.close();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("خطأ");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }
}