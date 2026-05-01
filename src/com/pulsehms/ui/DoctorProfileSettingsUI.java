package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DoctorProfileSettingsUI {

    @FXML
    private Button submitChangesButton;

    @FXML
    private Button resetButton;

    @FXML
    private Button backButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onSubmitChangesClick(ActionEvent event) {
        System.out.println("submitChangesButton has been pressed");
    }

    @FXML
    void onResetClick(ActionEvent event) {
        System.out.println("resetButton has been pressed");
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