package com.pulsehms.patient.ui;

import com.pulsehms.patient.controller.PatientController;
import com.pulsehms.util.Response;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.util.SceneNavigator;

public class PatientRegisterUI {

    PatientController patientController = new PatientController();

    @FXML private Button registerButton;
    @FXML private Button clearButton;
    @FXML private Button backButton;

    // Personal Info
    @FXML private TextField firstNameField;
    @FXML private TextField lastNameField;
    @FXML private TextField usernameField;
    @FXML private TextField cnicField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private ComboBox<String> genderCombo;
    @FXML private DatePicker dobPicker;
    @FXML private ComboBox<String> bloodGroupCombo;

    // Address
    @FXML private TextField addressField;
    @FXML private TextField cityField;

    // Emergency Contact
    @FXML private TextField emergencyNameField;
    @FXML private TextField emergencyPhoneField;

    // Medical Info
    @FXML private TextField heightField;
    @FXML private TextField weightField;
    @FXML private TextArea allergiesField;
    @FXML private TextArea diseasesField;
    @FXML private TextArea medicationsField;

    // Account
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    @FXML private Label messageLabel;

    @FXML
    void initialize() {
        genderCombo.getItems().addAll("Male", "Female", "Other");
        bloodGroupCombo.getItems().addAll("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");

        // Pre-fill for testing
        firstNameField.setText("Ali");
        lastNameField.setText("Hassan");
        cnicField.setText("35201-1234567-1");
        emailField.setText("ali.hassan@test.com");
        phoneField.setText("0300-1234567");
        genderCombo.setValue("Male");
        dobPicker.setValue(java.time.LocalDate.of(1995, 6, 15));
        bloodGroupCombo.setValue("B+");
        addressField.setText("House 12, Street 4, G-10/2");
        cityField.setText("Rawalpindi");
        emergencyNameField.setText("Ahmed Hassan");
        emergencyPhoneField.setText("0311-9876543");
        heightField.setText("175");
        weightField.setText("70");
        allergiesField.setText("Penicillin");
        diseasesField.setText("None");
        medicationsField.setText("None");
        passwordField.setText("12345678");
        confirmPasswordField.setText("12345678");
        usernameField.setText("ali");
    }
    @FXML
    void onRegisterClick(ActionEvent event) {
        String firstName      = firstNameField.getText().trim();
        String lastName       = lastNameField.getText().trim();
        String cnic           = cnicField.getText().trim();
        String email          = emailField.getText().trim();
        String phone          = phoneField.getText().trim();
        String gender         = genderCombo.getValue();
        String dob            = dobPicker.getValue() != null ? dobPicker.getValue().toString() : null;
        String bloodGroup     = bloodGroupCombo.getValue();
        String address        = addressField.getText().trim();
        String city           = cityField.getText().trim();
        String emergencyName  = emergencyNameField.getText().trim();
        String emergencyPhone = emergencyPhoneField.getText().trim();
        String password       = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();
        String username = usernameField.getText().trim();

        double height = 0, weight = 0;
        try { height = Double.parseDouble(heightField.getText().trim()); } catch (NumberFormatException ignored) {}
        try { weight = Double.parseDouble(weightField.getText().trim()); } catch (NumberFormatException ignored) {}

        String allergies    = allergiesField.getText().trim();
        String diseases     = diseasesField.getText().trim();
        String medications  = medicationsField.getText().trim();

        // Basic validation
        if (firstName.isEmpty() || lastName.isEmpty() || cnic.isEmpty()
                || email.isEmpty() || phone.isEmpty() || gender == null
                || dob == null || emergencyName.isEmpty() || emergencyPhone.isEmpty()) {
            messageLabel.setText("Please fill in all required fields.");
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        if (!password.equals(confirmPassword)) {
            messageLabel.setText("Passwords do not match.");
            messageLabel.setStyle("-fx-text-fill: red;");
            return;
        }

        Response<Void> res = patientController.registerPatient(
                firstName, lastName, username, cnic, email, phone,
                gender, dob, bloodGroup,
                address, city,
                emergencyName, emergencyPhone,
                height, weight,
                allergies, diseases, medications,
                password
        );

        if (res.success()) {
            messageLabel.setText("Patient Registered Successfully | " + res.message());
            messageLabel.setStyle("-fx-text-fill: green;");
        } else {
            messageLabel.setText("Registration Failed | " + res.message());
            messageLabel.setStyle("-fx-text-fill: red;");
        }
    }

    @FXML
    void onClearClick(ActionEvent event) {
        firstNameField.clear();
        lastNameField.clear();
        cnicField.clear();
        emailField.clear();
        phoneField.clear();
        genderCombo.setValue(null);
        dobPicker.setValue(null);
        bloodGroupCombo.setValue(null);
        addressField.clear();
        cityField.clear();
        emergencyNameField.clear();
        emergencyPhoneField.clear();
        heightField.clear();
        weightField.clear();
        allergiesField.clear();
        diseasesField.clear();
        medicationsField.clear();
        passwordField.clear();
        confirmPasswordField.clear();
        messageLabel.setText("");
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}