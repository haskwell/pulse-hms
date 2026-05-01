package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class PatientAppointmentUI {

    @FXML
    private Button searchDoctorsButton;

    @FXML
    private Button bookButton;

    @FXML
    private Button cancelAppointmentButton;

    @FXML
    private Button refreshButton;

    @FXML
    private Button backButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onSearchDoctorsClick(ActionEvent event) {
        System.out.println("searchDoctorsButton has been pressed");
    }

    @FXML
    void onBookAppointmentClick(ActionEvent event) {
        System.out.println("bookButton has been pressed");
    }

    @FXML
    void onCancelAppointmentClick(ActionEvent event) {
        System.out.println("cancelAppointmentButton has been pressed");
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