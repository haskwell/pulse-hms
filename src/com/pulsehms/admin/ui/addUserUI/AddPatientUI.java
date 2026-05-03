package com.pulsehms.admin.ui.addUserUI;

import com.pulsehms.admin.controller.AdminController;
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

public class AddPatientUI {

    @FXML private TextField        firstNameField;
    @FXML private TextField        lastNameField;
    @FXML private TextField        cnicField;
    @FXML private TextField        emailField;
    @FXML private TextField        phoneField;
    @FXML private ComboBox<String> genderCombo;
    @FXML private PasswordField    passwordField;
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

    private final AdminController adminController = new AdminController();

    @FXML
    public void initialize() {
        genderCombo.getItems().addAll("Male", "Female", "Other");
        bloodGroupCombo.getItems().addAll("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");
    }

    @FXML
    void onSaveClick(ActionEvent event) {
        String firstName = firstNameField.getText().trim();
        String lastName  = lastNameField.getText().trim();
        String cnic      = cnicField.getText().trim();
        String phone     = phoneField.getText().trim();
        String password  = passwordField.getText().trim();

        Response<User> response = adminController.addUser(
                firstName, lastName, cnic, "Patient", phone, password);

        showStatus(response.message(), response.success());

        if (response.success()) {
            closeWindow();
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
}