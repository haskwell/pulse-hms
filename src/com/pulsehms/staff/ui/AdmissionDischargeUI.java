package com.pulsehms.staff.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class AdmissionDischargeUI {

    @FXML private Button searchButton;
    @FXML private Button clearSearchButton;
    @FXML private Button confirmAdmissionButton;
    @FXML private Button confirmDischargeButton;
    @FXML private Button refreshButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label titleLabel;
    @FXML private ComboBox filterTypeCombo;
    @FXML private TextField searchPatientField;
    @FXML private TableView requestsTable;
    @FXML private TableColumn requestIdColumn;
    @FXML private TableColumn requestTypeColumn;
    @FXML private TableColumn patientIdColumn;
    @FXML private TableColumn patientNameColumn;
    @FXML private TableColumn doctorNameColumn;
    @FXML private TableColumn requestDateColumn;
    @FXML private TableColumn requestStatusColumn;
    @FXML private Label bedAssignLabel;
    @FXML private ComboBox bedCombo;
    @FXML private Label statusLabel;

    @FXML
    void onSearchClick(ActionEvent event) {
        System.out.println("searchButton has been pressed");
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        System.out.println("clearSearchButton has been pressed");
    }

    @FXML
    void onConfirmAdmissionClick(ActionEvent event) {
        System.out.println("confirmAdmissionButton has been pressed");
    }

    @FXML
    void onConfirmDischargeClick(ActionEvent event) {
        System.out.println("confirmDischargeButton has been pressed");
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
