package com.pulsehms.admin.ui.addUserUI;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class AddDoctorUI implements AddUser {

    @FXML private Label         titleLabel;
    @FXML private TextField     usernameField;
    @FXML private TextField     firstNameField;
    @FXML private TextField     lastNameField;
    @FXML private TextField     cnicField;
    @FXML private TextField     emailField;
    @FXML private TextField     phoneField;
    @FXML private ComboBox<String> genderCombo;
    @FXML private PasswordField passwordField;
    @FXML private ComboBox<String> isActiveCombo;
    @FXML private TextField     departmentIdField;
    @FXML private TextField     specializationField;
    @FXML private TextField     qualificationField;
    @FXML private TextArea      aboutField;
    @FXML private TextField     consultationFeeField;
    @FXML private Label         statusLabel;
    @FXML private Button        saveButton;
    @FXML private Button        cancelButton;

    private final AdminController adminController = AppFactory.createAdminController();

    @FXML
    public void initialize() {
        genderCombo.getItems().addAll("Male", "Female", "Other");
        isActiveCombo.getItems().addAll("Unblocked", "Blocked");
        isActiveCombo.setValue("Unblocked"); // Default to unblocked for new users
    }

    @FXML
    public void onSaveClick(ActionEvent event) {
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
            String departmentId = departmentIdField.getText().trim();
            String specialization = specializationField.getText().trim();
            String qualification = qualificationField.getText().trim();
            String aboutMe = aboutField.getText().trim();
            String consultationFee = consultationFeeField.getText().trim();

            // Determine operation based on button text
            String operation = saveButton.getText().equals("Update") ? "update" : "add";
            
            // Call controller method
            Response<Doctor> response = adminController.addDoctor(
                operation, username, firstName, lastName, cnic, email, phoneNumber, gender, password,
                isActive, departmentId, specialization, qualification, aboutMe, consultationFee
            );

            if (response.success()) {
                showStatus("Doctor added successfully!", true);
                // Close window after successful save
                closeWindow();
            } else {
                showStatus(response.message(), false);
            }
        } catch (Exception e) {
            showStatus("Error adding doctor: " + e.getMessage(), false);
        }
    }

    @FXML
    public void onCancelClick(ActionEvent event) {
        closeWindow();
    }

    public void closeWindow() {
        ((Stage) cancelButton.getScene().getWindow()).close();
    }

    public void showStatus(String message, boolean success) {
        statusLabel.setText(message);
        statusLabel.setTextFill(success ? Color.GREEN : Color.RED);
    }

    public void initializeData(Doctor doctor) {
        saveButton.setText("Update");
        titleLabel.setText("Update Doctor");
        usernameField.setText(doctor.getUsername());
        firstNameField.setText(doctor.getFirstName());
        lastNameField.setText(doctor.getLastName());
        cnicField.setText(doctor.getCnic());
        cnicField.setEditable(false); // Make CNIC non-updatable
        cnicField.setDisable(true); // Disable the field
        emailField.setText(doctor.getEmail());
        phoneField.setText(doctor.getPhoneNumber());
        genderCombo.setValue(doctor.getGender());
        departmentIdField.setText(String.valueOf(doctor.getDepartmentID()));
        specializationField.setText(doctor.getSpecialization());
        qualificationField.setText(doctor.getQualification());
        aboutField.setText(doctor.getAboutMe());
        consultationFeeField.setText(String.valueOf(doctor.getConsultationFee()));
        
        boolean isActive = doctor.isActive();
        if (isActive) {
            isActiveCombo.setValue("Unblocked");
        } else {
            isActiveCombo.setValue("Blocked");
        }
    }
}