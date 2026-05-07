package com.pulsehms.admin.ui.addUserUI;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.time.LocalDate;

public class AddPatientUI {

    @FXML private Label titleLabel;
    @FXML private TextField        usernameField;
    @FXML private TextField        firstNameField;
    @FXML private TextField        lastNameField;
    @FXML private TextField        cnicField;
    @FXML private TextField        emailField;
    @FXML private TextField        phoneField;
    @FXML private ComboBox<String> genderCombo;
    @FXML private PasswordField    passwordField;
    @FXML private ComboBox<String> isActiveCombo;
    @FXML private DatePicker       dobPicker;
    @FXML private ComboBox<String> bloodGroupCombo;
    @FXML private TextField        addressField;
    @FXML private TextField        cityField;
    @FXML private TextField        emergencyNameField;
    @FXML private TextField        emergencyPhoneField;
    @FXML private TextField        heightField;
    @FXML private TextField        weightField;
    @FXML private TextArea         allergiesField;
    @FXML private TextArea         diseasesField;
    @FXML private TextArea         medicationsField;
    @FXML private Label            statusLabel;
    @FXML private Button           saveButton;
    @FXML private Button           cancelButton;

    private final AdminController adminController = AppFactory.createAdminController();

    @FXML
    public void initialize() {
        genderCombo.getItems().addAll("Male", "Female", "Other");
        bloodGroupCombo.getItems().addAll("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");
        isActiveCombo.getItems().addAll("Unblocked", "Blocked");
        isActiveCombo.setValue("Unblocked"); // Default to unblocked for new users
    }

    @FXML
    void onSaveClick(ActionEvent event) {
        try {
            // Get values from UI fields
            String username = usernameField.getText().trim();
            String firstName = firstNameField.getText().trim();
            String lastName = lastNameField.getText().trim();
            String cnic = cnicField.getText().trim();
            String email = emailField.getText().trim();
            String phoneNumber = phoneField.getText().trim();
            String gender = genderCombo.getValue();
            String password = passwordField.getText();
            boolean isActive = "Unblocked".equals(isActiveCombo.getValue());
            LocalDate dob = dobPicker.getValue();
            String bloodGroup = bloodGroupCombo.getValue();
            String address = addressField.getText().trim();
            String city = cityField.getText().trim();
            String emergencyName = emergencyNameField.getText().trim();
            String emergencyPhone = emergencyPhoneField.getText().trim();
            String heightCm = heightField.getText().trim();
            String weightKg = weightField.getText().trim();
            String allergies = allergiesField.getText().trim();
            String diseases = diseasesField.getText().trim();
            String medications = medicationsField.getText().trim();

            // Determine operation based on button text
            String operation = saveButton.getText().equals("Update") ? "update" : "add";
            
            // Call controller method
            Response<Void> response = adminController.addPatient(
                operation, username, firstName, lastName, cnic, email, phoneNumber, gender, password,
                isActive, dob, bloodGroup, address, city, emergencyName,
                emergencyPhone, heightCm, weightKg, allergies, diseases, medications
            );

            if (response.success()) {
                showStatus("Patient added successfully!", true);
                // Close window after successful save
                closeWindow();
            } else {
                showStatus(response.message(), false);
            }
        } catch (Exception e) {
            showStatus("Error adding patient: " + e.getMessage(), false);
        }
    }

    @FXML
    void onCancelClick(ActionEvent event) {
        closeWindow();
    }

    private void closeWindow() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }

    private void showStatus(String message, boolean success) {
        statusLabel.setText(message);
        statusLabel.setTextFill(success ? Color.GREEN : Color.RED);
    }

    public void initializeData(Patient patient) {
        saveButton.setText("Update");
        titleLabel.setText("Update Patient");
        usernameField.setText(patient.getUsername());
        firstNameField.setText(patient.getFirstName());
        lastNameField.setText(patient.getLastName());
        cnicField.setText(patient.getCnic());
        cnicField.setEditable(false); // Make CNIC non-updatable
        cnicField.setDisable(true); // Disable the field
        emailField.setText(patient.getEmail());
        phoneField.setText(patient.getPhoneNumber());
        genderCombo.setValue(patient.getGender());
        dobPicker.setValue(patient.getDob());
        bloodGroupCombo.setValue(patient.getBloodGroup());
        addressField.setText(patient.getAddress());
        cityField.setText(patient.getCity());
        emergencyNameField.setText(patient.getEmergencyName());
        emergencyPhoneField.setText(patient.getEmergencyPhone());
        heightField.setText(String.valueOf(patient.getHeightCm()));
        weightField.setText(String.valueOf(patient.getWeightKg()));
        allergiesField.setText(patient.getAllergies());
        diseasesField.setText(patient.getDiseases());
        medicationsField.setText(patient.getMedications());
        
        boolean isActive = patient.isActive();
        if (isActive) {
            isActiveCombo.setValue("Unblocked");
        } else {
            isActiveCombo.setValue("Blocked");
        }
    }
}