package com.pulsehms.admin.ui;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;
import javafx.scene.paint.Color;

import java.util.List;

public class AdminDashboardUI {

    AdminController adminController = AppFactory.createAdminController();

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
    @FXML private Label totalStaffLabel;
    @FXML private Label totalAdminsLabel;
    @FXML private Label pendingRequestsLabel;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        String adminName = Session.getCurrentUser() != null ? Session.getCurrentUser().getFirstName() : "Admin";
        welcomeLabel.setText("Welcome, " + adminName + "!");
        loadUserStatistics();
    }

    private void loadUserStatistics() {
        try {
            Response<List<Integer>> response = adminController.getUserCount();
            
            if (response.success() && response.data() != null) {
                List<Integer> counts = response.data();
                if (counts.size() >= 6) {
                    // Order: admin_count, doctor_count, nurse_count, staff_count, patient_count, total_count
                    totalAdminsLabel.setText(String.valueOf(counts.get(0)));
                    totalDoctorsLabel.setText(String.valueOf(counts.get(1)));
                    totalNursesLabel.setText(String.valueOf(counts.get(2)));
                    totalStaffLabel.setText(String.valueOf(counts.get(3)));
                    totalPatientsLabel.setText(String.valueOf(counts.get(4)));
                    totalUsersLabel.setText(String.valueOf(counts.get(5)));
                    
                    showStatus("Statistics loaded successfully", true);
                } else {
                    showStatus("Invalid statistics data received", false);
                }
            } else {
                showStatus("Failed to load user statistics: " + response.message(), false);
            }
        } catch (Exception e) {
            showStatus("Error loading statistics: " + e.getMessage(), false);
        }
    }

    private void showStatus(String message, boolean success) {
        statusLabel.setText(message);
        statusLabel.setTextFill(success ? Color.GREEN : Color.RED);
    }

    @FXML
    void onVerifyRequestsClick(ActionEvent event) {
        SceneNavigator.switchTo(SceneNavigator.ADMIN_VERIFY, event);
    }

    @FXML
    void onManageUsersClick(ActionEvent event) {
        SceneNavigator.switchTo(SceneNavigator.ADMIN_MANAGE_USERS, event);
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        loadUserStatistics();
        showStatus("Statistics refreshed", true);
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}
