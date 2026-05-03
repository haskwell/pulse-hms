package com.pulsehms.admin.ui.addUserUI;

import com.pulsehms.admin.controller.AdminController;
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

public class AddDoctorUI {

    @FXML private TextField     firstNameField;
    @FXML private TextField     lastNameField;
    @FXML private TextField     cnicField;
    @FXML private TextField     emailField;
    @FXML private TextField     phoneField;
    @FXML private ComboBox<String> genderCombo;
    @FXML private PasswordField passwordField;
    @FXML private TextField     departmentIdField;
    @FXML private TextField     specializationField;
    @FXML private TextField     qualificationField;
    @FXML private TextArea      aboutField;
    @FXML private TextField     consultationFeeField;
    @FXML private Label         statusLabel;
    @FXML private Button        saveButton;
    @FXML private Button        cancelButton;

    private final AdminController adminController = new AdminController();

    @FXML
    public void initialize() {
        genderCombo.getItems().addAll("Male", "Female", "Other");
    }

    @FXML
    void onSaveClick(ActionEvent event) {
        String firstName = firstNameField.getText().trim();
        String lastName  = lastNameField.getText().trim();
        String cnic      = cnicField.getText().trim();
        String phone     = phoneField.getText().trim();
        String password  = passwordField.getText().trim();

        Response<User> response = adminController.addUser(
                firstName, lastName, cnic, "Doctor", phone, password);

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