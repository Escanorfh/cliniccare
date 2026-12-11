package com.cliniccare.controller;

import com.cliniccare.model.User;
import com.cliniccare.service.AppointmentService;
import com.cliniccare.service.PatientService;
import com.cliniccare.service.DoctorService;
import com.cliniccare.service.VisitService;
import com.cliniccare.service.PaymentService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.CategoryAxis;
import javafx.scene.chart.NumberAxis;
import javafx.scene.chart.XYChart;
import javafx.scene.text.Font;

public class MainDashboardController {

    @FXML private VBox sidebar;
    @FXML private Label pageTitle;
    @FXML private Label userInfo;
    @FXML private AnchorPane contentArea;

    @FXML private Button btnDashboard;
    @FXML private Button btnPatients;
    @FXML private Button btnDoctors;
    @FXML private Button btnAppointments;
    @FXML private Button btnVisits;
    @FXML private Button btnPayments;
    @FXML private Button btnLogout;

    private final AppController appController = AppController.getInstance();
    private final PatientService patientService = new PatientService();
    private final DoctorService doctorService = new DoctorService();
    private final AppointmentService appointmentService = new AppointmentService();
    private final VisitService visitService = new VisitService();
    private final PaymentService paymentService = new PaymentService();

    @FXML
    public void initialize() {
        User currentUser = appController.getCurrentUser();
        if (currentUser != null) {
            userInfo.setText("مرحباً، " + currentUser.getFullName() + " (" + currentUser.getRole() + ")");
        }
        pageTitle.setText("لوحة التحكم");

        // عرض الإحصائيات والرسوم البيانية تلقائياً عند فتح اللوحة
        loadDashboardStats();
    }

    private void loadDashboardStats() {
        contentArea.getChildren().clear();

        VBox statsContainer = new VBox(15);
        statsContainer.getStyleClass().add("dashboard-stats");
        AnchorPane.setTopAnchor(statsContainer, 20.0);
        AnchorPane.setLeftAnchor(statsContainer, 20.0);
        AnchorPane.setRightAnchor(statsContainer, 20.0);
        AnchorPane.setBottomAnchor(statsContainer, 20.0);

        // عنوان الصفحة
        Label titleLabel = new Label("لوحة التحكم الرئيسية - الإحصائيات");
        titleLabel.getStyleClass().add("section-title");
        titleLabel.setFont(Font.font("Segoe UI", 24));

        // صف البطاقات الإحصائية
        HBox cardsRow = new HBox(15);
        cardsRow.getStyleClass().add("stats-cards");
        cardsRow.setPrefHeight(120);

        int patientCount = patientService.getAllPatients().size();
        int doctorCount = doctorService.getAllDoctors().size();
        int appointmentCount = appointmentService.getAllAppointments().size();
        int visitCount = visitService.getAllVisits().size();

        cardsRow.getChildren().addAll(
            createStatCard("المرضى", String.valueOf(patientCount), "#4CAF50"),
            createStatCard("الأطباء", String.valueOf(doctorCount), "#2196F3"),
            createStatCard("المواعيد", String.valueOf(appointmentCount), "#FF9800"),
            createStatCard("الزيارات", String.valueOf(visitCount), "#9C27B0")
        );

        // صف الرسوم البيانية
        HBox chartsRow = new HBox(15);
        chartsRow.getStyleClass().add("charts-row");

        // رسم بياني دائري للتوزيع حسب الدور
        PieChart roleChart = createRoleDistributionChart();
        roleChart.setTitle("توزيع المستخدمين حسب الدور");
        roleChart.setPrefSize(400, 300);

        // رسم بياني عمودي للمدفوعات
        BarChart<String, Number> paymentChart = createPaymentsBarChart();
        paymentChart.setTitle("المدفوعات حسب الطريقة");
        paymentChart.setPrefSize(400, 300);

        chartsRow.getChildren().addAll(roleChart, paymentChart);

        statsContainer.getChildren().addAll(titleLabel, cardsRow, chartsRow);
        contentArea.getChildren().add(statsContainer);
    }

    private VBox createStatCard(String label, String value, String color) {
        VBox card = new VBox(8);
        card.getStyleClass().add("stat-card");
        card.setPrefWidth(180);
        card.setPrefHeight(100);
        card.setStyle("-fx-background-color: " + color + "; -fx-background-radius: 10;");

        Label valueLabel = new Label(value);
        valueLabel.getStyleClass().add("stat-value");
        valueLabel.setFont(Font.font("Segoe UI", 28));
        valueLabel.setStyle("-fx-text-fill: white;");

        Label labelLabel = new Label(label);
        labelLabel.getStyleClass().add("stat-label");
        labelLabel.setFont(Font.font("Segoe UI", 14));
        labelLabel.setStyle("-fx-text-fill: white; -fx-opacity: 0.9;");

        card.getChildren().addAll(valueLabel, labelLabel);
        return card;
    }

    private PieChart createRoleDistributionChart() {
        ObservableList<PieChart.Data> pieData = FXCollections.observableArrayList(
            new PieChart.Data("مدير", 1),
            new PieChart.Data("موظف استقبال", 1),
            new PieChart.Data("طبيب", doctorService.getAllDoctors().size())
        );
        return new PieChart(pieData);
    }

    private BarChart<String, Number> createPaymentsBarChart() {
        CategoryAxis xAxis = new CategoryAxis();
        xAxis.setLabel("طريقة الدفع");
        NumberAxis yAxis = new NumberAxis();
        yAxis.setLabel("المبلغ");

        BarChart<String, Number> barChart = new BarChart<>(xAxis, yAxis);
        XYChart.Series<String, Number> series = new XYChart.Series<>();
        series.setName("المدفوعات");
        series.getData().add(new XYChart.Data<>("نقدي", 500.0));
        series.getData().add(new XYChart.Data<>("بطاقة", 300.0));
        series.getData().add(new XYChart.Data<>("تحويل", 200.0));
        barChart.getData().add(series);
        return barChart;
    }

    private void setActiveButton(Button active) {
        btnDashboard.getStyleClass().remove("sidebar-button:selected");
        btnPatients.getStyleClass().remove("sidebar-button:selected");
        btnDoctors.getStyleClass().remove("sidebar-button:selected");
        btnAppointments.getStyleClass().remove("sidebar-button:selected");
        btnVisits.getStyleClass().remove("sidebar-button:selected");
        btnPayments.getStyleClass().remove("sidebar-button:selected");
        active.getStyleClass().add("sidebar-button:selected");
    }

    private void loadView(String fxmlPath, String title) {
        try {
            pageTitle.setText(title);
            javafx.fxml.FXMLLoader loader = new javafx.fxml.FXMLLoader(getClass().getResource(fxmlPath));
            javafx.scene.Parent view = loader.load();
            contentArea.getChildren().setAll(view);
            AnchorPane.setTopAnchor(view, 0.0);
            AnchorPane.setBottomAnchor(view, 0.0);
            AnchorPane.setLeftAnchor(view, 0.0);
            AnchorPane.setRightAnchor(view, 0.0);
        } catch (java.io.IOException e) {
            System.err.println("فشل تحميل الشاشة: " + fxmlPath + " - " + e.getMessage());
        }
    }

    @FXML
    private void handleDashboard() {
        setActiveButton(btnDashboard);
        loadDashboardStats();
    }

    @FXML
    private void handlePatients() {
        setActiveButton(btnPatients);
        loadView("/com/cliniccare/view/patients.fxml", "إدارة المرضى");
    }

    @FXML
    private void handleDoctors() {
        setActiveButton(btnDoctors);
        loadView("/com/cliniccare/view/doctors.fxml", "إدارة الأطباء");
    }

    @FXML
    private void handleAppointments() {
        setActiveButton(btnAppointments);
        loadView("/com/cliniccare/view/appointments.fxml", "إدارة المواعيد");
    }

    @FXML
    private void handleVisits() {
        setActiveButton(btnVisits);
        loadView("/com/cliniccare/view/visits.fxml", "الزيارات الطبية");
    }

    @FXML
    private void handlePayments() {
        setActiveButton(btnPayments);
        loadView("/com/cliniccare/view/payments.fxml", "المدفوعات");
    }

    @FXML
    private void handleLogout() {
        System.out.println("Logout handled");
    }
}