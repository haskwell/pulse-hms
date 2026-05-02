package com.pulsehms.doctor.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class DoctorProfileSettingsUI {

    @FXML private Button submitChangesButton;
    @FXML private Button resetButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label fullNameLabel;
    @FXML private Label cnicLabel;
    @FXML private Label emailLabel;
    @FXML private ComboBox specialityCombo;
    @FXML private TextField qualificationsField;
    @FXML private TextField experienceField;
    @FXML private TextField consultationFeeField;
    @FXML private TextArea aboutMeArea;
    @FXML private TextField availableDaysField;
    @FXML private TextField timeSlotsField;
    @FXML private Label statusLabel;

    @FXML
    void onSubmitChangesClick(ActionEvent event) {
        System.out.println("submitChangesButton has been pressed");
    }

    @FXML
    void onResetClick(ActionEvent event) {
        System.out.println("resetButton has been pressed");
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
