package com.pulsehms.util;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class SceneNavigator {

    public static final String LOGIN               = "/com/pulsehms/auth/login.fxml";

    public static final String ADMIN_DASHBOARD     = "/com/pulsehms/admin/adminDashboard.fxml";
    public static final String ADMIN_MANAGE_USERS  = "/com/pulsehms/admin/adminManageUsers.fxml";
    public static final String ADMIN_VERIFY        = "/com/pulsehms/admin/adminVerifyRequest.fxml";

    public static final String DOCTOR_DASHBOARD    = "/com/pulsehms/doctor/doctorDashboard.fxml";
    public static final String DOCTOR_RECORDS      = "/com/pulsehms/doctor/doctorPatientRecords.fxml";
    public static final String DOCTOR_PRESCRIPTION = "/com/pulsehms/doctor/doctorPrescriptionGenerator.fxml";
    public static final String DOCTOR_PROFILE      = "/com/pulsehms/doctor/doctorProfileSettings.fxml";

    public static final String NURSE_DASHBOARD     = "/com/pulsehms/nurse/nurseDashboard.fxml";

    public static final String PATIENT_APPOINTMENT = "/com/pulsehms/patient/patientAppointment.fxml";
    public static final String PATIENT_REGISTER    = "/com/pulsehms/patient/patientRegister.fxml";

    public static final String STAFF_DASHBOARD     = "/com/pulsehms/staff/staffDashboard.fxml";
    public static final String STAFF_ADMISSION     = "/com/pulsehms/staff/staffAdmissionDischarge.fxml";
    public static final String STAFF_ASSIGN_NURSE  = "/com/pulsehms/staff/staffAssignNurse.fxml";
    public static final String STAFF_WALKIN        = "/com/pulsehms/staff/staffWalkinAppointment.fxml";

    public static final String DASHBOARD           = "/com/pulsehms/shared/dashboard.fxml";

    public static final String TESTING           = "/com/pulsehms/testing/testing.fxml";


    public static void switchTo(String fxmlPath, ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneNavigator.class.getResource(fxmlPath));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            String windowTitle = getTitleFromPath(fxmlPath);
            stage.setScene(new Scene(root, 640, 400));
            stage.setTitle(windowTitle);
        } catch (Exception e) {
            System.err.println("Failed to switch to scene: " + fxmlPath);
            e.printStackTrace();
        }
    }

    private static String getTitleFromPath(String fxmlPath) {
        return switch (fxmlPath) {
            case LOGIN               -> "Pulse HMS - Authentication";
            case ADMIN_DASHBOARD     -> "Admin Panel - Dashboard";
            case ADMIN_MANAGE_USERS  -> "Admin Panel - Manage Users";
            case ADMIN_VERIFY        -> "Admin Panel - Verify Requests";
            case DOCTOR_DASHBOARD    -> "Doctor Portal - Dashboard";
            case DOCTOR_RECORDS      -> "Doctor Portal - Patient Records";
            case DOCTOR_PRESCRIPTION -> "Doctor Portal - Prescription Generator";
            case DOCTOR_PROFILE      -> "Doctor Portal - Profile Settings";
            case NURSE_DASHBOARD     -> "Nurse Portal - Dashboard";
            case PATIENT_APPOINTMENT -> "Patient Portal - Appointments";
            case PATIENT_REGISTER    -> "Patient Registration";
            case STAFF_DASHBOARD     -> "Staff Portal - Dashboard";
            case STAFF_ADMISSION     -> "Staff Portal - Admission & Discharge";
            case STAFF_ASSIGN_NURSE  -> "Staff Portal - Assign Nurse";
            case STAFF_WALKIN        -> "Staff Portal - Walk-in Appointment";
            case DASHBOARD           -> "Pulse HMS - Dashboard";
            case TESTING             -> "Pulse HMS - Testing";
            default                  -> "Pulse HMS";
        };
    }
}