package com.pulsehms.patient.ui;

import com.pulsehms.shared.util.Session;
import com.pulsehms.shared.model.Patient;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import com.pulsehms.shared.util.SceneNavigator;

public class PatientDashboardUI {

    @FXML private Label welcomeLabel;
    @FXML private Label patientNameLabel;
    @FXML private Button appointmentButton;
    @FXML private Button logoutButton;
    
    @FXML
    public void initialize() {
        Patient currentPatient = Session.getCurrentPatient();
        if (currentPatient != null) {
            // Set patient name
            patientNameLabel.setText(currentPatient.getFirstName() + " " + currentPatient.getLastName());
        } else {
            patientNameLabel.setText("Patient");
        }
    }
    
    @FXML
    void onAppointmentClick(ActionEvent event) {
        SceneNavigator.switchTo(SceneNavigator.PATIENT_APPOINTMENT, event);
    }
    
    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }
}
