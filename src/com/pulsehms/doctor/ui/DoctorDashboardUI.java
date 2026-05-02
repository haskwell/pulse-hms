package com.pulsehms.doctor.ui;

import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class DoctorDashboardUI {

    @FXML private Button backButton;
    @FXML private Button viewPatientsButton;
    @FXML private Button prescriptionButton;
    @FXML private Button admissionDischargeButton;
    @FXML private Button profileSettingsButton;
    @FXML private Button refreshButton;
    @FXML private Button logoutButton;
    @FXML private Label doctorNameLabel;
    @FXML private Label todayAppointmentsLabel;
    @FXML private Label assignedPatientsLabel;
    @FXML private Label pendingVerifyLabel;
    @FXML private Label pendingAdmitLabel;
    @FXML private Label statusLabel;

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

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}
