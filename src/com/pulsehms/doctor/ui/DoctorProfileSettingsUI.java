package com.pulsehms.doctor.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.User;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;
import javafx.collections.FXCollections;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

import java.util.List;

public class DoctorProfileSettingsUI {

    DoctorController doctorController = new DoctorController();

    @FXML private Button submitChangesButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label fullNameLabel;
    @FXML private Label cnicLabel;
    @FXML private Label emailLabel;
    @FXML private TextField specialityField;
    @FXML private TextField qualificationsField;
    @FXML private TextField consultationFeeField;
    @FXML private TextArea aboutMeArea;
    @FXML private Label statusLabel;

    @FXML
    public void initialize() {
        Doctor doctor = Session.getCurrentDoctor();
        assert doctor != null;
        fullNameLabel.setText(doctor.getFullName());
        cnicLabel.setText(doctor.getCnic());
        emailLabel.setText(doctor.getEmail());
        specialityField.setText(doctor.getSpecialization());
        qualificationsField.setText(doctor.getQualification());
        consultationFeeField.setText(String.valueOf(doctor.getConsultationFee()));
        aboutMeArea.setText(doctor.getAboutMe());
    }

    @FXML
    void onSubmitChangesClick(ActionEvent event) {
        Doctor updatedDoctor = new Doctor();
        assert Session.getCurrentDoctor() != null;
        updatedDoctor.setDoctorID(Session.getCurrentDoctor().getDoctorID());
        updatedDoctor.setSpecialization(specialityField.getText());
        updatedDoctor.setQualification(qualificationsField.getText());
        try {
            updatedDoctor.setConsultationFee(Double.parseDouble(consultationFeeField.getText()));
        } catch (NumberFormatException e) {
            statusLabel.setText("Invalid consultation fee");
            return;
        }
        updatedDoctor.setAboutMe(aboutMeArea.getText());

        Response<Void> response = doctorController.sendProfileUpdateRequest(updatedDoctor);
        if (response.success()) {
            statusLabel.setText(response.message());
        } else {
            statusLabel.setText("Error: " + response.message());
        }
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }
}
