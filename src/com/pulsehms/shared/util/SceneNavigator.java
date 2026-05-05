package com.pulsehms.shared.util;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.stage.Window;

import java.util.Stack;
import java.util.function.Consumer;

public class SceneNavigator {

    public static final String LOGIN               = "/com/pulsehms/auth/login.fxml";

    public static final String ADMIN_DASHBOARD     = "/com/pulsehms/admin/adminDashboard.fxml";
    public static final String ADMIN_MANAGE_USERS  = "/com/pulsehms/admin/adminManageUsers.fxml";
    public static final String ADMIN_VERIFY        = "/com/pulsehms/admin/adminVerifyRequest.fxml";

    public static final String DOCTOR_DASHBOARD    = "/com/pulsehms/doctor/doctorDashboard.fxml";
    public static final String DOCTOR_RECORDS      = "/com/pulsehms/doctor/doctorPatientRecords.fxml";
    public static final String DOCTOR_PRESCRIPTION = "/com/pulsehms/doctor/doctorPrescriptionGenerator.fxml";
    public static final String DOCTOR_PROFILE      = "/com/pulsehms/doctor/doctorProfileSettings.fxml";
    public static final String DOCTOR_ADMISSION_DISCHARGE = "/com/pulsehms/doctor/doctorAdmissionDischarge.fxml";
    public static final String DOCTOR_PRESCRIPTION_WINDOW = "/com/pulsehms/doctor/prescriptionWindow.fxml";

    public static final String NURSE_DASHBOARD     = "/com/pulsehms/nurse/nurseDashboard.fxml";
    public static final String NURSE_PATIENT_HISTORY = "/com/pulsehms/nurse/nursePatientHistory.fxml";

    public static final String PATIENT_DASHBOARD   = "/com/pulsehms/patient/patientDashboard.fxml";
    public static final String PATIENT_APPOINTMENT = "/com/pulsehms/patient/patientAppointment.fxml";
    public static final String PATIENT_REGISTER    = "/com/pulsehms/patient/patientRegister.fxml";

    public static final String STAFF_DASHBOARD     = "/com/pulsehms/staff/staffDashboard.fxml";
    public static final String STAFF_ADMISSION     = "/com/pulsehms/staff/staffAdmissionDischarge.fxml";
    public static final String STAFF_ASSIGN_NURSE  = "/com/pulsehms/staff/staffAssignNurse.fxml";
    public static final String STAFF_WALKIN        = "/com/pulsehms/staff/staffWalkinAppointment.fxml";

    public static final String DASHBOARD           = "/com/pulsehms/shared/dashboard.fxml";

    public static final String TESTING           = "/com/pulsehms/testing/testing.fxml";

    private static final Stack<String> history = new Stack<>();

    private static String currentScene = null;

    public static final String ADMIN_ADD_DOCTOR  = "/com/pulsehms/admin/addUserUI/AddDoctorUI.fxml";
    public static final String ADMIN_ADD_NURSE   = "/com/pulsehms/admin/addUserUI/AddNurseUI.fxml";
    public static final String ADMIN_ADD_STAFF   = "/com/pulsehms/admin/addUserUI/AddStaffUI.fxml";
    public static final String ADMIN_ADD_PATIENT = "/com/pulsehms/admin/addUserUI/AddPatientUI.fxml";

    public static void switchTo(String fxmlPath, ActionEvent event) {
        if (currentScene != null) {
            history.push(currentScene);
        }
        currentScene = fxmlPath;
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        load(fxmlPath, stage);
    }

    public static void setInitialScene(String fxmlPath) {
        currentScene = fxmlPath;
    }

    public static void goBack(ActionEvent event) {
        if (history.isEmpty()) {
            return;
        }
        currentScene = history.pop();
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        load(currentScene, stage);
    }

    private static void load(String fxmlPath, Stage stage){
        try {
            FXMLLoader loader = new FXMLLoader(SceneNavigator.class.getResource(fxmlPath));
            Parent root = loader.load();
            String windowTitle = getTitleFromPath(fxmlPath);
            Scene scene = new Scene(root);
            stage.setScene(scene);
            stage.setTitle(windowTitle);
            stage.sizeToScene();
        } catch (Exception e) {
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
            case NURSE_PATIENT_HISTORY -> "Nurse Portal - Patient History";
            case PATIENT_DASHBOARD   -> "Patient Portal - Dashboard";
            case PATIENT_APPOINTMENT -> "Patient Portal - Appointments";
            case PATIENT_REGISTER    -> "Patient Registration";
            case STAFF_DASHBOARD     -> "Staff Portal - Dashboard";
            case STAFF_ADMISSION     -> "Staff Portal - Admission & Discharge";
            case STAFF_ASSIGN_NURSE  -> "Staff Portal - Assign Nurse";
            case STAFF_WALKIN        -> "Staff Portal - Walk-in Appointment";
            case DASHBOARD           -> "Pulse HMS - Dashboard";
            case TESTING             -> "Pulse HMS - Testing";
            case ADMIN_ADD_DOCTOR  -> "Admin Panel - Add Doctor";
            case ADMIN_ADD_NURSE   -> "Admin Panel - Add Nurse";
            case ADMIN_ADD_STAFF   -> "Admin Panel - Add Staff";
            case ADMIN_ADD_PATIENT -> "Admin Panel - Add Patient";
            case DOCTOR_ADMISSION_DISCHARGE -> "Doctor Portal - Admission & Discharge";
            case DOCTOR_PRESCRIPTION_WINDOW -> "Doctor Portal - Prescription Window";
            default                  -> "Pulse HMS";
        };
    }

    public static void showDialog(String fxmlPath, ActionEvent event) {
        showDialog(fxmlPath, ((Node) event.getSource()).getScene().getWindow(), null);
    }

    public static void showDialog(String fxmlPath, ActionEvent event, Consumer<FXMLLoader> controllerInitializer) {
        showDialog(fxmlPath, ((Node) event.getSource()).getScene().getWindow(), controllerInitializer);
    }

    public static void showDialog(String fxmlPath, Window owner, Consumer<FXMLLoader> controllerInitializer) {
        try {
            FXMLLoader loader = new FXMLLoader(SceneNavigator.class.getResource(fxmlPath));
            Parent root = loader.load();
            if (controllerInitializer != null) {
                controllerInitializer.accept(loader);
            }
            Stage dialog = new Stage();
            dialog.setTitle(getTitleFromPath(fxmlPath));
            dialog.setScene(new Scene(root));
            dialog.initModality(Modality.WINDOW_MODAL);
            dialog.initOwner(owner);
            dialog.sizeToScene();
            dialog.showAndWait();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}