package com.pulsehms.ui;

import com.pulsehms.model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import com.pulsehms.controller.AuthController;

public class AuthUI {

    AuthController authController = new AuthController();

    @FXML private TextField userIDinput;
    @FXML private TextField passwordInput;
    @FXML private Button loginButton;
    @FXML private Label messageLabel;

    @FXML
    void onloginbuttonClick() {
        String userID = userIDinput.getText();
        String password = passwordInput.getText();
        boolean success = authController.login(userID, password);
        if (success) {
            User user = authController.getCurrentUser();
            String name = user.getUsername();
            messageLabel.setText("Login Successful. Welcome " + name);
        }
        else{
            messageLabel.setText("Login Failed");
        }
    }
}