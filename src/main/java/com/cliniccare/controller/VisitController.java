package com.cliniccare.controller;

import com.cliniccare.model.Visit;
import com.cliniccare.service.VisitService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class VisitController {
    @FXML private TableView<Visit> visitTable;
    @FXML private TableColumn<Visit, String> dateColumn;
    @FXML private TableColumn<Visit, String> complaintColumn;
    @FXML private TableColumn<Visit, String> diagnosisColumn;
    @FXML private TableColumn<Visit, String> notesColumn;
    @FXML private TableColumn<Visit, String> totalFeeColumn;

    private VisitService visitService = new VisitService();

    @FXML
    public void initialize() {
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("visitDate"));
        complaintColumn.setCellValueFactory(new PropertyValueFactory<>("complaint"));
        diagnosisColumn.setCellValueFactory(new PropertyValueFactory<>("diagnosis"));
        notesColumn.setCellValueFactory(new PropertyValueFactory<>("notes"));
        totalFeeColumn.setCellValueFactory(new PropertyValueFactory<>("totalFee"));
        loadVisits();
    }

    @FXML
    private void loadVisits() {
        visitTable.setItems(FXCollections.observableArrayList(visitService.getAllVisits()));
    }

    @FXML
    public void handleAddVisit() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/cliniccare/view/add_visit.fxml"));
            javafx.scene.Parent page = loader.load();
            Stage dialogStage = new Stage();
            dialogStage.setTitle("إضافة زيارة جديدة");
            dialogStage.setScene(new javafx.scene.Scene(page));

            AddVisitController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setOnSaveCallback(this::loadVisits);

            dialogStage.showAndWait();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
}
