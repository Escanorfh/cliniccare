package com.cliniccare.controller;

import com.cliniccare.model.Patient;
import com.cliniccare.service.PatientService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class PatientController {
    @FXML private TableView<Patient> patientTable;
    @FXML private TableColumn<Patient, String> nameColumn;
    @FXML private TableColumn<Patient, String> phoneColumn;
    @FXML private TableColumn<Patient, String> genderColumn;
    @FXML private TextField searchField;

    private PatientService patientService = new PatientService();

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        genderColumn.setCellValueFactory(new PropertyValueFactory<>("gender"));
        loadPatients();
    }

    private void loadPatients() {
        patientTable.setItems(FXCollections.observableArrayList(patientService.getAllPatients()));
    }

    @FXML
    private void handleAddPatient() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/cliniccare/view/add_patient.fxml"));
            Parent page = loader.load();
            Stage dialogStage = new Stage();
            dialogStage.setTitle("إضافة مريض جديد");
            dialogStage.setScene(new Scene(page));

            AddPatientController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setOnSaveCallback(this::loadPatients);

            dialogStage.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}