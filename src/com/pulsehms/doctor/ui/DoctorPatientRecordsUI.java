package com.pulsehms.doctor.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class DoctorPatientRecordsUI {

    @FXML private Button searchPatientButton;
    @FXML private Button clearSearchButton;
    @FXML private Button addRecordButton;
    @FXML private Button viewDetailsButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private TextField searchPatientField;
    @FXML private TableView patientsTable;
    @FXML private TableColumn patientIdColumn;
    @FXML private TableColumn patientNameColumn;
    @FXML private TableColumn patientCnicColumn;
    @FXML private TableColumn patientAgeColumn;
    @FXML private TableColumn patientGenderColumn;
    @FXML private TableColumn patientPhoneColumn;
    @FXML private TableColumn patientStatusColumn;
    @FXML private Label selectedPatientNameLabel;
    @FXML private Label selectedPatientIdLabel;
    @FXML private Label selectedPatientStatusLabel;
    @FXML private TableView recordsTable;
    @FXML private TableColumn recordIdColumn;
    @FXML private TableColumn recordTypeColumn;
    @FXML private TableColumn recordNotesColumn;
    @FXML private TableColumn recordCreatedAtColumn;
    @FXML private TableColumn recordCreatedByColumn;
    @FXML private ComboBox recordTypeCombo;
    @FXML private TextArea notesArea;
    @FXML private Label statusLabel;

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        System.out.println("searchPatientButton has been pressed");
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        System.out.println("clearSearchButton has been pressed");
    }

    @FXML
    void onAddRecordClick(ActionEvent event) {
        System.out.println("addRecordButton has been pressed");
    }

    @FXML
    void onViewRecordDetailsClick(ActionEvent event) {
        System.out.println("viewDetailsButton has been pressed");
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
