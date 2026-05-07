package com.pulsehms.nurse.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.MedicalRecord;
import com.pulsehms.shared.model.MedicalRecordDetail;
import com.pulsehms.shared.model.PatientWithBed;
import com.pulsehms.nurse.controller.NurseController;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class NursePatientHistoryUI {

    @FXML private Button searchPatientButton;
    @FXML private Button clearSearchButton;
    @FXML private Button addRecordButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;

    @FXML private TextField searchPatientField;

    // Patients table
    @FXML private TableView<PatientWithBed> patientsTable;
    @FXML private TableColumn<PatientWithBed, Integer> patientIdColumn;
    @FXML private TableColumn<PatientWithBed, String>  patientNameColumn;
    @FXML private TableColumn<PatientWithBed, Integer> patientAgeColumn;
    @FXML private TableColumn<PatientWithBed, String>  patientGenderColumn;
    @FXML private TableColumn<PatientWithBed, String>  patientPhoneColumn;
    @FXML private TableColumn<PatientWithBed, String>  patientBedColumn;

    // Selected patient info
    @FXML private Label selectedPatientNameLabel;
    @FXML private Label selectedPatientIdLabel;

    // Medical Record Details table
    @FXML private TableView<MedicalRecordDetail> recordsTable;
    @FXML private TableColumn<MedicalRecordDetail, Integer> recordDetailIdColumn;
    @FXML private TableColumn<MedicalRecordDetail, String>  recordTypeColumn;
    @FXML private TableColumn<MedicalRecordDetail, String>  recordContentColumn;

    // Add new record entry
    @FXML private ComboBox<String> recordTypeCombo;
    @FXML private TextArea notesArea;

    @FXML private Label statusLabel;

    private PatientWithBed selectedPatient;

    private final NurseController nurseController = AppFactory.createNurseController();
    private final DoctorController doctorController = AppFactory.createDoctorController();

    @FXML
    public void initialize() {

        // Wire patient table columns
        patientIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getPatientId()).asObject());
        patientNameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getFullName()));
        patientAgeColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getAge()).asObject());
        patientGenderColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getGender()));
        patientPhoneColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPhoneNumber()));
        patientBedColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getBedLocation()));

        // Wire medical record details columns
        recordDetailIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getRecordDetailId()).asObject());
        recordTypeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getType().name()));
        recordContentColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getContent()));

        // On patient row selection — update labels, load medical records
        patientsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedPatient = newVal;
                    if (newVal != null) {
                        selectedPatientNameLabel.setText(newVal.getFullName());
                        selectedPatientIdLabel.setText(String.valueOf(newVal.getPatientId()));
                        loadMedicalRecords(newVal.getPatientId());
                    }
                }
        );

        recordTypeCombo.setItems(FXCollections.observableArrayList(
                "Consultation", "Lab", "Radiology", "Discharge", "Other"
        ));

        loadAssignedPatients();
    }

    private void loadAssignedPatients() {
        Response<List<PatientWithBed>> res = nurseController.getMyAssignedPatientsForHistory();
        if (res.success()) {
            patientsTable.setItems(FXCollections.observableArrayList(res.data()));
        } else {
            statusLabel.setText(res.message());
        }
    }

    // Fetches the single MedicalRecord and populates the details table from its details list
    private void loadMedicalRecords(int patientID) {
        recordsTable.getItems().clear();
        Response<MedicalRecord> res = doctorController.getMedicalRecord(patientID);
        if (res.success() && res.data().getDetails() != null) {
            recordsTable.setItems(FXCollections.observableArrayList(res.data().getDetails()));
        } else {
            statusLabel.setText(res.success() ? "No record entries yet." : res.message());
        }
    }

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        String query = searchPatientField.getText().trim();
        if (query.isEmpty()) return;

        List<PatientWithBed> filtered = patientsTable.getItems().filtered(p ->
                p.getFullName().toLowerCase().contains(query.toLowerCase()) ||
                        String.valueOf(p.getPatientId()).contains(query)
        );

        patientsTable.setItems(FXCollections.observableArrayList(filtered));
        statusLabel.setText("Found " + filtered.size() + " patient(s) matching '" + query + "'");
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        searchPatientField.clear();
        recordsTable.getItems().clear();
        selectedPatientNameLabel.setText("-");
        selectedPatientIdLabel.setText("-");
        selectedPatient = null;
        loadAssignedPatients();
        statusLabel.setText("");
    }

    @FXML
    void onAddRecordClick(ActionEvent event) {
        if (selectedPatient == null) {
            statusLabel.setText("Please select a patient first.");
            return;
        }
        String type = recordTypeCombo.getValue();
        String content = notesArea.getText().trim();

        if (type == null || type.isEmpty()) {
            statusLabel.setText("Please select a record type.");
            return;
        }
        if (content.isEmpty()) {
            statusLabel.setText("Content cannot be empty.");
            return;
        }

        Response<Void> res = doctorController.addMedicalRecord(selectedPatient.getPatientId(), type, content);
        if (res.success()) {
            statusLabel.setText("Record added successfully.");
            notesArea.clear();
            recordTypeCombo.setValue(null);
            loadMedicalRecords(selectedPatient.getPatientId()); // refresh table
        } else {
            statusLabel.setText("Failed to add record: " + res.message());
        }
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }
}
