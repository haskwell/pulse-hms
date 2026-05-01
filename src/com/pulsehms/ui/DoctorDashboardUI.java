package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DoctorDashboardUI {

    @FXML
    private Button viewPatientsButton;

    @FXML
    private Button prescriptionButton;

    @FXML
    private Button admissionDischargeButton;

    @FXML
    private Button profileSettingsButton;

    @FXML
    private Button refreshButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onViewPatientsClick(ActionEvent event) {
        System.out.println("viewPatientsButton has been pressed");
    }

    @FXML
    void onPrescriptionClick(ActionEvent event) {
        System.out.println("prescriptionButton has been pressed");
    }

    @FXML
    void onAdmissionDischargeClick(ActionEvent event) {
        System.out.println("admissionDischargeButton has been pressed");
    }

    @FXML
    void onProfileSettingsClick(ActionEvent event) {
        System.out.println("profileSettingsButton has been pressed");
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("refreshButton has been pressed");
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }
}