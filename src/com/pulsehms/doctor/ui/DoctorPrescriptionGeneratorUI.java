package com.pulsehms.doctor.ui;

import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class DoctorPrescriptionGeneratorUI {

    @FXML private Button searchPatientButton;
    @FXML private Button addMedicineButton;
    @FXML private Button removeMedicineButton;
    @FXML private Button generatePrescriptionButton;
    @FXML private Button clearAllButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private TextField searchPatientField;
    @FXML private TableView patientSelectTable;
    @FXML private TableColumn pSelectIdColumn;
    @FXML private TableColumn pSelectNameColumn;
    @FXML private TableColumn pSelectCnicColumn;
    @FXML private TableColumn pSelectAgeColumn;
    @FXML private TableColumn pSelectStatusColumn;
    @FXML private Label selectedPatientLabel;
    @FXML private TextField medicineNameField;
    @FXML private TextField dosageField;
    @FXML private TextField frequencyField;
    @FXML private TableView medicinesTable;
    @FXML private TableColumn medNameColumn;
    @FXML private TableColumn medDosageColumn;
    @FXML private TableColumn medFrequencyColumn;
    @FXML private TextArea prescriptionNotesArea;
    @FXML private Label statusLabel;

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
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }
}
