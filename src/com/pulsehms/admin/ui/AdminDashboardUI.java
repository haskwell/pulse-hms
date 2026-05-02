package com.pulsehms.admin.ui;

import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class AdminDashboardUI {

    @FXML private Button backButton;
    @FXML private Button verifyRequestsButton;
    @FXML private Button manageUsersButton;
    @FXML private Button refreshButton;
    @FXML private Button logoutButton;
    @FXML private Label welcomeLabel;
    @FXML private Label adminNameLabel;
    @FXML private Label totalUsersLabel;
    @FXML private Label totalDoctorsLabel;
    @FXML private Label totalPatientsLabel;
    @FXML private Label totalNursesLabel;
    @FXML private Label pendingRequestsLabel;
    @FXML private Label statusLabel;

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

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}
