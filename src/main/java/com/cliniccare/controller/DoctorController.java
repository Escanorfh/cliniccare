package com.cliniccare.controller;

import com.cliniccare.model.Doctor;
import com.cliniccare.service.DoctorService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class DoctorController {
    @FXML private TableView<Doctor> doctorTable;
    @FXML private TableColumn<Doctor, String> nameColumn;
    @FXML private TableColumn<Doctor, String> specialtyColumn;
    @FXML private TableColumn<Doctor, String> phoneColumn;
    @FXML private TableColumn<Doctor, String> workStartColumn;
    @FXML private TableColumn<Doctor, String> workEndColumn;
    @FXML private TableColumn<Doctor, String> feeColumn;
    @FXML private TextField searchField;

    private DoctorService doctorService = new DoctorService();

    @FXML
    public void initialize() {
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        specialtyColumn.setCellValueFactory(new PropertyValueFactory<>("specialtyName"));
        phoneColumn.setCellValueFactory(new PropertyValueFactory<>("phone"));
        workStartColumn.setCellValueFactory(new PropertyValueFactory<>("workStart"));
        workEndColumn.setCellValueFactory(new PropertyValueFactory<>("workEnd"));
        feeColumn.setCellValueFactory(new PropertyValueFactory<>("consultationFee"));
        loadDoctors();
    }

    private void loadDoctors() {
        doctorTable.setItems(FXCollections.observableArrayList(doctorService.getAllDoctors()));
    }

    @FXML
    private void handleAddDoctor() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/cliniccare/view/add_doctor.fxml"));
            javafx.scene.Parent page = loader.load();
            Stage dialogStage = new Stage();
            dialogStage.setTitle("إضافة طبيب جديد");
            dialogStage.setScene(new javafx.scene.Scene(page));
            
            AddDoctorController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setOnSaveCallback(this::loadDoctors);
            
            dialogStage.showAndWait();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
}
