package com.pulsehms.ui;

import com.pulsehms.util.SceneNavigator;
import com.pulsehms.util.Session;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

public class DashboardUI {
    @FXML private Label welcomeLabel;
    @FXML private Button logoutButton;

    @FXML
    void initialize() {
        String username = Session.getInstance().getCurrentUser().getUsername();
        String role =  Session.getInstance().getCurrentUser().getRole();
        welcomeLabel.setText("Welcome " + username + " | Role: " + role);
    }

    @FXML
    void onLogoutButtonClick(){
        Session.getInstance().logout();
        SceneNavigator.switchTo("login.fxml", "Login", logoutButton);
    }
}
