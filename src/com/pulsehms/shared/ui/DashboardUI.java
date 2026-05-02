package com.pulsehms.shared.ui;

import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.Button;

public class DashboardUI {
    @FXML private Button backButton;
    @FXML private Label welcomeLabel;
    @FXML private Button logoutButton;

    @FXML
    void initialize() {
        String username = Session.getCurrentUser().getUsername();
        String role =  Session.getCurrentUser().getRole();
        welcomeLabel.setText("Welcome " + username + " | Role: " + role);
    }

    @FXML
    void onLogoutButtonClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}

