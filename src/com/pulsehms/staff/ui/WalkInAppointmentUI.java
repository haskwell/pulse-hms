package com.pulsehms.staff.ui;

import com.pulsehms.patient.controller.PatientController;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.model.*;
import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.beans.property.*;

import java.util.List;

public class WalkInAppointmentUI {

    PatientController patientController = AppFactory.createPatientController();
    
    // --- Top bar ---
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label staffNameLabel;
    
    // --- Patient Search ---
    @FXML private TextField cnicField;
    @FXML private Button checkExistingButton;
    @FXML private Button registerNewPatientButton;
    @FXML private Label patientInfoLabel;
    @FXML private Label patientNameLabel;
    
    // --- Doctor search ---
    @FXML private ComboBox<String> specialityCombo;
    @FXML private TextField doctorSearchField;
    @FXML private Button searchDoctorsButton;
    @FXML private Button clearDoctorSearchButton;
    @FXML private TableView<Doctor> doctorTable;
    @FXML private TableColumn<Doctor, String> doctorNameCol;
    @FXML private TableColumn<Doctor, String> specialityCol;
    @FXML private TableColumn<Doctor, String> qualificationCol;
    @FXML private TableColumn<Doctor, Double> feeCol;
    
    // --- Slots ---
    @FXML private DatePicker appointmentDatePicker;
    @FXML private Button loadSlotsButton;
    @FXML private TableView<DoctorSlot> slotTable;
    @FXML private TableColumn<DoctorSlot, String> timeCol;
    @FXML private TableColumn<DoctorSlot, String> dateCol;
    
    // --- Booking ---
    @FXML private Button bookButton;
    @FXML private Label bookingStatusLabel;
    
    private Doctor selectedDoctor;
    private DoctorSlot selectedSlot;
    private Patient currentPatient;
    private int currentPatientID = -1;
    
    @FXML
    public void initialize() {
        setupDoctorTable();
        setupSlotTable();
        loadSpecialities();
        updateStaffInfo();
        onSearchDoctorsClick(null);
    }
    
    private void updateStaffInfo() {
        Staff currentStaff = Session.getCurrentStaff();
        if (currentStaff != null) {
            staffNameLabel.setText(currentStaff.getFirstName() + " " + currentStaff.getLastName());
        }
    }
    
    private void loadSpecialities() {
        Response<List<String>> response = patientController.getSpecialities();
        if (response.success()) {
            specialityCombo.setItems(FXCollections.observableArrayList(response.data()));
        }
    }
    
    private void setupDoctorTable() {
        doctorNameCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFullName()));
        specialityCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSpecialization()));
        qualificationCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getQualification()));
        feeCol.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getConsultationFee()).asObject());
    }
    
    private void setupSlotTable() {
        timeCol.setCellValueFactory(data -> new SimpleStringProperty(
            data.getValue().getStartTime() != null && data.getValue().getEndTime() != null ? 
            data.getValue().getStartTime().toString() + " - " + data.getValue().getEndTime().toString() : ""));
        dateCol.setCellValueFactory(data -> new SimpleStringProperty(
            data.getValue().getDate() != null ? data.getValue().getDate().toString() : ""));
    }
    
    @FXML
    void onCheckExistingClick(ActionEvent event) {
        String cnic = cnicField.getText().trim();
        if (cnic.isEmpty()) {
            patientInfoLabel.setText("Please enter CNIC first.");
            return;
        }
        
        Response<Patient> response = patientController.findPatientByCNIC(cnic);
        if (response.success()) {
            currentPatient = response.data();
            currentPatientID = currentPatient.getPatientID();
            patientNameLabel.setText(currentPatient.getFirstName() + " " + currentPatient.getLastName());
            patientInfoLabel.setText("Patient found: " + currentPatient.getFirstName() + " " + 
                currentPatient.getLastName());
            registerNewPatientButton.setDisable(true);
        } else {
            patientInfoLabel.setText("Patient not found. Please register new patient.");
            patientNameLabel.setText("Not found");
            registerNewPatientButton.setDisable(false);
            currentPatientID = -1;
            currentPatient = null;
        }
    }
    
    @FXML
    void onRegisterNewPatientClick(ActionEvent event) {
        // Navigate to patient registration
        SceneNavigator.switchTo(SceneNavigator.PATIENT_REGISTER, event);
    }
    
    @FXML
    void onSearchDoctorsClick(ActionEvent event) {
        String speciality = specialityCombo.getValue();
        String name = doctorSearchField.getText().trim();
        
        Response<List<Doctor>> response = patientController.searchDoctors(speciality, name);
        if (response.success()) {
            doctorTable.setItems(FXCollections.observableArrayList(response.data()));
            patientInfoLabel.setText("Doctors loaded successfully.");
        } else {
            patientInfoLabel.setText("Failed to load doctors: " + response.message());
        }
    }
    
    @FXML
    void onClearDoctorSearchClick(ActionEvent event) {
        specialityCombo.setValue(null);
        doctorSearchField.clear();
        doctorTable.getItems().clear();
    }
    
    @FXML
    void onLoadSlotsClick(ActionEvent event) {
        if (selectedDoctor == null) {
            bookingStatusLabel.setText("Please select a doctor first.");
            return;
        }
        
        String date = appointmentDatePicker.getValue() != null ? appointmentDatePicker.getValue().toString() : null;
        Response<List<DoctorSlot>> response = patientController.getAvailableSlots(
            selectedDoctor.getDoctorID(), date);
        
        if (response.success()) {
            slotTable.setItems(FXCollections.observableArrayList(response.data()));
            bookingStatusLabel.setText("Slots loaded successfully.");
        } else {
            bookingStatusLabel.setText("Failed to load slots: " + response.message());
        }
    }
    
    @FXML
    void onBookClick(ActionEvent event) {
        if (currentPatientID == -1) {
            bookingStatusLabel.setText("Please check patient CNIC first.");
            return;
        }
        
        if (selectedDoctor == null) {
            bookingStatusLabel.setText("Please select a doctor.");
            return;
        }
        
        if (selectedSlot == null) {
            bookingStatusLabel.setText("Please select a time slot.");
            return;
        }
        
        int staffUserID = Session.getCurrentUser().getUserID();
        Response<Void> response = patientController.bookAppointment(
            selectedDoctor.getDoctorID(), 
            selectedSlot.getSlotID(), 
            currentPatientID, 
            staffUserID
        );
        
        if (response.success()) {
            bookingStatusLabel.setText("Appointment booked successfully!");
            // Clear selections
            doctorTable.getSelectionModel().clearSelection();
            slotTable.getItems().clear();
            selectedDoctor = null;
            selectedSlot = null;
        } else {
            bookingStatusLabel.setText("Failed to book appointment: " + response.message());
        }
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
    
    // Table selection handlers
    @FXML
    void onDoctorTableClick() {
        selectedDoctor = doctorTable.getSelectionModel().getSelectedItem();
        if (selectedDoctor != null) {
            patientInfoLabel.setText("Selected: Dr. " + selectedDoctor.getFirstName() + " " + 
                selectedDoctor.getLastName());
        }
    }
    
    @FXML
    void onSlotTableClick() {
        selectedSlot = slotTable.getSelectionModel().getSelectedItem();
        if (selectedSlot != null) {
            bookingStatusLabel.setText("Selected slot: " + selectedSlot.getStartTime() + 
                " - " + selectedSlot.getEndTime());
        }
    }
    
    // Method to be called after returning from patient registration
    public void checkPatientAgain() {
        String cnic = cnicField.getText().trim();
        if (!cnic.isEmpty()) {
            onCheckExistingClick(null);
        }
    }
}
