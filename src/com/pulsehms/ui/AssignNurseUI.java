package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AssignNurseUI {

    @FXML
    private Button searchPatientButton;

    @FXML
    private Button searchNurseButton;

    @FXML
    private Button assignNurseButton;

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
    void onSearchNurseClick(ActionEvent event) {
        System.out.println("searchNurseButton has been pressed");
    }

    @FXML
    void onAssignNurseClick(ActionEvent event) {
        System.out.println("assignNurseButton has been pressed");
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