package com.pulsehms.staff.ui;

import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class AssignNurseUI {

    @FXML private Button searchPatientButton;
    @FXML private Button searchNurseButton;
    @FXML private Button assignNurseButton;
    @FXML private Button refreshButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label titleLabel;
    @FXML private TextField searchPatientField;
    @FXML private TableView admittedPatientsTable;
    @FXML private TableColumn patientIdColumn;
    @FXML private TableColumn patientNameColumn;
    @FXML private TableColumn wardColumn;
    @FXML private TableColumn currentNurseColumn;
    @FXML private TableColumn admissionDateColumn;
    @FXML private TextField searchNurseField;
    @FXML private TableView availableNursesTable;
    @FXML private TableColumn nurseIdColumn;
    @FXML private TableColumn nurseNameColumn;
    @FXML private TableColumn currentPatientsColumn;
    @FXML private TableColumn nurseStatusColumn;
    @FXML private Label statusLabel;

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        System.out.println("searchPatientButton has been pressed");
    }

    @FXML
    void onSearchNurseClick(ActionEvent event) {
        System.out.println("searchNurseButton has been pressed");
    }

    @FXML
    void onAssignNurseClick(ActionEvent event) {
        System.out.println("assignNurseButton has been pressed");
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("refreshButton has been pressed");
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }
}
