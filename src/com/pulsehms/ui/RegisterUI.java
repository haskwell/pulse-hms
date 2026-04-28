package com.pulsehms.ui;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class RegisterUI {

    @FXML private TextField usernameInput;
    @FXML private TextField firstNameInput;
    @FXML private TextField lastNameInput;
    @FXML private TextField cnicInput;
    @FXML private TextField emailInput;
    @FXML private TextField phoneNumberInput;
    @FXML private TextField passwordInput;
    @FXML private TextField genderInput;
    @FXML private DatePicker dobInput;
    @FXML private TextField bloodGroupInput;
    @FXML private TextField addressInput;
    @FXML private TextField cityInput;
    @FXML private TextField emergencyNameInput;
    @FXML private TextField emergencyPhoneInput;
    @FXML private Label messageLabel;

    @FXML
    private void onRegisterButtonClick() {
        String username      = usernameInput.getText().trim();
        String firstName     = firstNameInput.getText().trim();
        String lastName      = lastNameInput.getText().trim();
        String cnic          = cnicInput.getText().trim();
        String email         = emailInput.getText().trim();
        String phoneNumber   = phoneNumberInput.getText().trim();
        String password      = passwordInput.getText().trim();
        String gender        = genderInput.getText().trim();
        String bloodGroup    = bloodGroupInput.getText().trim();
        String address       = addressInput.getText().trim();
        String city          = cityInput.getText().trim();
        String emergencyName = emergencyNameInput.getText().trim();
        String emergencyPhone= emergencyPhoneInput.getText().trim();

        if (username.isEmpty() || firstName.isEmpty() || lastName.isEmpty() ||
                cnic.isEmpty() || email.isEmpty() || phoneNumber.isEmpty() ||
                password.isEmpty() || gender.isEmpty() || bloodGroup.isEmpty() ||
                address.isEmpty() || city.isEmpty() || emergencyName.isEmpty() ||
                emergencyPhone.isEmpty() || dobInput.getValue() == null) {

            messageLabel.setText("Please fill in all fields.");
            return;
        }

        // Example:
        // Patient patient = new Patient();
        // patient.setUsername(username);
        // patient.setFirstName(firstName);
        // patient.setLastName(lastName);
        // patient.setCnic(cnic);
        // patient.setEmail(email);
        // patient.setPhoneNumber(phoneNumber);
        // patient.setPasswordHash(hashPassword(password));
        // patient.setGender(gender);
        // patient.setDob(dobInput.getValue());
        // patient.setBloodGroup(bloodGroup);
        // patient.setAddress(address);
        // patient.setCity(city);
        // patient.setEmergencyName(emergencyName);
        // patient.setEmergencyPhone(emergencyPhone);
        // PatientDAO.save(patient);

        messageLabel.setText("User registered successfully.");
        clearFields();
    }

    private void clearFields() {
        usernameInput.clear();
        firstNameInput.clear();
        lastNameInput.clear();
        cnicInput.clear();
        emailInput.clear();
        phoneNumberInput.clear();
        passwordInput.clear();
        genderInput.clear();
        dobInput.setValue(null);
        bloodGroupInput.clear();
        addressInput.clear();
        cityInput.clear();
        emergencyNameInput.clear();
        emergencyPhoneInput.clear();
        messageLabel.setText("");
    }
}
