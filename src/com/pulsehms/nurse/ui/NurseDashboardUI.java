package com.pulsehms.nurse.ui;

import com.pulsehms.nurse.controller.NurseController;
import com.pulsehms.shared.model.NursePatientAssignment;
import com.pulsehms.shared.model.Nurse;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;

import java.util.List;

public class NurseDashboardUI {

    @FXML private Button backButton;
    @FXML private Button viewUpdatePatientHistoryButton;
    @FXML private Button refreshButton;
    @FXML private Button logoutButton;
    @FXML private Label welcomeLabel;
    @FXML private Label nurseNameLabel;
    @FXML private TableView<NursePatientAssignment> assignedPatientsTable;
    @FXML private TableColumn<NursePatientAssignment, Integer> patientIdColumn;
    @FXML private TableColumn<NursePatientAssignment, String> patientNameColumn;
    @FXML private TableColumn<NursePatientAssignment, String> bedLocationColumn;
    @FXML private TableColumn<NursePatientAssignment, String> assignedByColumn;
    @FXML private TableColumn<NursePatientAssignment, String> startDateColumn;
    @FXML private Label statusLabel;
    
    private final NurseController nurseController = AppFactory.createNurseController();

    @FXML
    public void initialize() {
        Nurse currentNurse = Session.getCurrentNurse();
        if (currentNurse != null) {
            nurseNameLabel.setText("Nurse " + currentNurse.getFirstName() + " " + currentNurse.getLastName());
        } else {
            nurseNameLabel.setText("Nurse");
        }

        // Set up table columns
        setupPatientTableColumns();
        
        // Load assigned patients
        loadAssignedPatients();
    }

    private void setupPatientTableColumns() {
        patientIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getPatientId()).asObject());
        
        patientNameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPatientName()));
        
        bedLocationColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getBedLocation()));
        
        assignedByColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getAssignedByName()));
        
        startDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStartDate().toString()));
    }

    private void loadAssignedPatients() {
        Response<List<NursePatientAssignment>> response = nurseController.getMyAssignedPatients();
        if (response.success()) {
            assignedPatientsTable.setItems(FXCollections.observableArrayList(response.data()));
            statusLabel.setText("Loaded " + response.data().size() + " assigned patients");
        } else {
            statusLabel.setText("Error loading patients: " + response.message());
        }
    }

    @FXML
    void onViewUpdatePatientHistoryClick(ActionEvent event) {
        NursePatientAssignment selected = assignedPatientsTable.getSelectionModel().getSelectedItem();
        if (selected != null) {
            statusLabel.setText("Opening patient history for: " + selected.getPatientName());
            // Navigate to nurse patient history page
            SceneNavigator.switchTo(SceneNavigator.NURSE_PATIENT_HISTORY, event);
        } else {
            statusLabel.setText("Please select a patient first");
        }
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        loadAssignedPatients();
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
