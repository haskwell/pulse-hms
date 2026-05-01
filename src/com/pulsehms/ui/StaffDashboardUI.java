package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class StaffDashboardUI {

    @FXML
    private Button admissionDischargeButton;

    @FXML
    private Button assignNurseButton;

    @FXML
    private Button walkInAppointmentButton;

    @FXML
    private Button refreshButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onAdmissionDischargeClick(ActionEvent event) {
        System.out.println("admissionDischargeButton has been pressed");
    }

    @FXML
    void onAssignNurseClick(ActionEvent event) {
        System.out.println("assignNurseButton has been pressed");
    }

    @FXML
    void onWalkInAppointmentClick(ActionEvent event) {
        System.out.println("walkInAppointmentButton has been pressed");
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