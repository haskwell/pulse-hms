package com.pulsehms.staff.ui;

import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.staff.controller.StaffController;
import com.pulsehms.shared.model.*;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;

import java.util.List;

public class StaffAdmissionDischargeUI {

    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Button refreshButton;
    @FXML private Button approveButton;
    @FXML private Button rejectButton;

    // Pending requests table
    @FXML private TableView<AdmissionDischargeRequest> pendingRequestsTable;
    @FXML private TableColumn<AdmissionDischargeRequest, Integer> reqIdColumn;
    @FXML private TableColumn<AdmissionDischargeRequest, String> reqTypeColumn;
    @FXML private TableColumn<AdmissionDischargeRequest, String> reqPatientColumn;
    @FXML private TableColumn<AdmissionDischargeRequest, String> reqDateColumn;
    @FXML private TableColumn<AdmissionDischargeRequest, String> reqStatusColumn;

    // Available beds table (for admissions)
    @FXML private TableView<Bed> availableBedsTable;
    @FXML private TableColumn<Bed, Integer> bedIdColumn;
    @FXML private TableColumn<Bed, String> bedLocationColumn;
    @FXML private TableColumn<Bed, String> bedStatusColumn;

    // Selected request info
    @FXML private Label selectedRequestLabel;
    @FXML private Label bedSelectionLabel;

    @FXML private Label statusLabel;

    private AdmissionDischargeRequest selectedRequest;
    private Bed selectedBed;
    private final StaffController staffController = AppFactory.createStaffController();

    @FXML
    public void initialize() {
        // Wire pending requests table columns
        reqIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getOrderId()).asObject());
        reqTypeColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getOrderType()));
        reqPatientColumn.setCellValueFactory(data ->
                new SimpleStringProperty("Patient ID: " + data.getValue().getPatientId()));
        reqDateColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getRequestedAt().toString()));
        reqStatusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getOrderStatus()));

        // Wire available beds table columns
        bedIdColumn.setCellValueFactory(data ->
                new SimpleIntegerProperty(data.getValue().getBedId()).asObject());
        bedLocationColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getLocation()));
        bedStatusColumn.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().getStatus()));

        // On request selection - update UI
        pendingRequestsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedRequest = newVal;
                    if (newVal != null) {
                        selectedRequestLabel.setText("Request #" + newVal.getOrderId() + " - " + 
                            newVal.getOrderType() + " for Patient " + newVal.getPatientId());
                        
                        // Show/hide beds table based on request type
                        if ("Admission".equals(newVal.getOrderType())) {
                            availableBedsTable.setVisible(true);
                            bedSelectionLabel.setText("Select a bed for admission:");
                            loadAvailableBeds();
                        } else {
                            availableBedsTable.setVisible(false);
                            bedSelectionLabel.setText("Discharge - no bed selection needed");
                            selectedBed = null;
                        }
                    } else {
                        selectedRequestLabel.setText("No request selected");
                        availableBedsTable.setVisible(false);
                        bedSelectionLabel.setText("");
                    }
                }
        );

        // On bed selection
        availableBedsTable.getSelectionModel().selectedItemProperty().addListener(
                (obs, oldVal, newVal) -> {
                    selectedBed = newVal;
                    if (newVal != null) {
                        bedSelectionLabel.setText("Selected Bed: " + newVal.getLocation() + " (ID: " + newVal.getBedId() + ")");
                    }
                }
        );

        loadPendingRequests();
        availableBedsTable.setVisible(false); // Initially hidden
    }

    private void loadPendingRequests() {
        Response<List<AdmissionDischargeRequest>> res = staffController.getPendingAdmissionDischargeRequests();
        if (res.success()) {
            pendingRequestsTable.setItems(FXCollections.observableArrayList(res.data()));
        } else {
            statusLabel.setText(res.message());
        }
    }

    private void loadAvailableBeds() {
        Response<List<Bed>> res = staffController.getAvailableBeds();
        if (res.success()) {
            availableBedsTable.setItems(FXCollections.observableArrayList(res.data()));
        } else {
            statusLabel.setText("Failed to load available beds: " + res.message());
        }
    }

    @FXML
    void onApproveClick(ActionEvent event) {
        if (selectedRequest == null) {
            statusLabel.setText("Please select a request first.");
            return;
        }

        if ("Admission".equals(selectedRequest.getOrderType())) {
            if (selectedBed == null) {
                statusLabel.setText("Please select a bed for admission.");
                return;
            }
            // Process admission
            Response<Void> res = staffController.processAdmissionRequest(selectedRequest.getOrderId(), selectedBed.getBedId());
            if (res.success()) {
                statusLabel.setText("Admission approved and bed assigned successfully.");
                clearSelection();
                loadPendingRequests();
            } else {
                statusLabel.setText("Failed to process admission: " + res.message());
            }
        } else if ("Discharge".equals(selectedRequest.getOrderType())) {
            // Process discharge
            Response<Void> res = staffController.processDischargeRequest(selectedRequest.getOrderId());
            if (res.success()) {
                statusLabel.setText("Discharge approved successfully. Bed will be made available.");
                clearSelection();
                loadPendingRequests();
            } else {
                statusLabel.setText("Failed to process discharge: " + res.message());
            }
        }
    }

    @FXML
    void onRejectClick(ActionEvent event) {
        if (selectedRequest == null) {
            statusLabel.setText("Please select a request first.");
            return;
        }

        Response<Void> res = staffController.rejectAdmissionDischargeRequest(selectedRequest.getOrderId());
        if (res.success()) {
            statusLabel.setText("Request rejected successfully.");
            clearSelection();
            loadPendingRequests();
        } else {
            statusLabel.setText("Failed to reject request: " + res.message());
        }
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        loadPendingRequests();
        if (availableBedsTable.isVisible()) {
            loadAvailableBeds();
        }
        statusLabel.setText("Data refreshed.");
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

    private void clearSelection() {
        selectedRequest = null;
        selectedBed = null;
        pendingRequestsTable.getSelectionModel().clearSelection();
        availableBedsTable.getSelectionModel().clearSelection();
        selectedRequestLabel.setText("No request selected");
        availableBedsTable.setVisible(false);
        bedSelectionLabel.setText("");
    }
}
