package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class DoctorPrescriptionGeneratorUI {

    @FXML
    private Button searchPatientButton;

    @FXML
    private Button addMedicineButton;

    @FXML
    private Button removeMedicineButton;

    @FXML
    private Button generatePrescriptionButton;

    @FXML
    private Button clearAllButton;

    @FXML
    private Button backButton;

    @FXML
    private Button logoutButton;

    @FXML
    void onSearchPatientClick(ActionEvent event) {
        System.out.println("searchPatientButton has been pressed");
    }

    @FXML
    void onAddMedicineClick(ActionEvent event) {
        System.out.println("addMedicineButton has been pressed");
    }

    @FXML
    void onRemoveMedicineClick(ActionEvent event) {
        System.out.println("removeMedicineButton has been pressed");
    }

    @FXML
    void onGeneratePrescriptionClick(ActionEvent event) {
        System.out.println("generatePrescriptionButton has been pressed");
    }

    @FXML
    void onClearAllClick(ActionEvent event) {
        System.out.println("clearAllButton has been pressed");
    }

    @FXML
    void onBackClick(ActionEvent event) {
        System.out.println("backButton has been pressed");
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }
}