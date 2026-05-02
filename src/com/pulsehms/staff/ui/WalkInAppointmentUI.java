package com.pulsehms.staff.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class WalkInAppointmentUI {

    @FXML private Button checkExistingButton;
    @FXML private Button searchDoctorsButton;
    @FXML private Button bookAppointmentButton;
    @FXML private Button clearFormButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label titleLabel;
    @FXML private TextField cnicField;
    @FXML private TextField patientNameField;
    @FXML private TextField ageField;
    @FXML private ComboBox genderCombo;
    @FXML private TextField phoneField;
    @FXML private Label existingPatientLabel;
    @FXML private ComboBox specialityCombo;
    @FXML private DatePicker appointmentDatePicker;
    @FXML private TableView availableDoctorsTable;
    @FXML private TableColumn doctorIdColumn;
    @FXML private TableColumn doctorNameColumn;
    @FXML private TableColumn specialityColumn;
    @FXML private TableColumn availableSlotsColumn;
    @FXML private ComboBox timeSlotCombo;
    @FXML private Label statusLabel;

    @FXML
    void onCheckExistingClick(ActionEvent event) {
        System.out.println("checkExistingButton has been pressed");
    }

    @FXML
    void onSearchDoctorsClick(ActionEvent event) {
        System.out.println("searchDoctorsButton has been pressed");
    }

    @FXML
    void onBookAppointmentClick(ActionEvent event) {
        System.out.println("bookAppointmentButton has been pressed");
    }

    @FXML
    void onClearFormClick(ActionEvent event) {
        System.out.println("clearFormButton has been pressed");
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
