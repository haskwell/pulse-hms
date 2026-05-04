package com.pulsehms.doctor.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.model.Patient;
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
    @FXML private TableView<Patient> patientsTable;
    @FXML private TableColumn<Patient, Integer> patientIdColumn;
    @FXML private TableColumn<Patient, String>  patientNameColumn;
    @FXML private TableColumn<Patient, Integer> patientAgeColumn;
    @FXML private TableColumn<Patient, String>  patientGenderColumn;
    @FXML private TableColumn<Patient, String>  patientPhoneColumn;

    // Selected patient info
    @FXML private Label selectedPatientNameLabel;
    @FXML private Label selectedPatientIdLabel;

    // Appointments table
    @FXML private TableView<Appointment> appointmentsTable;
    @FXML private TableColumn<Appointment, Integer> appointmentIdColumn;
    @FXML private TableColumn<Appointment, String>  appointmentDateColumn;
    @FXML private TableColumn<Appointment, String>  appointmentSlotColumn;
    @FXML private TableColumn<Appointment, String>  appointmentTypeColumn;
    @FXML private TableColumn<Appointment, String>  appointmentStatusColumn;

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

    private Patient selectedPatient;

    private final DoctorController doctorController = new DoctorController();

    @FXML
    public void initialize() {

        // Wire patient table columns
        patientIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getPatientID()).asObject());
        patientNameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getFirstName() + " " + data.getValue().getLastName()));
        patientAgeColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(
                        java.time.Period.between(data.getValue().getDob(), java.time.LocalDate.now()).getYears()
                ).asObject());
        patientGenderColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getGender()));
        patientPhoneColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getPhoneNumber()));

        // Wire appointment table columns
        appointmentIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getAppointmentID()).asObject());
        appointmentDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getDate()));
        appointmentSlotColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getTime()));
        appointmentTypeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getType()));
        appointmentStatusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStatus()));

        // Sort appointments by slot time ascending
        appointmentSlotColumn.setSortType(TableColumn.SortType.ASCENDING);
        appointmentsTable.getSortOrder().add(appointmentSlotColumn);

        // On patient row selection — update labels and load appointments
        patientsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedPatient = newVal;
                    if (newVal != null) {
                        selectedPatientNameLabel.setText(newVal.getFirstName() + " " + newVal.getLastName());
                        selectedPatientIdLabel.setText(String.valueOf(newVal.getPatientID()));
                        loadAppointmentsForPatient(newVal.getPatientID());
                        recordsTable.getItems().clear();
                    }
                }
        );

        // Populate record type combo from schema enum
        recordTypeCombo.setItems(FXCollections.observableArrayList(
                "Consultation", "Lab", "Radiology", "Discharge", "Other"
        ));

        // Load all patients on open
        loadAllPatients();
    }

    private void loadAllPatients() {
        Response<List<Patient>> res = doctorController.getPatients();
        if (res.success()) {
            patientsTable.setItems(FXCollections.observableArrayList(res.data()));
        } else {
            statusLabel.setText(res.message());
        }
    }

    private void loadAppointmentsForPatient(int patientId) {
        Response<List<Appointment>> res = doctorController.getAppointmentsForPatient(patientId);
        if (res.success()) {
            appointmentsTable.setItems(FXCollections.observableArrayList(res.data()));
            appointmentsTable.sort();
        } else {
            statusLabel.setText(res.message());
        }
    }

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        String query = searchPatientField.getText().trim();
        if (query.isEmpty()) return;

        List<Patient> filtered = patientsTable.getItems().filtered(p ->
                (p.getFirstName() + " " + p.getLastName()).toLowerCase().contains(query.toLowerCase()) ||
                        String.valueOf(p.getPatientID()).contains(query)
        );

        patientsTable.setItems(FXCollections.observableArrayList(filtered));
        statusLabel.setText("Found " + filtered.size() + " patient(s) matching '" + query + "'");
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        searchPatientField.clear();
        appointmentsTable.getItems().clear();
        recordsTable.getItems().clear();
        selectedPatientNameLabel.setText("-");
        selectedPatientIdLabel.setText("-");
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