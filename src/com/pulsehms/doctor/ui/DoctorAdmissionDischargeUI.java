package com.pulsehms.doctor.ui;

import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import com.pulsehms.shared.util.SceneNavigator;

public class DoctorAdmissionDischargeUI {

    @FXML private Button searchPatientButton;
    @FXML private Button submitRequestButton;
    @FXML private Button refreshButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private TextField searchPatientField;
    @FXML private TableView patientSelectTable;
    @FXML private TableColumn pIdColumn;
    @FXML private TableColumn pNameColumn;
    @FXML private TableColumn pCnicColumn;
    @FXML private TableColumn pAgeColumn;
    @FXML private TableColumn pStatusColumn;
    @FXML private TableColumn pBedColumn;
    @FXML private Label selectedPatientLabel;
    @FXML private RadioButton admitRadio;
    @FXML private ToggleGroup requestTypeGroup;
    @FXML private RadioButton dischargeRadio;
    @FXML private TextArea reasonArea;
    @FXML private TableView myRequestsTable;
    @FXML private TableColumn reqIdColumn;
    @FXML private TableColumn reqTypeColumn;
    @FXML private TableColumn reqPatientColumn;
    @FXML private TableColumn reqDateColumn;
    @FXML private TableColumn reqStatusColumn;
    @FXML private Label statusLabel;

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        System.out.println("searchPatientButton has been pressed");
    }

    @FXML
    void onSubmitRequestClick(ActionEvent event) {
        System.out.println("submitRequestButton has been pressed");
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
