package com.pulsehms.doctor.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.User;
import com.pulsehms.shared.model.VerificationRequest;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import com.pulsehms.shared.util.SceneNavigator;
import javafx.scene.layout.VBox;
import javafx.stage.Modality;
import javafx.stage.Stage;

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

        Response<List<VerificationRequest>> response = doctorController.getUnseenVerificationDecisions(doctor.getDoctorID());
        if (response.success() && response.data() != null && !response.data().isEmpty()) {
            Platform.runLater(() -> showVerificationDialog(response.data()));
        }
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

    private void showVerificationDialog(List<VerificationRequest> requests) {
        Stage dialog = new Stage();
        dialog.initModality(Modality.APPLICATION_MODAL);
        dialog.setTitle("Verification Updates");

        VBox layout = new VBox(15);
        layout.setPadding(new Insets(20));
        layout.setAlignment(Pos.CENTER);

        Label reviewedLabel = new Label("Your profile change requests were reviewed.");
        layout.getChildren().add(reviewedLabel);

        for (VerificationRequest vr : requests) {
            VBox vrBox = new VBox(5);
            vrBox.setStyle("-fx-border-color: #cccccc; -fx-border-radius: 5; -fx-padding: 10;");

            vrBox.getChildren().add(new Label("Status: " + vr.getRequestStatus()));

            if (vr.getRequestStatus().equalsIgnoreCase("REJECTED") && vr.getRejectionReason() != null) {
                vrBox.getChildren().add(new Label("Reason: " + vr.getRejectionReason()));
            }

            layout.getChildren().add(vrBox);
        }

        Button okButton = new Button("OK");
        okButton.setOnAction(e -> dialog.close());
        layout.getChildren().add(okButton);

        ScrollPane scrollPane = new ScrollPane(layout);
        scrollPane.setFitToWidth(true);

        dialog.setScene(new Scene(scrollPane, 350, 400));
        dialog.showAndWait();
    }
}
