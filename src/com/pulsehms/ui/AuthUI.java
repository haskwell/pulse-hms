package com.pulsehms.ui;

import com.pulsehms.model.User;
import com.pulsehms.util.Response;
import com.pulsehms.util.SceneNavigator;
import com.pulsehms.util.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import com.pulsehms.controller.AuthController;

public class AuthUI {

    AuthController authController = new AuthController();

    @FXML private TextField usernameInput;
    @FXML private TextField passwordInput;
    @FXML private Button loginButton;
    @FXML private Label messageLabel;

    @FXML
    void onLoginButtonClick() {
        String username = usernameInput.getText();
        String password = passwordInput.getText();
        Response<User> response = authController.login(username, password);
        if (response.success()) {
            SceneNavigator.switchTo("dashboard.fxml", "Dashboard", loginButton);
        }
        else{
            messageLabel.setText(response.message());
        }
    }
}