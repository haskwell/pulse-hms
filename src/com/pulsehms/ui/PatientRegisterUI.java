package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class PatientRegisterUI {

    @FXML
    private Button registerButton;

    @FXML
    private Button clearButton;

    @FXML
    private Button backToLoginButton;

    @FXML
    void onRegisterClick(ActionEvent event) {
        System.out.println("registerButton has been pressed");
    }

    @FXML
    void onClearClick(ActionEvent event) {
        System.out.println("clearButton has been pressed");
    }

    @FXML
    void onBackToLoginClick(ActionEvent event) {
        System.out.println("backToLoginButton has been pressed");
    }
}