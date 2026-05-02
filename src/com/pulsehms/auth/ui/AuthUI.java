package com.pulsehms.auth.ui;

import com.pulsehms.shared.model.User;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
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
    @FXML private Label messageLabel;

    @FXML
    void onLoginButtonClick(ActionEvent event) {
        String username = usernameInput.getText();
        String password = passwordInput.getText();
        Response<User> response = authController.login(username, password);
        if (response.success()) {
            SceneNavigator.switchTo(SceneNavigator.DASHBOARD, event);
        }
        else{
            messageLabel.setText(response.message());
        }
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}