package com.cliniccare.controller;

import com.cliniccare.model.Payment;
import com.cliniccare.service.PaymentService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

public class PaymentController {
    @FXML private TableView<Payment> paymentTable;
    @FXML private TableColumn<Payment, Number> visitIdColumn;
    @FXML private TableColumn<Payment, String> amountColumn;
    @FXML private TableColumn<Payment, String> methodColumn;
    @FXML private TableColumn<Payment, String> dateColumn;

    private PaymentService paymentService = new PaymentService();

    @FXML
    public void initialize() {
        visitIdColumn.setCellValueFactory(new PropertyValueFactory<>("visitId"));
        amountColumn.setCellValueFactory(new PropertyValueFactory<>("amountPaid"));
        methodColumn.setCellValueFactory(new PropertyValueFactory<>("method"));
        dateColumn.setCellValueFactory(new PropertyValueFactory<>("paidAt"));
        loadPayments();
    }

    private void loadPayments() {
        paymentTable.setItems(FXCollections.observableArrayList(paymentService.getAllPayments()));
    }

    @FXML
    public void handleAddPayment() {
        try {
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource("/com/cliniccare/view/add_payment.fxml"));
            javafx.scene.Parent page = loader.load();
            Stage dialogStage = new Stage();
            dialogStage.setTitle("إضافة دفعة جديدة");
            dialogStage.setScene(new javafx.scene.Scene(page));

            AddPaymentController controller = loader.getController();
            controller.setDialogStage(dialogStage);
            controller.setOnSaveCallback(this::loadPayments);

            dialogStage.showAndWait();
        } catch (java.io.IOException e) {
            e.printStackTrace();
        }
    }
}
