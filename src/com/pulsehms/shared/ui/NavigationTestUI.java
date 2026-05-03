package com.pulsehms.shared.ui;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.util.Session;
import com.pulsehms.shared.util.SceneNavigator;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;

import java.util.Map;
import java.util.TreeMap;

public class NavigationTestUI {

    @FXML
    private Button backButton;

    @FXML
    private ComboBox<String> pageSelector;

    @FXML
    private Button okButton;

    // TreeMap keeps the dropdown list alphabetically sorted
    private final Map<String, String> pageMap = new TreeMap<>();

    @FXML
    public void initialize() {
        // --- Authentication ---
        pageMap.put("AUTH: Login", SceneNavigator.LOGIN);

        // --- Admin Module ---
        pageMap.put("ADMIN: Dashboard", SceneNavigator.ADMIN_DASHBOARD);
        pageMap.put("ADMIN: Manage Users", SceneNavigator.ADMIN_MANAGE_USERS);
        pageMap.put("ADMIN: Verify Request", SceneNavigator.ADMIN_VERIFY);

        // --- Doctor Module ---
        pageMap.put("DOCTOR: Dashboard", SceneNavigator.DOCTOR_DASHBOARD);
        pageMap.put("DOCTOR: Patient Records", SceneNavigator.DOCTOR_RECORDS);
        pageMap.put("DOCTOR: Prescription Gen", SceneNavigator.DOCTOR_PRESCRIPTION);
        pageMap.put("DOCTOR: Profile Settings", SceneNavigator.DOCTOR_PROFILE);

        // --- Nurse Module ---
        pageMap.put("NURSE: Dashboard", SceneNavigator.NURSE_DASHBOARD);

        // --- Patient Module ---
        pageMap.put("PATIENT: Appointment", SceneNavigator.PATIENT_APPOINTMENT);
        pageMap.put("PATIENT: Register", SceneNavigator.PATIENT_REGISTER);

        // --- Staff Module ---
        pageMap.put("STAFF: Dashboard", SceneNavigator.STAFF_DASHBOARD);
        pageMap.put("STAFF: Admission/Discharge", SceneNavigator.STAFF_ADMISSION);
        pageMap.put("STAFF: Assign Nurse", SceneNavigator.STAFF_ASSIGN_NURSE);
        pageMap.put("STAFF: Walk-in Appt", SceneNavigator.STAFF_WALKIN);

        // --- Shared ---
        pageMap.put("SHARED: Main Dashboard", SceneNavigator.DASHBOARD);

        // Load sorted keys into ComboBox
        pageSelector.setItems(FXCollections.observableArrayList(pageMap.keySet()));
    }

    @FXML
    void onOkClick(ActionEvent event) {
        String selectedDisplayName = pageSelector.getValue();

        if (selectedDisplayName != null) {
            String fxmlPath = pageMap.get(selectedDisplayName);
            System.out.println("Navigating to: " + fxmlPath);
            Doctor mockPatient = new Doctor();
            mockPatient.setUserID(1);
            mockPatient.setFirstName("Test");
            mockPatient.setLastName("Doctor");
            mockPatient.setRole("Doctor");
            //Session.setCurrentUser(mockPatient);
            SceneNavigator.switchTo(fxmlPath, event);
        }
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}