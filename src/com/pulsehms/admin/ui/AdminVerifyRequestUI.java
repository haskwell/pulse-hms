package com.pulsehms.admin.ui;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.shared.model.VerificationRequest;
import com.pulsehms.shared.util.AppFactory;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.Session;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.input.MouseEvent;
import com.pulsehms.shared.util.SceneNavigator;

import java.time.format.DateTimeFormatter;
import java.time.LocalDateTime;
import java.util.List;

public class AdminVerifyRequestUI {

    private final AdminController adminController = AppFactory.createAdminController();

    @FXML private Button searchButton;
    @FXML private Button clearButton;
    @FXML private Button approveButton;
    @FXML private Button rejectButton;
    @FXML private Button refreshButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;

    @FXML private ComboBox<String> filterStatusCombo;
    @FXML private TextField searchDoctorField;
    @FXML private TextField rejectionReasonField;

    @FXML private TableView<VerificationRequest> requestsTable;
    @FXML private TableColumn<VerificationRequest, Integer> requestIdColumn;
    @FXML private TableColumn<VerificationRequest, Integer> doctorIdColumn;
    @FXML private TableColumn<VerificationRequest, String> doctorNameColumn;
    @FXML private TableColumn<VerificationRequest, String> changedFieldsColumn;
    @FXML private TableColumn<VerificationRequest, String> submittedOnColumn;
    @FXML private TableColumn<VerificationRequest, String> requestStatusColumn;

    @FXML private Label selectedDoctorLabel;
    @FXML private Label oldSpecializationLabel;
    @FXML private Label newSpecializationLabel;
    @FXML private Label oldQualificationLabel;
    @FXML private Label newQualificationLabel;
    @FXML private Label oldFeeLabel;
    @FXML private Label newFeeLabel;
    @FXML private Label oldAboutMeLabel;
    @FXML private Label newAboutMeLabel;
    @FXML private Label statusLabel;

    private List<VerificationRequest> allRequests; // Store all requests for filtering
    
    @FXML
    public void initialize() {
        filterStatusCombo.setItems(FXCollections.observableArrayList("All", "Pending", "Approved", "Rejected"));
        filterStatusCombo.getSelectionModel().selectFirst();
        
        filterStatusCombo.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            filterRequests();
        });

        requestIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getRequestID()).asObject());
        doctorIdColumn.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getDoctorID()).asObject());
        doctorNameColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDoctorName()));
        changedFieldsColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getChangedFields()));
        submittedOnColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSubmittedDate().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"))));
        requestStatusColumn.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRequestStatus()));

        getVerificationRequests();
    }

    private void populateTable(List<VerificationRequest> res) {
        allRequests = res;
        filterRequests();
    }
    
    private void filterRequests() {
        String selectedStatus = filterStatusCombo.getSelectionModel().getSelectedItem();
        
        List<VerificationRequest> filteredRequests;
        if ("All".equals(selectedStatus)) {
            filteredRequests = allRequests;
        } else {
            filteredRequests = allRequests.stream()
                .filter(request -> selectedStatus.equals(request.getRequestStatus()))
                .collect(java.util.stream.Collectors.toList());
        }
        
        requestsTable.setItems(FXCollections.observableArrayList(filteredRequests));
    }

    private void getVerificationRequests() {
        Response<List<VerificationRequest>> res = adminController.getAllRequests();
        if(res.success()){
            populateTable(res.data());
        }
        else{
            statusLabel.setText("Failed to load requests: " + res.message());
        }
    }

    @FXML
    void onRowClick(MouseEvent event) {
        VerificationRequest selectedRequest = requestsTable.getSelectionModel().getSelectedItem();
        if (selectedRequest != null) {
            displayRequestDetails(selectedRequest);
        }
    }

    @FXML
    void onSearchClick(ActionEvent event) {
        String query = searchDoctorField.getText().trim();
        if(query.isEmpty()){
            statusLabel.setText("Please enter a doctor name to search.");
            return;
        }
        Response<List<VerificationRequest>> res = adminController.searchRequests(query);
        if(res.success()){
            populateTable(res.data());
            statusLabel.setText("Search completed. Found " + res.data().size() + " requests.");
        }
        else{
            statusLabel.setText("Search failed: " + res.message());
        }
    }

    @FXML
    void onClearClick(ActionEvent event) {
        searchDoctorField.clear();
        rejectionReasonField.clear();
        filterStatusCombo.getSelectionModel().selectFirst();
        selectedDoctorLabel.setText("");
        oldSpecializationLabel.setText("");
        newSpecializationLabel.setText("");
        oldQualificationLabel.setText("");
        newQualificationLabel.setText("");
        oldFeeLabel.setText("");
        newFeeLabel.setText("");
        oldAboutMeLabel.setText("");
        newAboutMeLabel.setText("");
        filterRequests();
    }

    @FXML
    void onApproveClick(ActionEvent event) {
        int requestID = requestsTable.getSelectionModel().getSelectedItem().getRequestID();
        int doctorID = requestsTable.getSelectionModel().getSelectedItem().getDoctorID();
        Response<Void> res = adminController.approveRequest(requestID, doctorID);
        if(res.success()){
            statusLabel.setText("Request approved successfully.");
            getVerificationRequests();
        }
        else{
            statusLabel.setText("Failed to approve request: " + res.message());
        }
    }

    @FXML
    void onRejectClick(ActionEvent event) {
        int requestID = requestsTable.getSelectionModel().getSelectedItem().getRequestID();
        String reason = rejectionReasonField.getText().trim();
        if(reason.isEmpty()){
            statusLabel.setText("Please enter a reason for rejection.");
            return;
        }
        Response<Void> res = adminController.rejectRequest(requestID, reason);
        if(res.success()){
            statusLabel.setText("Request rejected successfully.");
            getVerificationRequests();
        }
        else{
            statusLabel.setText("Failed to reject request: " + res.message());
        }
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        getVerificationRequests();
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

    void displayRequestDetails(VerificationRequest request) {
        if(request == null) return;

        selectedDoctorLabel.setText(request.getDoctorName() + " (ID: " + request.getDoctorID() + ")");
        oldSpecializationLabel.setText(request.getOldSpecialization());
        newSpecializationLabel.setText(request.getSpecialization());
        oldQualificationLabel.setText(request.getOldQualification());
        newQualificationLabel.setText(request.getQualification());
        oldFeeLabel.setText("Rs" + request.getOldConsultationFee());
        newFeeLabel.setText("Rs" + request.getConsultationFee());
        oldAboutMeLabel.setText(request.getOldAboutMe());
        newAboutMeLabel.setText(request.getAboutMe());

    }
}