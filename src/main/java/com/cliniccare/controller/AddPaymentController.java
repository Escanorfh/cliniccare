package com.cliniccare.controller;

import com.cliniccare.dao.VisitDAO;
import com.cliniccare.model.Payment;
import com.cliniccare.model.Visit;
import com.cliniccare.service.PaymentService;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.util.StringConverter;
import javafx.stage.Stage;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public class AddPaymentController {
    @FXML private ComboBox<Visit> visitComboBox;
    @FXML private TextField amountPaidField;
    @FXML private ComboBox<String> methodComboBox;
    @FXML private TextField noteField;

    private Stage dialogStage;
    private Runnable onSaveCallback;
    private PaymentService paymentService = new PaymentService();
    private VisitDAO visitDAO = new VisitDAO();

    public void setDialogStage(Stage dialogStage) {
        this.dialogStage = dialogStage;
    }

    public void setOnSaveCallback(Runnable onSaveCallback) {
        this.onSaveCallback = onSaveCallback;
    }

    @FXML
    private void initialize() {
        // جلب جميع الزيارات لملء القائمة المنسدلة
        List<Visit> visits = visitDAO.getAllVisits();
        visitComboBox.setItems(FXCollections.observableArrayList(visits));

        // تحسين عرض العناصر في القائمة المنسدلة
        visitComboBox.setConverter(new StringConverter<Visit>() {
            @Override
            public String toString(Visit visit) {
                if (visit == null) return null;
                return "زيارة #" + visit.getVisitId() + " - " + visit.getVisitDate();
            }

            @Override
            public Visit fromString(String string) {
                return null;
            }
        });

        // تعبئة طرق الدفع
        methodComboBox.setItems(FXCollections.observableArrayList("نقداً", "بطاقة", "تحويل"));
    }

    @FXML
    private void handleSave() {
        try {
            Visit selectedVisit = visitComboBox.getValue();
            if (selectedVisit == null) {
                throw new RuntimeException("يجب اختيار زيارة من القائمة");
            }

            Payment payment = new Payment();
            payment.setVisitId(selectedVisit.getVisitId());
            payment.setAmountPaid(new BigDecimal(amountPaidField.getText()));
            payment.setMethod(methodComboBox.getValue());
            payment.setPaidAt(LocalDateTime.now());
            payment.setReceivedBy(1);
            payment.setNote(noteField.getText());

            paymentService.recordPayment(payment);

            if (onSaveCallback != null) {
                onSaveCallback.run();
            }
            dialogStage.close();
        } catch (Exception e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("خطأ في إضافة الدفعة");
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    private void handleCancel() {
        dialogStage.close();
    }
}