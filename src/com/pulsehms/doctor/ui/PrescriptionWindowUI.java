package com.pulsehms.doctor.ui;

import com.pulsehms.doctor.controller.DoctorController;
import com.pulsehms.shared.model.Appointment;
import com.pulsehms.shared.model.Medicine;
import com.pulsehms.shared.model.Prescription;
import com.pulsehms.shared.model.PrescriptionDetail;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

public class PrescriptionWindowUI {

    @FXML private Button logoutButton;
    @FXML private Button searchMedicineButton;
    @FXML private Button clearSearchButton;
    @FXML private Button addItemButton;
    @FXML private Button createPrescriptionButton;

    @FXML private TextField searchMedicineField;
    @FXML private TextArea notesArea;

    @FXML private Label appointmentIdLabel;
    @FXML private Label patientNameLabel;
    @FXML private Label selectedMedicineLabel;
    @FXML private Label statusLabel;

    @FXML private ComboBox<String> dosageCombo;
    @FXML private ComboBox<String> frequencyCombo;
    @FXML private DatePicker startDatePicker;
    @FXML private DatePicker endDatePicker;

    @FXML private TableView<Medicine> medicinesTable;
    @FXML private TableColumn<Medicine, Integer> medicineIdColumn;
    @FXML private TableColumn<Medicine, String> medicineNameColumn;
    @FXML private TableColumn<Medicine, String> brandNameColumn;
    @FXML private TableColumn<Medicine, String> potencyColumn;
    @FXML private TableColumn<Medicine, String> unitColumn;
    @FXML private TableColumn<Medicine, Integer> stockColumn;

    @FXML private TableView<PrescriptionDetail> prescriptionItemsTable;
    @FXML private TableColumn<PrescriptionDetail, String> presMedicineColumn;
    @FXML private TableColumn<PrescriptionDetail, String> presDosageColumn;
    @FXML private TableColumn<PrescriptionDetail, String> presFrequencyColumn;
    @FXML private TableColumn<PrescriptionDetail, String> presStartDateColumn;
    @FXML private TableColumn<PrescriptionDetail, String> presEndDateColumn;
    @FXML private TableColumn<PrescriptionDetail, Void> presActionsColumn;

    private Appointment selectedAppointment;
    private Medicine selectedMedicine;
    private Prescription existingPrescription;
    private final DoctorController doctorController = AppFactory.createDoctorController();

    @FXML
    public void initialize() {
        setupMedicinesTable();
        setupPrescriptionItemsTable();
        setupComboBoxes();
        setupDatePickers();
        loadAllMedicines();
    }

    private void setupMedicinesTable() {
        medicineIdColumn.setCellValueFactory(new PropertyValueFactory<>("medicineID"));
        medicineNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        brandNameColumn.setCellValueFactory(new PropertyValueFactory<>("brandName"));
        potencyColumn.setCellValueFactory(new PropertyValueFactory<>("potency"));
        unitColumn.setCellValueFactory(new PropertyValueFactory<>("unit"));
        stockColumn.setCellValueFactory(new PropertyValueFactory<>("stockQuantity"));

        medicinesTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedMedicine = newVal;
                    if (newVal != null) {
                        selectedMedicineLabel.setText(newVal.getName() + " (" + newVal.getBrandName() + ") " + newVal.getPotency() + " " + newVal.getUnit());
                    } else {
                        selectedMedicineLabel.setText("No medicine selected");
                    }
                }
        );
    }

    private void setupPrescriptionItemsTable() {
        presMedicineColumn.setCellValueFactory(data -> {
            Medicine med = data.getValue().getMedicine();
            return new SimpleStringProperty(med != null ? med.getName() + " (" + med.getBrandName() + ")" : "Unknown");
        });
        presDosageColumn.setCellValueFactory(new PropertyValueFactory<>("dosage"));
        presFrequencyColumn.setCellValueFactory(new PropertyValueFactory<>("frequency"));
        presStartDateColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getDateStart().toString()));
        presEndDateColumn.setCellValueFactory(data -> 
            new SimpleStringProperty(data.getValue().getDateEnd().toString()));

        presActionsColumn.setCellFactory(param -> new TableCell<PrescriptionDetail, Void>() {
            private final Button deleteButton = new Button("Remove");
            {
                deleteButton.setOnAction(event -> {
                    PrescriptionDetail item = getTableView().getItems().get(getIndex());
                    prescriptionItemsTable.getItems().remove(item);
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(deleteButton);
                }
            }
        });
    }

    private void setupComboBoxes() {
        dosageCombo.setItems(FXCollections.observableArrayList(
                "1 tablet", "2 tablets", "3 tablets", "1 capsule", "2 capsules",
                "5ml", "10ml", "15ml", "1 injection", "2 drops", "1 patch"
        ));

        frequencyCombo.setItems(FXCollections.observableArrayList(
                "Once daily", "Twice daily", "Three times daily", "Four times daily",
                "Every 4 hours", "Every 6 hours", "Every 8 hours", "Every 12 hours",
                "Once weekly", "Twice weekly", "As needed", "Before meals", "After meals"
        ));
    }

    private void setupDatePickers() {
        startDatePicker.setValue(LocalDate.now());
        endDatePicker.setValue(LocalDate.now().plusDays(7));
    }

    private void loadAllMedicines() {
        Response<List<Medicine>> res = doctorController.getAllMedicines();
        if (res.success()) {
            medicinesTable.setItems(FXCollections.observableArrayList(res.data()));
        } else {
            statusLabel.setText("Failed to load medicines: " + res.message());
        }
    }

    public void setAppointment(Appointment appointment) {
        this.selectedAppointment = appointment;
        appointmentIdLabel.setText(String.valueOf(appointment.getAppointmentID()));
        patientNameLabel.setText("Loading...");
        
        Response<String> patientRes = doctorController.getPatientName(appointment.getPatientID());
        if (patientRes.success()) {
            patientNameLabel.setText(patientRes.data());
        } else {
            patientNameLabel.setText("Unknown Patient");
        }
        
        // Check for existing prescription
        loadExistingPrescription();
    }

    private void loadExistingPrescription() {
        Response<Prescription> presRes = doctorController.getPrescriptionByAppointment(selectedAppointment.getAppointmentID());
        if (presRes.success()) {
            existingPrescription = presRes.data();
            notesArea.setText(existingPrescription.getNotes() != null ? existingPrescription.getNotes() : "");
            
            // Load prescription details
            Response<List<PrescriptionDetail>> detailsRes = doctorController.getPrescriptionDetails(existingPrescription.getPresID());
            if (detailsRes.success()) {
                prescriptionItemsTable.setItems(FXCollections.observableArrayList(detailsRes.data()));
                statusLabel.setText("Existing prescription loaded for editing");
            }
        } else {
            existingPrescription = null;
            prescriptionItemsTable.getItems().clear();
            notesArea.clear();
            statusLabel.setText("Creating new prescription");
        }
    }

    @FXML
    void onSearchMedicineClick(ActionEvent event) {
        String query = searchMedicineField.getText().trim();
        if (query.isEmpty()) {
            loadAllMedicines();
            return;
        }

        Response<List<Medicine>> res = doctorController.getAllMedicines();
        if (res.success()) {
            List<Medicine> filtered = res.data().stream()
                    .filter(m -> m.getName().toLowerCase().contains(query.toLowerCase()) ||
                               m.getBrandName().toLowerCase().contains(query.toLowerCase()))
                    .collect(Collectors.toList());
            medicinesTable.setItems(FXCollections.observableArrayList(filtered));
            statusLabel.setText("Found " + filtered.size() + " medicine(s) matching '" + query + "'");
        } else {
            statusLabel.setText(res.message());
        }
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        searchMedicineField.clear();
        loadAllMedicines();
        statusLabel.setText("");
    }

    @FXML
    void onAddItemClick(ActionEvent event) {
        if (selectedMedicine == null) {
            statusLabel.setText("Please select a medicine first.");
            return;
        }

        String dosage = dosageCombo.getValue();
        String frequency = frequencyCombo.getValue();
        LocalDate startDate = startDatePicker.getValue();
        LocalDate endDate = endDatePicker.getValue();

        if (dosage == null || dosage.isEmpty()) {
            statusLabel.setText("Please select a dosage.");
            return;
        }

        if (frequency == null || frequency.isEmpty()) {
            statusLabel.setText("Please select a frequency.");
            return;
        }

        if (startDate == null || endDate == null) {
            statusLabel.setText("Please select start and end dates.");
            return;
        }

        if (endDate.isBefore(startDate)) {
            statusLabel.setText("End date must be after start date.");
            return;
        }

        PrescriptionDetail detail = new PrescriptionDetail();
        detail.setMedicine(selectedMedicine);
        detail.setMedicineID(selectedMedicine.getMedicineID());
        detail.setDosage(dosage);
        detail.setFrequency(frequency);
        detail.setDateStart(startDate);
        detail.setDateEnd(endDate);

        prescriptionItemsTable.getItems().add(detail);
        statusLabel.setText("Medicine added to prescription.");

        clearPrescriptionFields();
    }

    @FXML
    void onCreatePrescriptionClick(ActionEvent event) {
        if (selectedAppointment == null) {
            statusLabel.setText("No appointment selected.");
            return;
        }

        if (prescriptionItemsTable.getItems().isEmpty()) {
            statusLabel.setText("Please add at least one medicine to the prescription.");
            return;
        }

        String notes = notesArea.getText().trim();
        Response<Void> res;

        if (existingPrescription != null) {
            // Update existing prescription
            res = doctorController.updatePrescription(
                    existingPrescription.getPresID(),
                    prescriptionItemsTable.getItems(),
                    notes.isEmpty() ? null : notes
            );
        } else {
            // Create new prescription
            res = doctorController.createPrescription(
                    selectedAppointment.getAppointmentID(),
                    prescriptionItemsTable.getItems(),
                    notes.isEmpty() ? null : notes
            );
        }

        if (res.success()) {
            String action = existingPrescription != null ? "updated" : "created";
            statusLabel.setText("Prescription " + action + " successfully!");
            
            // If creating new prescription, reload to set existingPrescription
            if (existingPrescription == null) {
                loadExistingPrescription();
            }
        } else {
            String action = existingPrescription != null ? "update" : "create";
            statusLabel.setText("Failed to " + action + " prescription: " + res.message());
        }
    }

    private void clearPrescriptionFields() {
        selectedMedicine = null;
        selectedMedicineLabel.setText("No medicine selected");
        medicinesTable.getSelectionModel().clearSelection();
        dosageCombo.setValue(null);
        frequencyCombo.setValue(null);
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.logout();
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }
}
