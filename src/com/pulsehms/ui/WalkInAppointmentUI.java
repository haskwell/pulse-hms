package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class WalkInAppointmentUI {

    @FXML
    private Button checkExistingButton;

    @FXML
    private Button searchDoctorsButton;

    @FXML
    private Button bookAppointmentButton;

    @FXML
    private Button clearFormButton;

    @FXML
    private Button backButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onCheckExistingClick(ActionEvent event) {
        System.out.println("checkExistingButton has been pressed");
    }

    @FXML
    void onSearchDoctorsClick(ActionEvent event) {
        System.out.println("searchDoctorsButton has been pressed");
    }

    @FXML
    void onBookAppointmentClick(ActionEvent event) {
        System.out.println("bookAppointmentButton has been pressed");
    }

    @FXML
    void onClearFormClick(ActionEvent event) {
        System.out.println("clearFormButton has been pressed");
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