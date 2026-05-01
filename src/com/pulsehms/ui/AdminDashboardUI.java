package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AdminDashboardUI {

    @FXML
    private Button verifyRequestsButton;

    @FXML
    private Button manageUsersButton;

    @FXML
    private Button refreshButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onVerifyRequestsClick(ActionEvent event) {
        System.out.println("Verify Requests button has been pressed");
    }

    @FXML
    void onManageUsersClick(ActionEvent event) {
        System.out.println("Manage Users button has been pressed");
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("Refresh button has been pressed");
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("Logout button has been pressed");
    }
}