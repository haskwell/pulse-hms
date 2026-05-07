package com.pulsehms.admin.ui;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.admin.ui.addUserUI.AddDoctorUI;
import com.pulsehms.admin.ui.addUserUI.AddNurseUI;
import com.pulsehms.admin.ui.addUserUI.AddPatientUI;
import com.pulsehms.admin.ui.addUserUI.AddStaffUI;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.SimpleDoubleProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class AdminManageUsersUI {

    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label titleLabel;
    @FXML private Label filterRoleLabel;
    @FXML private Label formTitleLabel;
    @FXML private Label statusLabel;
    @FXML private ComboBox<String> filterRoleCombo;

    // Doctors search
    @FXML private TextField searchDoctorsField;
    @FXML private Button searchDoctorsButton;
    @FXML private Button clearDoctorsSearchButton;

    // Nurses search
    @FXML private TextField searchNursesField;
    @FXML private Button searchNursesButton;
    @FXML private Button clearNursesSearchButton;

    // Staff search
    @FXML private TextField searchStaffField;
    @FXML private Button searchStaffButton;
    @FXML private Button clearStaffSearchButton;

    // Patients search
    @FXML private TextField searchPatientsField;
    @FXML private Button searchPatientsButton;
    @FXML private Button clearPatientsSearchButton;

    // Doctors Table
    @FXML private TableView<Doctor> doctorsTable;
    @FXML private TableColumn<Doctor, Integer> doctorIdColumn;
    @FXML private TableColumn<Doctor, String> doctorUsernameColumn;
    @FXML private TableColumn<Doctor, String> doctorNameColumn;
    @FXML private TableColumn<Doctor, String> doctorCnicColumn;
    @FXML private TableColumn<Doctor, String> doctorEmailColumn;
    @FXML private TableColumn<Doctor, String> doctorPhoneColumn;
    @FXML private TableColumn<Doctor, String> doctorSpecializationColumn;
    @FXML private TableColumn<Doctor, String> doctorQualificationColumn;
    @FXML private TableColumn<Doctor, Double> doctorRatingColumn;
    @FXML private TableColumn<Doctor, Double> doctorFeeColumn;

    // Nurses Table
    @FXML private TableView<Nurse> nursesTable;
    @FXML private TableColumn<Nurse, Integer> nurseIdColumn;
    @FXML private TableColumn<Nurse, String> nurseUsernameColumn;
    @FXML private TableColumn<Nurse, String> nurseNameColumn;
    @FXML private TableColumn<Nurse, String> nurseCnicColumn;
    @FXML private TableColumn<Nurse, String> nurseEmailColumn;
    @FXML private TableColumn<Nurse, String> nursePhoneColumn;
    @FXML private TableColumn<Nurse, Integer> nurseDepartmentColumn;
    @FXML private TableColumn<Nurse, String> nurseShiftColumn;

    // Staff Table
    @FXML private TableView<Staff> staffTable;
    @FXML private TableColumn<Staff, Integer> staffIdColumn;
    @FXML private TableColumn<Staff, String> staffUsernameColumn;
    @FXML private TableColumn<Staff, String> staffNameColumn;
    @FXML private TableColumn<Staff, String> staffCnicColumn;
    @FXML private TableColumn<Staff, String> staffEmailColumn;
    @FXML private TableColumn<Staff, String> staffPhoneColumn;
    @FXML private TableColumn<Staff, Integer> staffDepartmentColumn;
    @FXML private TableColumn<Staff, String> staffShiftColumn;

    // Patients Table
    @FXML private TableView<Patient> patientsTable;
    @FXML private TableColumn<Patient, Integer> patientIdColumn;
    @FXML private TableColumn<Patient, String> patientUsernameColumn;
    @FXML private TableColumn<Patient, String> patientNameColumn;
    @FXML private TableColumn<Patient, String> patientCnicColumn;
    @FXML private TableColumn<Patient, String> patientEmailColumn;
    @FXML private TableColumn<Patient, String> patientPhoneColumn;
    @FXML private TableColumn<Patient, String> patientDobColumn;
    @FXML private TableColumn<Patient, String> patientBloodGroupColumn;
    @FXML private TableColumn<Patient, String> patientAddressColumn;
    @FXML private TableColumn<Patient, String> patientCityColumn;
    @FXML private Button addDoctorButton;
    @FXML private Button addNurseButton;
    @FXML private Button addStaffButton;
    @FXML private Button addPatientButton;

    private Doctor selectedDoctor;
    private Nurse selectedNurse;
    private Staff selectedStaff;
    private Patient selectedPatient;

    private final AdminController adminController = AppFactory.createAdminController();

    @FXML
    public void initialize() {
        // Doctors table
        doctorIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getDoctorID()).asObject());
        doctorUsernameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getUsername()));
        doctorNameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFullName()));
        doctorCnicColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCnic()));
        doctorEmailColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEmail()));
        doctorPhoneColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPhoneNumber()));
        doctorSpecializationColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSpecialization()));
        doctorQualificationColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getQualification()));
        doctorRatingColumn.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getRating()).asObject());
        doctorFeeColumn.setCellValueFactory(data -> new SimpleDoubleProperty(data.getValue().getConsultationFee()).asObject());

        // Nurses table
        nurseIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getNurseID()).asObject());
        nurseUsernameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getUsername()));
        nurseNameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFullName()));
        nurseCnicColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCnic()));
        nurseEmailColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEmail()));
        nursePhoneColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPhoneNumber()));
        nurseDepartmentColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getDepartmentID()).asObject());
        nurseShiftColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getShift()));

        // Staff table
        staffIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getStaffID()).asObject());
        staffUsernameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getUsername()));
        staffNameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFullName()));
        staffCnicColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCnic()));
        staffEmailColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEmail()));
        staffPhoneColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPhoneNumber()));
        staffDepartmentColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getDepartmentID()).asObject());
        staffShiftColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getShift()));

        // Patients table
        patientIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getPatientID()).asObject());
        patientUsernameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getUsername()));
        patientNameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getFullName()));
        patientCnicColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCnic()));
        patientEmailColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getEmail()));
        patientPhoneColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getPhoneNumber()));
        patientDobColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDob() != null ? data.getValue().getDob().toString() : ""));
        patientBloodGroupColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getBloodGroup()));
        patientAddressColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getAddress()));
        patientCityColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getCity()));

        doctorsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> selectedDoctor = newVal
        );

        nursesTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> selectedNurse = newVal
        );

        staffTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> selectedStaff = newVal
        );

        patientsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> selectedPatient = newVal
        );

        doctorsTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && selectedDoctor != null) {
                onDoctorDoubleClick(selectedDoctor);
            }
        });

        nursesTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2  && selectedNurse != null) {
                onNurseDoubleClick(selectedNurse);
            }
        });

        staffTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && selectedStaff != null) {
                onStaffDoubleClick(selectedStaff);
            }
        });

        patientsTable.setOnMouseClicked(event -> {
            if (event.getClickCount() == 2 && selectedPatient != null) {
                onPatientDoubleClick(selectedPatient);
            }
        });

        getAllDoctors();
        getAllNurses();
        getAllStaff();
        getAllPatients();
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }

    // Doctors search handlers
    @FXML
    void onSearchDoctorsClick(ActionEvent event) {
        String query = searchDoctorsField.getText().trim();
        if (!query.isEmpty()) {
            Response<List<Doctor>> res = adminController.searchDoctors(query);
            if (res.success()) {
                populateDoctorsTable(res.data());
                statusLabel.setText("Found " + res.data().size() + " doctors matching '" + query + "'");
            } else {
                statusLabel.setText("Search failed: " + res.message());
            }
        }
    }

    @FXML
    void onClearDoctorsSearchClick(ActionEvent event) {
        searchDoctorsField.clear();
        getAllDoctors();
        statusLabel.setText("Doctors table refreshed");
    }

    // Nurses search handlers
    @FXML
    void onSearchNursesClick(ActionEvent event) {
        String query = searchNursesField.getText().trim();
        if (!query.isEmpty()) {
            Response<List<Nurse>> res = adminController.searchNurses(query);
            if (res.success()) {
                populateNursesTable(res.data());
                statusLabel.setText("Found " + res.data().size() + " nurses matching '" + query + "'");
            } else {
                statusLabel.setText("Search failed: " + res.message());
            }
        }
    }

    @FXML
    void onClearNursesSearchClick(ActionEvent event) {
        searchNursesField.clear();
        getAllNurses();
        statusLabel.setText("Nurses table refreshed");
    }

    // Staff search handlers
    @FXML
    void onSearchStaffClick(ActionEvent event) {
        String query = searchStaffField.getText().trim();
        if (!query.isEmpty()) {
            Response<List<Staff>> res = adminController.searchStaff(query);
            if (res.success()) {
                populateStaffTable(res.data());
                statusLabel.setText("Found " + res.data().size() + " staff members matching '" + query + "'");
            } else {
                statusLabel.setText("Search failed: " + res.message());
            }
        }
    }

    @FXML
    void onClearStaffSearchClick(ActionEvent event) {
        searchStaffField.clear();
        getAllStaff();
        statusLabel.setText("Staff table refreshed");
    }

    // Patients search handlers
    @FXML
    void onSearchPatientsClick(ActionEvent event) {
        String query = searchPatientsField.getText().trim();
        if (!query.isEmpty()) {
            Response<List<Patient>> res = adminController.searchPatients(query);
            if (res.success()) {
                populatePatientsTable(res.data());
                statusLabel.setText("Found " + res.data().size() + " patients matching '" + query + "'");
            } else {
                statusLabel.setText("Search failed: " + res.message());
            }
        }
    }

    @FXML
    void onClearPatientsSearchClick(ActionEvent event) {
        searchPatientsField.clear();
        getAllPatients();
        statusLabel.setText("Patients table refreshed");
    }

    @FXML
    void onAddDoctorClick(ActionEvent event) {
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_DOCTOR, event);
        getAllDoctors();
    }

    @FXML
    void onAddNurseClick(ActionEvent event) {
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_NURSE, event);
        getAllNurses();
    }

    @FXML
    void onAddStaffClick(ActionEvent event) {
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_STAFF, event);
        getAllStaff();
    }

    @FXML
    void onAddPatientClick(ActionEvent event) {
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_PATIENT, event);
        getAllPatients();
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }

    void getAllDoctors(){
        Response<List<Doctor>> res = adminController.getAllDoctors();
        if(res.success()){
            populateDoctorsTable(res.data());
        }
        else{
            statusLabel.setText(res.message());
        }
    }

    void getAllNurses(){
        Response<List<Nurse>> res = adminController.getAllNurses();
        if(res.success()){
            populateNursesTable(res.data());
        }
        else{
            statusLabel.setText(res.message());
        }
    }

    void getAllStaff(){
        Response<List<Staff>> res = adminController.getAllStaff();
        if(res.success()){
            populateStaffTable(res.data());
        }
        else{
            statusLabel.setText(res.message());
        }
    }

    void getAllPatients(){
        Response<List<Patient>> res = adminController.getAllPatients();
        if(res.success()){
            populatePatientsTable(res.data());
        }
        else{
            statusLabel.setText(res.message());
        }
    }

    private void populateDoctorsTable(List<Doctor> doctors){
        doctorsTable.setItems(FXCollections.observableArrayList(doctors));
    }

    private void populateNursesTable(List<Nurse> nurses){
        nursesTable.setItems(FXCollections.observableArrayList(nurses));
    }

    private void populateStaffTable(List<Staff> staff){
        staffTable.setItems(FXCollections.observableArrayList(staff));
    }

    private void populatePatientsTable(List<Patient> patients){
        patientsTable.setItems(FXCollections.observableArrayList(patients));
    }

    private void onDoctorDoubleClick(Doctor doctor){
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_DOCTOR, doctorsTable.getScene().getWindow(), loader -> {
            AddDoctorUI controller = loader.getController();
            controller.initializeData(doctor);
        });

        // Refresh after edit to get updated data
        getAllDoctors();
        statusLabel.setText("Doctor record loaded for editing.");
    }

    private void onNurseDoubleClick(Nurse nurse){
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_NURSE, nursesTable.getScene().getWindow(), loader -> {
            AddNurseUI controller = loader.getController();
            controller.initializeData(nurse);
        });

        // Refresh after edit to get updated data
        getAllNurses();
        statusLabel.setText("Nurse record loaded for editing.");
    }

    private void onStaffDoubleClick(Staff staff){
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_STAFF, staffTable.getScene().getWindow(), loader -> {
            AddStaffUI controller = loader.getController();
            controller.initializeData(staff);
        });

        // Refresh after edit to get updated data
        getAllStaff();
        statusLabel.setText("Staff record loaded for editing.");
    }

    private void onPatientDoubleClick(Patient patient){
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_PATIENT, patientsTable.getScene().getWindow(), loader -> {
            AddPatientUI controller = loader.getController();
            controller.initializeData(patient);
        });

        // Refresh after edit to get updated data
        getAllPatients();
        statusLabel.setText("Patient record loaded for editing.");
    }
}