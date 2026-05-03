package com.pulsehms.nurse.ui;

import com.pulsehms.shared.util.Session;
import com.pulsehms.shared.model.Nurse;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class NurseDashboardUI {

    @FXML private Button backButton;
    @FXML private Button viewPatientRecordButton;
    @FXML private Button updatePatientHistoryButton;
    @FXML private Button refreshButton;
    @FXML private Button logoutButton;
    @FXML private Label welcomeLabel;
    @FXML private Label nurseNameLabel;
    @FXML private TableView assignedPatientsTable;
    @FXML private TableColumn patientIdColumn;
    @FXML private TableColumn patientNameColumn;
    @FXML private TableColumn wardColumn;
    @FXML private TableColumn doctorColumn;
    @FXML private TableColumn statusColumn;
    @FXML private TableColumn admissionDateColumn;
    @FXML private Label statusLabel;
    
    @FXML
    public void initialize() {
        Nurse currentNurse = Session.getCurrentNurse();
        if (currentNurse != null) {
            // Use nurse-specific fields
            nurseNameLabel.setText("Nurse " + currentNurse.getFirstName() + " " + currentNurse.getLastName());
            // You can now access nurse-specific fields like:
            // currentNurse.getNurseID()
            // currentNurse.getDepartmentID()
            // currentNurse.getShift()
        } else {
            nurseNameLabel.setText("Nurse");
        }
    }

    @FXML
    void onViewPatientRecordClick(ActionEvent event) {
        System.out.println("viewPatientRecordButton has been pressed");
    }

    @FXML
    void onUpdatePatientHistoryClick(ActionEvent event) {
        System.out.println("updatePatientHistoryButton has been pressed");
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("refreshButton has been pressed");
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}
