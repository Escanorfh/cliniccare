package com.cliniccare.controller;

import com.cliniccare.model.Appointment;
import com.cliniccare.service.AppointmentService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.stage.Stage;

public class AppointmentController {
    @FXML private TableView<Appointment> appointmentTable;
    @FXML private TableColumn<Appointment, String> patientColumn;
    @FXML private TableColumn<Appointment, String> doctorColumn;
    @FXML private TableColumn<Appointment, String> dateColumn;
    @FXML private TableColumn<Appointment, String> durationColumn;
    @FXML private TableColumn<Appointment, String> statusColumn;

    private AppointmentService appointmentService = new AppointmentService();

    @FXML
    public void initialize() {
        patientColumn.setCellValueFactory(new PropertyValueFactory<>("patientName"));
        doctorColumn.setCellValueFactory(new PropertyValueFactory<>("doctorName"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentDate"));
        durationColumn.setCellValueFactory(new PropertyValueFactory<>("durationMin"));
        statusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        loadAppointments();
    }

    private void loadAppointments() {
        appointmentTable.setItems(FXCollections.observableArrayList(appointmentService.getAllAppointments()));
    }

    @FXML
    public void handleAddAppointment() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/cliniccare/view/add_appointment.fxml"));
            javafx.scene.Parent page = loader.load();
            Stage dialogStage = new Stage();
            dialogStage.setTitle("حجز موعد جديد");
            dialogStage.setScene(new javafx.scene.Scene(page));

            AddAppointmentController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setOnSaveCallback(this::loadAppointments);

            dialogStage.showAndWait();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
}
