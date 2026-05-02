package com.pulsehms.patient.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class PatientAppointmentUI {

    @FXML private Button searchDoctorsButton;
    @FXML private Button bookButton;
    @FXML private Button cancelAppointmentButton;
    @FXML private Button refreshButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label patientNameLabel;
    @FXML private ComboBox specialityCombo;
    @FXML private DatePicker appointmentDatePicker;
    @FXML private TableView availableDoctorsTable;
    @FXML private TableColumn docIdColumn;
    @FXML private TableColumn docNameColumn;
    @FXML private TableColumn docSpecialityColumn;
    @FXML private TableColumn docRatingColumn;
    @FXML private TableColumn docAvailabilityColumn;
    @FXML private ComboBox timeSlotCombo;
    @FXML private Label bookingStatusLabel;
    @FXML private TableView myAppointmentsTable;
    @FXML private TableColumn apptIdColumn;
    @FXML private TableColumn apptDoctorColumn;
    @FXML private TableColumn apptSpecialityColumn;
    @FXML private TableColumn apptDateColumn;
    @FXML private TableColumn apptTimeColumn;
    @FXML private TableColumn apptStatusColumn;
    @FXML private Label statusLabel;

    @FXML
    void onSearchDoctorsClick(ActionEvent event) {
        System.out.println("searchDoctorsButton has been pressed");
    }

    @FXML
    void onBookAppointmentClick(ActionEvent event) {
        System.out.println("bookButton has been pressed");
    }

    @FXML
    void onCancelAppointmentClick(ActionEvent event) {
        System.out.println("cancelAppointmentButton has been pressed");
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("refreshButton has been pressed");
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
