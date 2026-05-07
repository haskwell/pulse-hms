package com.pulsehms.admin.ui.addUserUI;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.model.Staff;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.model.User;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class AddStaffUI {

    @FXML public Label titleLabel;
    @FXML private TextField        usernameField;
    @FXML private TextField        firstNameField;
    @FXML private TextField        lastNameField;
    @FXML private TextField        cnicField;
    @FXML private TextField        emailField;
    @FXML private TextField        phoneField;
    @FXML private ComboBox<String> genderCombo;
    @FXML private PasswordField    passwordField;
    @FXML private ComboBox<String> isActiveCombo;
    @FXML private TextField        departmentIdField;
    @FXML private ComboBox<String> shiftCombo;
    @FXML private Label            statusLabel;
    @FXML private Button           saveButton;
    @FXML private Button           cancelButton;

    private final AdminController adminController = AppFactory.createAdminController();

    @FXML
    public void initialize() {
        genderCombo.getItems().addAll("Male", "Female", "Other");
        shiftCombo.getItems().addAll("Morning", "Evening", "Night");
        isActiveCombo.getItems().addAll("Unblocked", "Blocked");
        isActiveCombo.setValue("Unblocked");
    }

    public void initializeData(Staff staff){
        saveButton.setText("Update");
        titleLabel.setText("Update Staff");
        usernameField.setText(staff.getUsername());
        firstNameField.setText(staff.getFirstName());
        lastNameField.setText(staff.getLastName());
        cnicField.setText(staff.getCnic());
        cnicField.setEditable(false); // Make CNIC non-updatable
        cnicField.setDisable(true); // Disable the field
        emailField.setText(staff.getEmail());
        phoneField.setText(staff.getPhoneNumber());
        genderCombo.setValue(staff.getGender());
        shiftCombo.setValue(staff.getShift());
        boolean isActive = staff.isActive();
        if(isActive){
            isActiveCombo.setValue("Unblocked");
        }
        else{
            isActiveCombo.setValue("Blocked");
        }
        departmentIdField.setText(String.valueOf(staff.getDepartmentID()));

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
            String departmentId = departmentIdField.getText().trim();
            String shift = shiftCombo.getValue();

            // Determine operation based on button text
            String operation = saveButton.getText().equals("Update") ? "update" : "add";
            
            // Call controller method
            Response<Staff> response = adminController.addStaff(
                operation, username, firstName, lastName, cnic, email, phoneNumber, gender, password,
                isActive, departmentId, shift
            );

            if (response.success()) {
                showStatus("Staff added successfully!", true);
                // Close window after successful save
                closeWindow();
            } else {
                showStatus(response.message(), false);
            }
        } catch (Exception e) {
            showStatus("Error adding staff: " + e.getMessage(), false);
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