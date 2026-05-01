package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AdmissionDischargeUI {

    @FXML
    private Button searchButton;

    @FXML
    private Button clearSearchButton;

    @FXML
    private Button confirmAdmissionButton;

    @FXML
    private Button confirmDischargeButton;

    @FXML
    private Button refreshButton;

    @FXML
    private Button backButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onSearchClick(ActionEvent event) {
        System.out.println("searchButton has been pressed");
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        System.out.println("clearSearchButton has been pressed");
    }

    @FXML
    void onConfirmAdmissionClick(ActionEvent event) {
        System.out.println("confirmAdmissionButton has been pressed");
    }

    @FXML
    void onConfirmDischargeClick(ActionEvent event) {
        System.out.println("confirmDischargeButton has been pressed");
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