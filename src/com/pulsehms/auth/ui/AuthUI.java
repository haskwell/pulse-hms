package com.pulsehms.auth.ui;

import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.User;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import com.pulsehms.auth.controller.AuthController;

public class AuthUI {

    AuthController authController = new AuthController();

    @FXML private Button backButton;
    @FXML private TextField usernameInput;
    @FXML private TextField passwordInput;
    @FXML private Button loginButton;
    @FXML private Button registerButton;
    @FXML private Label messageLabel;

    @FXML
    void onLoginButtonClick(ActionEvent event) {
        String username = usernameInput.getText();
        String password = passwordInput.getText();
        Response<User> response = authController.login(username, password);
        if (response.success()) {
            if(response.data().getRole().equals("Admin")) {
                SceneNavigator.switchTo(SceneNavigator.ADMIN_DASHBOARD, event);
            }
            else if(response.data().getRole().equals("Nurse")) {
                SceneNavigator.switchTo(SceneNavigator.NURSE_DASHBOARD, event);
            }
            else if(response.data().getRole().equals("Doctor")) {
                SceneNavigator.switchTo(SceneNavigator.DOCTOR_DASHBOARD, event);
            }
            else if(response.data().getRole().equals("Patient")) {
                SceneNavigator.switchTo(SceneNavigator.PATIENT_DASHBOARD, event);
            }
            else if(response.data().getRole().equals("Staff")) {
                SceneNavigator.switchTo(SceneNavigator.STAFF_DASHBOARD, event);
            }
        }
        else{
            messageLabel.setText(response.message());
        }
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
    
    @FXML
    void onRegisterButtonClick(ActionEvent event) {
        SceneNavigator.switchTo(SceneNavigator.PATIENT_REGISTER, event);
    }
}