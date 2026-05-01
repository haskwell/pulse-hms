package com.pulsehms.ui;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;

public class AdminManageUsersUI {

    @FXML
    private Button searchButton;

    @FXML
    private Button clearSearchButton;

    @FXML
    private Button addUserButton;

    @FXML
    private Button editUserButton;

    @FXML
    private Button deactivateUserButton;

    @FXML
    private Button clearFormButton;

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
    void onClearSearchClick(ActionEvent event) {
        System.out.println("clearSearchButton has been pressed");
    }

    @FXML
    void onAddUserClick(ActionEvent event) {
        System.out.println("addUserButton has been pressed");
    }

    @FXML
    void onEditUserClick(ActionEvent event) {
        System.out.println("editUserButton has been pressed");
    }

    @FXML
    void onDeactivateUserClick(ActionEvent event) {
        System.out.println("deactivateUserButton has been pressed");
    }

    @FXML
    void onClearFormClick(ActionEvent event) {
        System.out.println("clearFormButton has been pressed");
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