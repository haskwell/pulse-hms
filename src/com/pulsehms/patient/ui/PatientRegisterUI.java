package com.pulsehms.patient.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.util.SceneNavigator;

public class PatientRegisterUI {

    @FXML private Button registerButton;
    @FXML private Button clearButton;
    @FXML private Button backButton;
    @FXML private TextField fullNameField;
    @FXML private TextField cnicField;
    @FXML private TextField emailField;
    @FXML private TextField phoneField;
    @FXML private DatePicker dobPicker;
    @FXML private ComboBox genderCombo;
    @FXML private TextField addressField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label messageLabel;

    @FXML
    void onRegisterClick(ActionEvent event) {
        System.out.println("registerButton has been pressed");
    }

    @FXML
    void onClearClick(ActionEvent event) {
        System.out.println("clearButton has been pressed");
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }
}
