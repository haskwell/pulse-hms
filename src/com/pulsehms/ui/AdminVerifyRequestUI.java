package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AdminVerifyRequestUI {

    @FXML
    private Button searchButton;

    @FXML
    private Button clearButton;

    @FXML
    private Button approveButton;

    @FXML
    private Button rejectButton;

    @FXML
    private Button refreshButton;

    @FXML
    private Button backButton;

    @FXML
    private Button logoutButton;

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
    void onBackClick(ActionEvent event) {
        System.out.println("backButton has been pressed");
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }
}