package com.pulsehms.doctor.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.model.AdmissionDischargeRequest;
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

public class DoctorAdmissionDischargeUI {

    @FXML private Button searchPatientButton;
    @FXML private Button submitRequestButton;
    @FXML private Button refreshButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;

    @FXML private TextField searchPatientField;

    // Patients table - match FXML fx:id names
    @FXML private TableView<Patient> patientSelectTable;
    @FXML private TableColumn<Patient, Integer> pIdColumn;
    @FXML private TableColumn<Patient, String>  pNameColumn;
    @FXML private TableColumn<Patient, Integer> pAgeColumn;
    @FXML private TableColumn<Patient, String>  pBedColumn;

    // Selected patient info - match FXML
    @FXML private Label selectedPatientLabel;

    @FXML private RadioButton admitRadio;
    @FXML private ToggleGroup requestTypeGroup;
    @FXML private RadioButton dischargeRadio;
    @FXML private TextArea reasonArea;
    
    // Admission/Discharge requests table
    @FXML private TableView<AdmissionDischargeRequest> myRequestsTable;
    @FXML private TableColumn<AdmissionDischargeRequest, Integer> reqIdColumn;
    @FXML private TableColumn<AdmissionDischargeRequest, String> reqTypeColumn;
    @FXML private TableColumn<AdmissionDischargeRequest, String> reqPatientColumn;
    @FXML private TableColumn<AdmissionDischargeRequest, String> reqDateColumn;
    @FXML private TableColumn<AdmissionDischargeRequest, String> reqStatusColumn;
    
    @FXML private Label statusLabel;

    private Patient selectedPatient;
    private final DoctorController doctorController = AppFactory.createDoctorController();

    @FXML
    public void initialize() {
        // Wire patient table columns - match FXML fx:id names
        pIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getPatientID()).asObject());
        pNameColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getFirstName() + " " + data.getValue().getLastName()));
        pAgeColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(
                        java.time.Period.between(data.getValue().getDob(), java.time.LocalDate.now()).getYears()
                ).asObject());
        pBedColumn.setCellValueFactory(data -> {
                int patientId = data.getValue().getPatientID();
                Response<String> bedResponse = doctorController.getPatientBedAssignment(patientId);
                if (bedResponse.success() && bedResponse.data() != null) {
                    return new SimpleStringProperty(bedResponse.data());
                } else {
                    return new SimpleStringProperty("N/A");
                }
            });

        // Wire admission/discharge requests table columns
        reqIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getOrderId()).asObject());
        reqTypeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getOrderType()));
        reqPatientColumn.setCellValueFactory(data ->
                new SimpleStringProperty("Patient ID: " + data.getValue().getPatientId()));
        reqDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRequestedAt().toString()));
        reqStatusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getOrderStatus()));

        // On patient row selection - update labels
        patientSelectTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedPatient = newVal;
                    if (newVal != null) {
                        selectedPatientLabel.setText(newVal.getFirstName() + " " + newVal.getLastName() + " (ID: " + newVal.getPatientID() + ")");
                    }
                }
        );

        loadAllPatients();
        loadMyRequests();
    }

    private void loadAllPatients() {
        Response<List<Patient>> res = doctorController.getPatients();
        if (res.success()) {
            patientSelectTable.setItems(FXCollections.observableArrayList(res.data()));
        } else {
            statusLabel.setText(res.message());
        }
    }

    private void loadMyRequests() {
        Response<List<AdmissionDischargeRequest>> res = doctorController.getMyAdmissionDischargeRequests();
        if (res.success()) {
            myRequestsTable.setItems(FXCollections.observableArrayList(res.data()));
        } else {
            statusLabel.setText(res.message());
        }
    }

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        String query = searchPatientField.getText().trim();
        if (query.isEmpty()) return;

        List<Patient> filtered = patientSelectTable.getItems().filtered(p ->
                (p.getFirstName() + " " + p.getLastName()).toLowerCase().contains(query.toLowerCase()) ||
                        String.valueOf(p.getPatientID()).contains(query)
        );

        patientSelectTable.setItems(FXCollections.observableArrayList(filtered));
        statusLabel.setText("Found " + filtered.size() + " patient(s) matching '" + query + "'");
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        searchPatientField.clear();
        selectedPatientLabel.setText("-");
        selectedPatient = null;
        loadAllPatients();
        statusLabel.setText("");
    }

    @FXML
    void onSubmitRequestClick(ActionEvent event) {
        if (selectedPatient == null) {
            statusLabel.setText("Please select a patient first.");
            return;
        }

        String requestType = admitRadio.isSelected() ? "Admission" : 
                           (dischargeRadio.isSelected() ? "Discharge" : null);
        
        if (requestType == null) {
            statusLabel.setText("Please select request type (Admission/Discharge).");
            return;
        }

        String reason = reasonArea.getText().trim();
        if (reason.isEmpty()) {
            statusLabel.setText("Please provide a reason for the request.");
            return;
        }

        Response<Void> res = doctorController.submitAdmissionDischargeRequest(
            selectedPatient.getPatientID(), requestType, reason);
        if (res.success()) {
            statusLabel.setText("Request submitted successfully.");
            reasonArea.clear();
            loadMyRequests(); // refresh table
        } else {
            statusLabel.setText("Failed to submit request: " + res.message());
        }
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        loadAllPatients();
        loadMyRequests();
        statusLabel.setText("Data refreshed.");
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
