package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DoctorAdmissionDischargeUI {

    @FXML
    private Button searchPatientButton;

    @FXML
    private Button submitRequestButton;

    @FXML
    private Button refreshButton;

    @FXML
    private Button backButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        System.out.println("searchPatientButton has been pressed");
    }

    @FXML
    void onSubmitRequestClick(ActionEvent event) {
        System.out.println("submitRequestButton has been pressed");
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("refreshButton has been pressed");
    }

    @FXML
    void onBackClick(ActionEvent event) {
        System.out.println("backButton has been pressed");
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }
}