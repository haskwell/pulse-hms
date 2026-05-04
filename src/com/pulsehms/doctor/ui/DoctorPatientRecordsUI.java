package com.pulsehms.doctor.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.PatientTableRow;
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

public class DoctorPatientRecordsUI {

    @FXML private Button searchPatientButton;
    @FXML private Button clearSearchButton;
    @FXML private Button addRecordButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;

    @FXML private TextField searchPatientField;

    // Patients table
    @FXML private TableView<PatientTableRow> patientsTable;
    @FXML private TableColumn<PatientTableRow, Integer> patientIdColumn;
    @FXML private TableColumn<PatientTableRow, String>  patientNameColumn;
    @FXML private TableColumn<PatientTableRow, Integer> patientAgeColumn;
    @FXML private TableColumn<PatientTableRow, String>  patientGenderColumn;
    @FXML private TableColumn<PatientTableRow, String>  patientPhoneColumn;
    @FXML private TableColumn<PatientTableRow, String>  patientDayColumn;
    @FXML private TableColumn<PatientTableRow, String>  patientSlotColumn;

    // Selected patient info
    @FXML private Label selectedPatientNameLabel;
    @FXML private Label selectedPatientIdLabel;
    @FXML private Label selectedPatientStatusLabel;

    // Medical Record Details table
    @FXML private TableView recordsTable;
    @FXML private TableColumn recordDetailIdColumn;
    @FXML private TableColumn recordTypeColumn;
    @FXML private TableColumn recordIdColumn;
    @FXML private TableColumn recordContentColumn;

    // Add new record entry
    @FXML private ComboBox recordTypeCombo;
    @FXML private TextArea notesArea;

    @FXML private Label statusLabel;

    private PatientTableRow selectedPatient;

    private final DoctorController doctorController = new DoctorController();

    @FXML
    public void initialize() {
        // Wire patient table columns
        patientIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getPatientID()).asObject());
        patientNameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPatientName()));
        patientAgeColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getAge()).asObject());
        patientGenderColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getGender()));
        patientPhoneColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPhone()));
        patientDayColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDay()));
        patientSlotColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSlot()));

        // Sort slot column ascending by default
        patientSlotColumn.setSortType(TableColumn.SortType.ASCENDING);
        patientsTable.getSortOrder().add(patientSlotColumn);

        // Track selected patient
        patientsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedPatient = newVal;
                    if (newVal != null) {
                        selectedPatientNameLabel.setText(newVal.getPatientName());
                        selectedPatientIdLabel.setText(String.valueOf(newVal.getPatientID()));
                    }
                }
        );

        // Wire record type combo
        recordTypeCombo.setItems(FXCollections.observableArrayList(
                "Consultation", "Lab", "Radiology", "Discharge", "Other"
        ));

        // Load patients on open
        loadAllPatients();
    }

    private void loadAllPatients() {
        Response<List<PatientTableRow>> res = doctorController.getPatients();
        if (res.success()) {
            patientsTable.setItems(FXCollections.observableArrayList(res.data()));
            patientsTable.sort();
        } else {
            statusLabel.setText(res.message());
        }
    }

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        String query = searchPatientField.getText().trim();
        if (query.isEmpty()) return;

        List<PatientTableRow> filtered = patientsTable.getItems().filtered(p ->
                p.getPatientName().toLowerCase().contains(query.toLowerCase()) ||
                        String.valueOf(p.getPatientID()).contains(query)
        );

        patientsTable.setItems(FXCollections.observableArrayList(filtered));
        statusLabel.setText("Found " + filtered.size() + " patient(s) matching '" + query + "'");
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        searchPatientField.clear();
        loadAllPatients();
        statusLabel.setText("");
    }

    @FXML
    void onAddRecordClick(ActionEvent event) {
        if (selectedPatient == null) {
            statusLabel.setText("Please select a patient first.");
            return;
        }
        String type = (String) recordTypeCombo.getValue();
        String content = notesArea.getText().trim();

        if (type == null || type.isEmpty()) {
            statusLabel.setText("Please select a record type.");
            return;
        }
        if (content.isEmpty()) {
            statusLabel.setText("Content cannot be empty.");
            return;
        }

        // TODO: wire to addMedicalRecord in controller once implemented
        System.out.println("Adding record for patient: " + selectedPatient.getPatientID());
        System.out.println("Type: " + type + " | Content: " + content);
        statusLabel.setText("Record added successfully.");
        notesArea.clear();
        recordTypeCombo.setValue(null);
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