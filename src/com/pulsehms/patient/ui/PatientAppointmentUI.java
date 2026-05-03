package com.pulsehms.patient.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.patient.controller.PatientController;
import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.DoctorSlot;
import com.pulsehms.shared.util.Response;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.control.cell.PropertyValueFactory;


public class PatientAppointmentUI {

    PatientController patientController = new PatientController();
    // --- Top bar ---
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label patientNameLabel;

    // --- Doctor search ---
    @FXML private TextField doctorSearchField;
    @FXML private Button searchDoctorsButton;
    @FXML private Button clearDoctorSearchButton;



    // --- Slots ---
    @FXML private DatePicker appointmentDatePicker;
    @FXML private Button loadSlotsButton;


    // --- Booking ---
    @FXML private Button bookButton;
    @FXML private Label bookingStatusLabel;

    @FXML private ComboBox<String> specialityCombo;
    @FXML private TableView<Doctor> availableDoctorsTable;
    @FXML private TableColumn<Doctor, Integer> docIdColumn;
    @FXML private TableColumn<Doctor, String> docNameColumn;
    @FXML private TableColumn<Doctor, String> docSpecialityColumn;
    @FXML private TableColumn<Doctor, String> docQualificationColumn;
    @FXML private TableColumn<Doctor, Double> docFeeColumn;
    @FXML private TableColumn<Doctor, Double> docRatingColumn;
    @FXML private TableColumn<Doctor, String> docAboutColumn;
    @FXML private TableView<DoctorSlot> slotsTable;
    @FXML private TableColumn<DoctorSlot, Integer> slotIdColumn;
    @FXML private TableColumn<DoctorSlot, String> slotStartColumn;
    @FXML private TableColumn<DoctorSlot, String> slotEndColumn;
    @FXML private TableColumn<DoctorSlot, String> slotDateColumn;
    @FXML private TableView<Appointment> myAppointmentsTable;
    @FXML private TableColumn<Appointment, Integer> apptIdColumn;
    @FXML private TableColumn<Appointment, String> apptDoctorColumn;
    @FXML private TableColumn<Appointment, String> apptSpecialityColumn;
    @FXML private TableColumn<Appointment, String> apptDateColumn;
    @FXML private TableColumn<Appointment, String> apptTimeColumn;
    @FXML private TableColumn<Appointment, String> apptStatusColumn;

    // --- Bottom bar ---
    @FXML private Button cancelAppointmentButton;
    @FXML private Button refreshButton;
    @FXML private Label statusLabel;


    // --- Handlers ---

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }
    @FXML
    void initialize() {
        docIdColumn.setCellValueFactory(new PropertyValueFactory<>("doctorID"));
        docNameColumn.setCellValueFactory(new PropertyValueFactory<>("firstName"));
        docSpecialityColumn.setCellValueFactory(new PropertyValueFactory<>("specialization"));
        docQualificationColumn.setCellValueFactory(new PropertyValueFactory<>("qualification"));
        docFeeColumn.setCellValueFactory(new PropertyValueFactory<>("consultationFee"));
        docRatingColumn.setCellValueFactory(new PropertyValueFactory<>("rating"));
        docAboutColumn.setCellValueFactory(new PropertyValueFactory<>("aboutMe"));

        slotIdColumn.setCellValueFactory(new PropertyValueFactory<>("slotID"));
        slotStartColumn.setCellValueFactory(new PropertyValueFactory<>("startTime"));
        slotEndColumn.setCellValueFactory(new PropertyValueFactory<>("endTime"));
        slotDateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));

        apptIdColumn.setCellValueFactory(new PropertyValueFactory<>("appointmentID"));
        apptDoctorColumn.setCellValueFactory(new PropertyValueFactory<>("doctorName"));
        apptSpecialityColumn.setCellValueFactory(new PropertyValueFactory<>("speciality"));
        apptDateColumn.setCellValueFactory(new PropertyValueFactory<>("date"));
        apptTimeColumn.setCellValueFactory(new PropertyValueFactory<>("time"));
        apptStatusColumn.setCellValueFactory(new PropertyValueFactory<>("status"));
        Response<ObservableList<String>> specialities = patientController.getSpecialities();
        if (specialities.success()) specialityCombo.setItems(specialities.data());
        onSearchDoctorsClick(null);
    }
    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
    @FXML
    void onSearchDoctorsClick(ActionEvent event) {
        String speciality = specialityCombo.getValue();
        String name = doctorSearchField.getText().trim();
        Response<ObservableList<Doctor>> res = patientController.searchDoctors(speciality, name);
        if (res.success()) {
            availableDoctorsTable.setItems(res.data());
        } else {
            statusLabel.setText(res.message());
        }
    }

    @FXML
    void onClearDoctorSearchClick(ActionEvent event) {
        specialityCombo.setValue(null);
        doctorSearchField.clear();
        availableDoctorsTable.setItems(FXCollections.emptyObservableList());
    }

    @FXML
    void onLoadSlotsClick(ActionEvent event) {
        Doctor selectedDoctor = availableDoctorsTable.getSelectionModel().getSelectedItem();
        if (selectedDoctor == null) { statusLabel.setText("Please select a doctor first."); return; }
        String date = appointmentDatePicker.getValue() != null ? appointmentDatePicker.getValue().toString() : null;

        Response<ObservableList<DoctorSlot>> res = patientController.getAvailableSlots(selectedDoctor.getDoctorID(), date);

        if (res.success()) {

            slotsTable.setItems(res.data());
        } else {
            statusLabel.setText(res.message());
        }
    }

    @FXML
    void onBookAppointmentClick(ActionEvent event) {
        Doctor selectedDoctor = availableDoctorsTable.getSelectionModel().getSelectedItem();
        DoctorSlot selectedSlot = slotsTable.getSelectionModel().getSelectedItem();
        if (selectedDoctor == null) { bookingStatusLabel.setText("Please select a doctor."); return; }
        if (selectedSlot == null) { bookingStatusLabel.setText("Please select a slot."); return; }
        Response<Void> res = patientController.bookAppointment(selectedDoctor.getDoctorID(), selectedSlot.getSlotID());
        if (res.success()) {
            bookingStatusLabel.setStyle("-fx-text-fill: green;");
            bookingStatusLabel.setText("Appointment booked successfully.");
            onRefreshClick(event);
        } else {
            bookingStatusLabel.setStyle("-fx-text-fill: red;");
            bookingStatusLabel.setText(res.message());
        }
    }

    @FXML
    void onCancelAppointmentClick(ActionEvent event) {
        Appointment selected = myAppointmentsTable.getSelectionModel().getSelectedItem();
        if (selected == null) { statusLabel.setText("Please select an appointment to cancel."); return; }
        Response<Void> res = patientController.cancelAppointment(selected.getAppointmentID());
        if (res.success()) {
            statusLabel.setStyle("-fx-text-fill: green;");
            statusLabel.setText("Appointment cancelled.");
            onRefreshClick(event);
        } else {
            statusLabel.setStyle("-fx-text-fill: red;");
            statusLabel.setText(res.message());
        }
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        Response<ObservableList<Appointment>> res = patientController.getMyAppointments();
        if (res.success()) {
            myAppointmentsTable.setItems(res.data());
        } else {
            statusLabel.setText(res.message());
        }
    }
}