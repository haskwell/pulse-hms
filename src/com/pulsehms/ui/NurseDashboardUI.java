package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class NurseDashboardUI {

    @FXML
    private Button viewPatientRecordButton;

    @FXML
    private Button updatePatientHistoryButton;

    @FXML
    private Button refreshButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onViewPatientRecordClick(ActionEvent event) {
        System.out.println("viewPatientRecordButton has been pressed");
    }

    @FXML
    void onUpdatePatientHistoryClick(ActionEvent event) {
        System.out.println("updatePatientHistoryButton has been pressed");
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