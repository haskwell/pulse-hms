package com.pulsehms.staff.ui;

import com.pulsehms.nurse.controller.NurseController;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import com.pulsehms.staff.controller.StaffController;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;
import java.util.stream.Collectors;

public class StaffAssignNurseUI {

    @FXML private Button backButton;
    @FXML private Button assignButton;
    @FXML private Button refreshButton;
    @FXML private Button logoutButton;
    @FXML private Label titleLabel;
    @FXML private Label statusLabel;
    
    // Search fields
    @FXML private TextField searchPatientField;
    @FXML private Button searchPatientButton;
    @FXML private TextField searchNurseField;
    @FXML private Button searchNurseButton;
    
    // Tables
    @FXML private TableView<PatientWithBed> patientsWithoutNurseTable;
    @FXML private TableColumn<PatientWithBed, Integer> patientIdColumn;
    @FXML private TableColumn<PatientWithBed, String> patientNameColumn;
    @FXML private TableColumn<PatientWithBed, String> patientAgeColumn;
    @FXML private TableColumn<PatientWithBed, String> patientPhoneColumn;
    @FXML private TableColumn<PatientWithBed, String> bedLocationColumn;
    
    @FXML private TableView<Nurse> availableNursesTable;
    @FXML private TableColumn<Nurse, Integer> nurseIdColumn;
    @FXML private TableColumn<Nurse, String> nurseNameColumn;
    @FXML private TableColumn<Nurse, String> nurseDepartmentColumn;
    @FXML private TableColumn<Nurse, String> nurseShiftColumn;

    private final StaffController staffController = AppFactory.createStaffController();
    private PatientWithBed selectedPatient;
    private Nurse selectedNurse;
    
    @FXML
    public void initialize() {
        setupTables();
        loadData();
    }
    
    private void setupTables() {
        // Patients without nurse table
        patientIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getPatientId()).asObject());
        patientNameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getFullName()));
        patientAgeColumn.setCellValueFactory(data ->
                new SimpleStringProperty("Age")); // We don't have DOB in PatientWithBed, so show placeholder
        patientPhoneColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPhoneNumber()));
        
        // Bed location column - now properly handled with PatientWithBed
        bedLocationColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getBedLocation()));
        
        // Available nurses table
        nurseIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getNurseID()).asObject());
        nurseNameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getFirstName() + " " + data.getValue().getLastName()));
        nurseDepartmentColumn.setCellValueFactory(data ->
                new SimpleStringProperty("Department " + data.getValue().getDepartmentID()));
        nurseShiftColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getShift()));
        
        // Selection listeners
        patientsWithoutNurseTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedPatient = newVal;
                    updateAssignButtonState();
                });
        
        availableNursesTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedNurse = newVal;
                    updateAssignButtonState();
                });
    }
    
    private void updateAssignButtonState() {
        boolean canAssign = selectedPatient != null && selectedNurse != null;
        assignButton.setDisable(!canAssign);
        
        if (canAssign) {
            statusLabel.setText("Ready to assign " + selectedNurse.getFirstName() + " to " + selectedPatient.getFirstName());
        } else {
            statusLabel.setText("Please select both a patient and a nurse");
        }
    }
    
    private void loadData() {
        loadPatientsWithoutNurse();
        loadAvailableNurses();
    }
    
    private void loadPatientsWithoutNurse() {
        Response<List<PatientWithBed>> response = staffController.getAdmittedPatientsWithoutNurse();
        if (response.success()) {
            patientsWithoutNurseTable.setItems(FXCollections.observableArrayList(response.data()));
        } else {
            statusLabel.setText("Error loading patients: " + response.message());
        }
    }
    
    private void loadAvailableNurses() {
        Response<List<Nurse>> response = staffController.getAvailableNurses();
        if (response.success()) {
            availableNursesTable.setItems(FXCollections.observableArrayList(response.data()));
        } else {
            statusLabel.setText("Error loading nurses: " + response.message());
        }
    }
    
    @FXML
    void onAssignClick(ActionEvent event) {
        if (selectedPatient == null || selectedNurse == null) {
            statusLabel.setText("Please select both a patient and a nurse");
            return;
        }
        
        // Get the actual bed ID from the patient's current admission
        int bedId = getPatientBedId(selectedPatient.getPatientId());
        if (bedId == -1) {
            statusLabel.setText("Error: Patient bed assignment not found");
            return;
        }
        
        Response<Void> response = staffController.assignNurseToPatient(
                selectedNurse.getNurseID(), 
                selectedPatient.getPatientId(), 
                bedId);
        
        if (response.success()) {
            statusLabel.setText("Successfully assigned " + selectedNurse.getFirstName() + " to " + selectedPatient.getFirstName());
            loadData(); // Refresh all tables
        } else {
            statusLabel.setText("Assignment failed: " + response.message());
        }
    }
    
    @FXML
    void onSearchPatientClick(ActionEvent event) {
        String query = searchPatientField.getText().trim();
        if (query.isEmpty()) {
            loadPatientsWithoutNurse();
            return;
        }

        Response<List<PatientWithBed>> response = staffController.getAdmittedPatientsWithoutNurse();
        if (response.success()) {
            List<PatientWithBed> filtered = response.data().stream()
                .filter(p -> p.getFullName().toLowerCase().contains(query.toLowerCase()) ||
                           String.valueOf(p.getPatientId()).contains(query))
                .collect(Collectors.toList());
            patientsWithoutNurseTable.setItems(FXCollections.observableArrayList(filtered));
            statusLabel.setText("Found " + filtered.size() + " patients matching '" + query + "'");
        } else {
            statusLabel.setText("Error loading patients: " + response.message());
        }
    }

    @FXML
    void onSearchNurseClick(ActionEvent event) {
        String query = searchNurseField.getText().trim();
        if (query.isEmpty()) {
            loadAvailableNurses();
            return;
        }

        Response<List<Nurse>> response = staffController.getAvailableNurses();
        if (response.success()) {
            List<Nurse> filtered = response.data().stream()
                .filter(n -> (n.getFirstName() + " " + n.getLastName()).toLowerCase().contains(query.toLowerCase()) ||
                           String.valueOf(n.getNurseID()).contains(query))
                .collect(Collectors.toList());
            availableNursesTable.setItems(FXCollections.observableArrayList(filtered));
            statusLabel.setText("Found " + filtered.size() + " nurses matching '" + query + "'");
        } else {
            statusLabel.setText("Error loading nurses: " + response.message());
        }
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        loadData();
        statusLabel.setText("Data refreshed");
    }
    
    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }
    
    private int getPatientBedId(int patientId) {
        String sql = """
            SELECT b.BED_ID
            FROM BED b
            JOIN ADMISSION_DISCHARGE_REQUEST adr ON b.BED_ID = adr.BED_ID
            WHERE adr.PATIENT_ID = ? 
              AND adr.ORDER_STATUS = 'Approved'
              AND adr.ORDER_TYPE = 'Admission'
              AND b.STATUS = 'Occupied'
              AND NOT EXISTS (
                  SELECT 1 FROM ADMISSION_DISCHARGE_REQUEST discharge_req
                  WHERE discharge_req.PATIENT_ID = adr.PATIENT_ID
                    AND discharge_req.ORDER_STATUS = 'Approved'
                    AND discharge_req.ORDER_TYPE = 'Discharge'
                    AND discharge_req.PROCESSED_AT > adr.PROCESSED_AT
              )
            LIMIT 1
            """;
        
        try {
            java.sql.PreparedStatement stmt = com.pulsehms.shared.util.DBConnection.getConnection().prepareStatement(sql);
            stmt.setInt(1, patientId);
            java.sql.ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return rs.getInt("BED_ID");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return -1; // Not found
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}
