package com.cliniccare.controller;

import com.cliniccare.model.User;
import com.cliniccare.service.AuthService;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Button loginButton;
    @FXML private Label errorLabel;

    private final AuthService authService = new AuthService();
    private final AppController appController = AppController.getInstance();

    @FXML
    private void handleLogin() {
        String username = usernameField.getText().trim();
        String password = passwordField.getText();

        errorLabel.setVisible(false);

        if (username.isEmpty() || password.isEmpty()) {
            showError("الرجاء إدخال اسم المستخدم وكلمة المرور");
            return;
        }

        try {
            User user = authService.login(username, password);
            appController.setCurrentUser(user);
            openMainDashboard();
        } catch (RuntimeException e) {
            showError(e.getMessage());
            e.printStackTrace();
        }
    }

    private void showError(String message) {
        errorLabel.setText(message);
        errorLabel.setVisible(true);
    }

    private void openMainDashboard() {
        try {
            Stage stage = (Stage) loginButton.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/cliniccare/view/main_dashboard.fxml"));
            Parent root = loader.load();
            Scene scene = new Scene(root, 1100, 700);
            scene.getStylesheets().add(getClass().getResource("/css/cliniccare.css").toExternalForm());
            stage.setScene(scene);
            stage.setTitle("ClinicCare - لوحة التحكم");
            stage.setResizable(true);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("فشل تحميل لوحة التحكم: " + e.getMessage(), e);
        }
    }
}
