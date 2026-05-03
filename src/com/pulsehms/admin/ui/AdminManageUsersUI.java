package com.pulsehms.admin.ui;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.shared.model.User;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class AdminManageUsersUI {

    @FXML private Button searchButton;
    @FXML private Button clearSearchButton;
    @FXML private Button backButton;
    @FXML private Button logoutButton;
    @FXML private Label titleLabel;
    @FXML private Label filterRoleLabel;
    @FXML private Label userRoleLabel;
    @FXML private Label formTitleLabel;
    @FXML private Label statusLabel;
    @FXML private ComboBox<String> filterRoleCombo;
    @FXML private ComboBox<String> userRoleCombo;
    @FXML private TextField searchUserField;
    @FXML private TableView<User>            usersTable;
    @FXML private TableColumn<User, Integer> userIdColumn;
    @FXML private TableColumn<User, String>  userNameColumn;
    @FXML private TableColumn<User, String>  cnicColumn;
    @FXML private TableColumn<User, String>  roleColumn;
    @FXML private TableColumn<User, String>  contactColumn;
    @FXML private TableColumn<User, String>  accountStatusColumn;
    @FXML private TableColumn<User, String>  uniqueUsernameColumn;
    @FXML private TableColumn<User, String> dateCreatedColumn;
    @FXML private Button addDoctorButton;
    @FXML private Button addNurseButton;
    @FXML private Button addStaffButton;
    @FXML private Button addPatientButton;

    private final AdminController adminController = new AdminController();

    @FXML
    public void initialize() {

    }

}