package com.pulsehms.admin.ui;

import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import com.pulsehms.util.SceneNavigator;

public class AdminManageUsersUI {

    @FXML private Button searchButton;
    @FXML private Button clearSearchButton;
    @FXML private Button addUserButton;
    @FXML private Button editUserButton;
    @FXML private Button deactivateUserButton;
    @FXML private Button clearFormButton;
    @FXML private Button refreshButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label titleLabel;
    @FXML private ComboBox filterRoleCombo;
    @FXML private TextField searchUserField;
    @FXML private TableView usersTable;
    @FXML private TableColumn userIdColumn;
    @FXML private TableColumn userNameColumn;
    @FXML private TableColumn cnicColumn;
    @FXML private TableColumn roleColumn;
    @FXML private TableColumn contactColumn;
    @FXML private TableColumn accountStatusColumn;
    @FXML private TextField userNameField;
    @FXML private TextField userCnicField;
    @FXML private ComboBox userRoleCombo;
    @FXML private TextField userContactField;
    @FXML private TextField userPasswordField;
    @FXML private Label statusLabel;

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
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        System.out.println("logoutButton has been pressed");
    }
}
