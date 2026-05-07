package com.pulsehms.doctor.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.DoctorRecurringSchedule;
import com.pulsehms.shared.model.User;
import com.pulsehms.shared.model.VerificationRequest;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;
import javafx.application.Platform;
import javafx.beans.property.SimpleStringProperty;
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

import java.time.LocalTime;
import java.util.List;

public class DoctorProfileSettingsUI {

    private final DoctorController doctorController = AppFactory.createDoctorController();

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

    // add these FXML fields
    @FXML private ComboBox<String> dayOfWeekCombo;
    @FXML private TextField startTimeField;
    @FXML private TextField endTimeField;
    @FXML private Label scheduleStatusLabel;
    @FXML private TableView<DoctorRecurringSchedule> recurringScheduleTable;
    @FXML private TableColumn<DoctorRecurringSchedule, String> dayColumn;
    @FXML private TableColumn<DoctorRecurringSchedule, String> startColumn;
    @FXML private TableColumn<DoctorRecurringSchedule, String> endColumn;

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

        dayOfWeekCombo.setItems(FXCollections.observableArrayList(
                "Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"
        ));

        dayColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDayOfWeek()));
        startColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getStartTime().toString()));
        endColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEndTime().toString()));

        loadRecurringSlots();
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

    // new methods
    private void loadRecurringSlots() {
        Response<List<DoctorRecurringSchedule>> response = doctorController.getRecurringSlots();
        if (response.success()) {
            recurringScheduleTable.setItems(FXCollections.observableArrayList(response.data()));
        }
    }

    @FXML
    void addSlots() {
        String day = dayOfWeekCombo.getValue();
        String startRaw = startTimeField.getText().trim();
        String endRaw = endTimeField.getText().trim();

        LocalTime startTime;
        LocalTime endTime;
        try {
            startTime = LocalTime.parse(startRaw);
            endTime = LocalTime.parse(endRaw);
        } catch (Exception e) {
            scheduleStatusLabel.setText("Invalid time format. Use HH:mm (e.g. 09:00)");
            return;
        }

        Response<Void> response = doctorController.addRecurringSlot(day, startTime, endTime);
        if (response.success()) {
            scheduleStatusLabel.setStyle("-fx-text-fill: green;");
            scheduleStatusLabel.setText("Slot added successfully.");
            dayOfWeekCombo.setValue(null);
            startTimeField.clear();
            endTimeField.clear();
            loadRecurringSlots();
        } else {
            scheduleStatusLabel.setStyle("-fx-text-fill: red;");
            scheduleStatusLabel.setText("Error: " + response.message());
        }
    }

    @FXML
    void onRemoveSlotClick(ActionEvent event) {
        DoctorRecurringSchedule selected = recurringScheduleTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            scheduleStatusLabel.setText("Please select a slot to remove.");
            return;
        }
        Response<Void> response = doctorController.removeRecurringSlot(selected.getScheduleId());
        if (response.success()) {
            scheduleStatusLabel.setStyle("-fx-text-fill: green;");
            scheduleStatusLabel.setText("Slot removed.");
            loadRecurringSlots();
        } else {
            scheduleStatusLabel.setStyle("-fx-text-fill: red;");
            scheduleStatusLabel.setText("Error: " + response.message());
        }
    }
    
    @FXML
    void onGenerateSlotsClick(ActionEvent event) {
        Response<Void> response = doctorController.generateSlotsForNextFourWeeks();
        if (response.success()) {
            scheduleStatusLabel.setStyle("-fx-text-fill: green;");
            scheduleStatusLabel.setText("Slots generated successfully for the next 4 weeks!");
        } else {
            scheduleStatusLabel.setStyle("-fx-text-fill: red;");
            scheduleStatusLabel.setText("Error generating slots: " + response.message());
        }
    }
}
