package com.cliniccare.cliniccare;

import com.cliniccare.controller.AppController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    private static AppController appController = new AppController();

    @Override
    public void start(Stage primaryStage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/cliniccare/view/login.fxml"));
        Parent root = loader.load();

        Scene scene = new Scene(root, 900, 600);
        scene.getStylesheets().add(getClass().getResource("/css/cliniccare.css").toExternalForm());

        primaryStage.setTitle("ClinicCare - نظام إدارة العيادات");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false);
        primaryStage.show();
    }

    public static AppController getAppController() {
        return appController;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
