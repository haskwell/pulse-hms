package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DoctorPatientRecordsUI {

    @FXML
    private Button searchPatientButton;

    @FXML
    private Button clearSearchButton;

    @FXML
    private Button addRecordButton;

    @FXML
    private Button viewDetailsButton;

    @FXML
    private Button backButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        System.out.println("searchPatientButton has been pressed");
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        System.out.println("clearSearchButton has been pressed");
    }

    @FXML
    void onAddRecordClick(ActionEvent event) {
        System.out.println("addRecordButton has been pressed");
    }

    @FXML
    void onViewRecordDetailsClick(ActionEvent event) {
        System.out.println("viewDetailsButton has been pressed");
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