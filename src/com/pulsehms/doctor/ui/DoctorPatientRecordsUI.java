package com.pulsehms.doctor.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.model.MedicalRecord;
import com.pulsehms.shared.model.MedicalRecordDetail;
import com.pulsehms.shared.model.Patient;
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

public class DoctorPatientRecordsUI {

    @FXML private Button searchPatientButton;
    @FXML private Button clearSearchButton;
    @FXML private Button addRecordButton;
    @FXML private Button makePrescriptionButton;
    @FXML private Button completeAppointmentButton;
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

    // Medical Record Details table — typed to MedicalRecordDetail
    @FXML private TableView<MedicalRecordDetail> recordsTable;
    @FXML private TableColumn<MedicalRecordDetail, Integer> recordDetailIdColumn;
    @FXML private TableColumn<MedicalRecordDetail, String>  recordTypeColumn;
    @FXML private TableColumn<MedicalRecordDetail, String>  recordContentColumn;

    // Add new record entry
    @FXML private ComboBox<String> recordTypeCombo;
    @FXML private TextArea notesArea;

    @FXML private Label statusLabel;

    private Patient selectedPatient;

    private final DoctorController doctorController = AppFactory.createDoctorController();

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

        appointmentSlotColumn.setSortType(TableColumn.SortType.ASCENDING);
        appointmentsTable.getSortOrder().add(appointmentSlotColumn);

        // Wire medical record details columns
        recordDetailIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getRecordDetailId()).asObject());
        recordTypeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getType().name()));
        recordContentColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getContent()));

        // On patient row selection — update labels, load appointments, clear old records
        patientsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedPatient = newVal;
                    if (newVal != null) {
                        selectedPatientNameLabel.setText(newVal.getFirstName() + " " + newVal.getLastName());
                        selectedPatientIdLabel.setText(String.valueOf(newVal.getPatientID()));
                        loadAppointmentsForPatient(newVal.getPatientID());
                        loadMedicalRecords(newVal.getPatientID());
                    }
                }
        );

        recordTypeCombo.setItems(FXCollections.observableArrayList(
                "Consultation", "Lab", "Radiology", "Discharge", "Other"
        ));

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
        selectedPatient = null;
        loadAllPatients();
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

        Response<Void> res = doctorController.addMedicalRecord(selectedPatient.getPatientID(), type, content);
        if (res.success()) {
            statusLabel.setText("Record added successfully.");
            notesArea.clear();
            recordTypeCombo.setValue(null);
            loadMedicalRecords(selectedPatient.getPatientID()); // refresh table
        } else {
            statusLabel.setText("Failed to add record: " + res.message());
        }
    }

    @FXML
    void onMakePrescriptionClick(ActionEvent event) {
        Appointment selectedAppointment = appointmentsTable.getSelectionModel().getSelectedItem();
        if (selectedAppointment == null) {
            statusLabel.setText("Please select an appointment first.");
            return;
        }
        SceneNavigator.showDialog(SceneNavigator.DOCTOR_PRESCRIPTION_WINDOW, event, loader -> {
            PrescriptionWindowUI controller = loader.getController();
            controller.setAppointment(selectedAppointment);
        });
    }

    @FXML
    void onCompleteAppointmentClick(ActionEvent event) {
        Appointment selectedAppointment = appointmentsTable.getSelectionModel().getSelectedItem();
        if (selectedAppointment == null) {
            statusLabel.setText("Please select an appointment first.");
            return;
        }
        
        if (!"Scheduled".equals(selectedAppointment.getStatus())) {
            statusLabel.setText("Can only complete scheduled appointments.");
            return;
        }
        
        Response<Void> response = doctorController.completeAppointment(selectedAppointment.getAppointmentID());
        if (response.success()) {
            statusLabel.setText("Appointment marked as completed.");
            // Refresh appointments table if a patient is selected
            if (selectedPatient != null) {
                loadAppointmentsForPatient(selectedPatient.getPatientID());
            }
            loadAllPatients(); // refresh patients table to remove completed appointments
        } else {
            statusLabel.setText("Failed to complete appointment: " + response.message());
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