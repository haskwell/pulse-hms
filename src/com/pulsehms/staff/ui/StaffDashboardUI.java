package com.pulsehms.staff.ui;

import com.pulsehms.shared.util.Session;
import com.pulsehms.shared.model.Staff;
import javafx.scene.control.Label;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class StaffDashboardUI {

    @FXML private Button backButton;
    @FXML private Button admissionDischargeButton;
    @FXML private Button assignNurseButton;
    @FXML private Button walkInAppointmentButton;
    @FXML private Button refreshButton;
    @FXML private Button logoutButton;
    @FXML private Label welcomeLabel;
    @FXML private Label staffNameLabel;
    @FXML private Label totalAdmittedLabel;
    @FXML private Label pendingAdmissionsLabel;
    @FXML private Label pendingDischargesLabel;
    @FXML private Label availableBedsLabel;
    @FXML private Label statusLabel;
    
    @FXML
    public void initialize() {
        Staff currentStaff = Session.getCurrentStaff();
        if (currentStaff != null) {
            // Use staff-specific fields
            staffNameLabel.setText(currentStaff.getFirstName() + " " + currentStaff.getLastName());
            // You can now access staff-specific fields like:
            // currentStaff.getStaffID()
            // currentStaff.getDepartmentID()
            // currentStaff.getShift()
        } else {
            staffNameLabel.setText("Staff");
        }
    }

    @FXML
    void onAdmissionDischargeClick(ActionEvent event) {
        System.out.println("admissionDischargeButton has been pressed");
    }

    @FXML
    void onAssignNurseClick(ActionEvent event) {
        System.out.println("assignNurseButton has been pressed");
    }

    @FXML
    void onWalkInAppointmentClick(ActionEvent event) {
        SceneNavigator.switchTo(SceneNavigator.STAFF_WALKIN, event);
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("refreshButton has been pressed");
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
