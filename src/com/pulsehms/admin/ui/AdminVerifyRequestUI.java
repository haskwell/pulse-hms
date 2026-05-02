package com.pulsehms.admin.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.shared.util.SceneNavigator;

public class AdminVerifyRequestUI {

    @FXML private Button searchButton;
    @FXML private Button clearButton;
    @FXML private Button approveButton;
    @FXML private Button rejectButton;
    @FXML private Button refreshButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label titleLabel;
    @FXML private ComboBox filterStatusCombo;
    @FXML private TextField searchDoctorField;
    @FXML private TableView requestsTable;
    @FXML private TableColumn requestIdColumn;
    @FXML private TableColumn doctorIdColumn;
    @FXML private TableColumn doctorNameColumn;
    @FXML private TableColumn changeTypeColumn;
    @FXML private TableColumn submittedOnColumn;
    @FXML private TableColumn requestStatusColumn;
    @FXML private Label selectedDoctorLabel;
    @FXML private TextArea requestDetailsArea;
    @FXML private TextField rejectionReasonField;
    @FXML private Label statusLabel;

    @FXML
    void onSearchClick(ActionEvent event) {
        System.out.println("searchButton has been pressed");
    }

    @FXML
    void onClearClick(ActionEvent event) {
        System.out.println("clearButton has been pressed");
    }

    @FXML
    void onApproveClick(ActionEvent event) {
        System.out.println("approveButton has been pressed");
    }

    @FXML
    void onRejectClick(ActionEvent event) {
        System.out.println("rejectButton has been pressed");
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        System.out.println("refreshButton has been pressed");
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
