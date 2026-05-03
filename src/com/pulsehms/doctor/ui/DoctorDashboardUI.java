package com.pulsehms.doctor.ui;

import com.pulsehms.shared.util.Session;
import javafx.scene.Scene;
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
        SceneNavigator.switchTo(SceneNavigator.DOCTOR_RECORDS, event);
    }

    @FXML
    void onPrescriptionClick(ActionEvent event) {
        SceneNavigator.switchTo(SceneNavigator.DOCTOR_PRESCRIPTION, event);
    }

    @FXML
    void onAdmissionDischargeClick(ActionEvent event) {
        SceneNavigator.switchTo(SceneNavigator.DOCTOR_ADMISSION_DISCHARGE, event);
    }

    @FXML
    void onProfileSettingsClick(ActionEvent event) {
        SceneNavigator.switchTo(SceneNavigator.DOCTOR_PROFILE, event);
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("refreshButton has been pressed");
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}
