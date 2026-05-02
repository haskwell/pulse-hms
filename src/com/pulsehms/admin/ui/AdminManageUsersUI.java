package com.pulsehms.admin.ui;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.shared.model.User;
import com.pulsehms.util.Response;
import com.pulsehms.util.SceneNavigator;
import com.pulsehms.util.Session;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.paint.Color;

import java.util.List;
import java.util.Optional;

public class AdminManageUsersUI {

    // ── FXML injections ────────────────────────────────────────────
    @FXML private Button   searchButton;
    @FXML private Button   clearSearchButton;
    @FXML private Button   addUserButton;
    @FXML private Button   backButton;
    @FXML private Button   logoutButton;

    @FXML private Label    titleLabel;
    @FXML private Label    filterRoleLabel;
    @FXML private Label    userRoleLabel;
    @FXML private Label    formTitleLabel;
    @FXML private Label    statusLabel;

    @FXML private ComboBox<String> filterRoleCombo;
    @FXML private ComboBox<String> userRoleCombo;

    @FXML private TextField searchUserField;

    @FXML private TableView<User>                usersTable;
    @FXML private TableColumn<User, Integer>     userIdColumn;
    @FXML private TableColumn<User, String>      userNameColumn;
    @FXML private TableColumn<User, String>      cnicColumn;
    @FXML private TableColumn<User, String>      roleColumn;
    @FXML private TableColumn<User, String>      contactColumn;
    @FXML private TableColumn<User, String>      accountStatusColumn;

    // ── Controller ─────────────────────────────────────────────────
    private final AdminController adminController = new AdminController();

    // ── State ──────────────────────────────────────────────────────
    private int selectedUserId = -1;

    // ──────────────────────────────────────────────────────────────
    // initialize
    // ──────────────────────────────────────────────────────────────
    @FXML
    public void initialize() {

        // Combo boxes
        filterRoleCombo.getItems().addAll("All Roles", "Doctor", "Nurse", "Staff", "Patient");
        filterRoleCombo.setValue("All Roles");
        userRoleCombo.getItems().addAll("Doctor", "Nurse", "Staff", "Patient");

        // Standard columns
        userIdColumn.setCellValueFactory(new PropertyValueFactory<>("userID"));
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        cnicColumn.setCellValueFactory(new PropertyValueFactory<>("cnic"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        contactColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        accountStatusColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue().isActive() ? "Active" : "Inactive"));

        // ── "View Details" button column ───────────────────────────
        TableColumn<User, Void> detailsColumn = new TableColumn<>("Details");
        detailsColumn.setPrefWidth(100);
        detailsColumn.setResizable(false);
        detailsColumn.setSortable(false);

        detailsColumn.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("View Details");

            {
                btn.setStyle(
                        "-fx-background-color: #2980b9; -fx-text-fill: white; " +
                                "-fx-font-size: 11px; -fx-cursor: hand; -fx-padding: 3 8 3 8;"
                );
                btn.setOnAction(e -> {
                    User user = getTableView().getItems().get(getIndex());
                    showUserDetailsDialog(user);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        // Append the button column as the last column in the table
        usersTable.getColumns().add(detailsColumn);

        // Row-selection listener
        usersTable.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        selectedUserId = newVal.getUserID();
                        userRoleCombo.setValue(newVal.getRole());
                        clearStatus();
                    }
                });

        // Filter combo auto-refresh
        filterRoleCombo.valueProperty().addListener((obs, oldVal, newVal) -> loadTable());

        loadTable();
    }

    // ──────────────────────────────────────────────────────────────
    // Table helpers
    // ──────────────────────────────────────────────────────────────

    private void loadTable() {
        String role = filterRoleCombo.getValue();
        Response<List<User>> response = adminController.getAllUsers(role);
        populateTable(response.data());
    }

    private void populateTable(List<User> users) {
        if (users == null) {
            usersTable.setItems(FXCollections.emptyObservableList());
            return;
        }
        ObservableList<User> data = FXCollections.observableArrayList(users);
        usersTable.setItems(data);
        selectedUserId = -1;
        usersTable.getSelectionModel().clearSelection();
    }

    // ──────────────────────────────────────────────────────────────
    // Button handlers
    // ──────────────────────────────────────────────────────────────

    @FXML
    void onSearchClick(ActionEvent event) {
        String keyword = searchUserField.getText();
        String role    = filterRoleCombo.getValue();
        Response<List<User>> response = adminController.searchUsers(keyword, role);
        populateTable(response.data());

        if (response.data() == null || response.data().isEmpty()) {
            showStatus("No users found matching your search.", false);
        } else {
            showStatus("Found " + response.data().size() + " user(s).", true);
        }
    }

    @FXML
    void onClearSearchClick(ActionEvent event) {
        searchUserField.clear();
        loadTable();
        clearStatus();
    }

    /** Opens a single dialog with ALL fields at once — no sequential prompts. */
    @FXML
    void onAddUserClick(ActionEvent event) {
        showAddUserDialog();
    }

    // ── Unused handlers kept for controller compatibility ──────────

    @FXML
    void onEditUserClick(ActionEvent event) {
        System.out.println("onEditUserClick triggered");
    }

    @FXML
    void onDeactivateUserClick(ActionEvent event) {
        System.out.println("onDeactivateUserClick triggered");
    }

    @FXML
    void onClearFormClick(ActionEvent event) {
        System.out.println("onClearFormClick triggered");
    }

    @FXML
    void onRefreshClick(ActionEvent event) {
        loadTable();
        clearStatus();
    }

    @FXML
    void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }

    @FXML
    void onLogoutClick(ActionEvent event) {
        Session.setCurrentUser(null);
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }

    // ──────────────────────────────────────────────────────────────
    // Add User Dialog  –  ONE window with ALL fields
    // ──────────────────────────────────────────────────────────────

    private void showAddUserDialog() {

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle("Add New User");
        dialog.setHeaderText("Enter all details for the new user.");

        ButtonType addButtonType = new ButtonType("Add User", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(addButtonType, ButtonType.CANCEL);

        // ── Build the form ─────────────────────────────────────────
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(10);
        grid.setPadding(new Insets(20, 30, 10, 20));
        grid.setAlignment(Pos.CENTER_LEFT);

        TextField firstNameField = new TextField();
        firstNameField.setPromptText("e.g. Kamran");
        firstNameField.setPrefWidth(230);

        TextField lastNameField = new TextField();
        lastNameField.setPromptText("e.g. Ahmed");
        lastNameField.setPrefWidth(230);

        TextField cnicField = new TextField();
        cnicField.setPromptText("XXXXX-XXXXXXX-X");
        cnicField.setPrefWidth(230);

        TextField contactField = new TextField();
        contactField.setPromptText("e.g. 0300-1234567");
        contactField.setPrefWidth(230);

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Initial password");
        passwordField.setPrefWidth(230);

        ComboBox<String> roleCombo = new ComboBox<>();
        roleCombo.getItems().addAll("Doctor", "Nurse", "Staff", "Patient");
        roleCombo.setPromptText("Select role");
        roleCombo.setPrefWidth(230);

        // Pre-fill role if already chosen on the main screen
        String preSelected = userRoleCombo.getValue();
        if (preSelected != null && !preSelected.isBlank()) {
            roleCombo.setValue(preSelected);
        }

        // Validation message shown inside the dialog
        Label validationLabel = new Label();
        validationLabel.setTextFill(Color.RED);
        validationLabel.setWrapText(true);
        validationLabel.setMaxWidth(360);

        grid.add(new Label("First Name:"), 0, 0);  grid.add(firstNameField, 1, 0);
        grid.add(new Label("Last Name:"),  0, 1);  grid.add(lastNameField,  1, 1);
        grid.add(new Label("CNIC:"),       0, 2);  grid.add(cnicField,      1, 2);
        grid.add(new Label("Contact:"),    0, 3);  grid.add(contactField,   1, 3);
        grid.add(new Label("Password:"),   0, 4);  grid.add(passwordField,  1, 4);
        grid.add(new Label("Role:"),       0, 5);  grid.add(roleCombo,      1, 5);
        grid.add(validationLabel,          0, 6, 2, 1);

        dialog.getDialogPane().setContent(grid);
        dialog.getDialogPane().setMinWidth(430);

        // ── Keep Add button disabled until every field has a value ─
        javafx.scene.Node addButton = dialog.getDialogPane().lookupButton(addButtonType);
        addButton.setDisable(true);

        Runnable checkAllFilled = () -> {
            boolean ready =
                    !firstNameField.getText().isBlank() &&
                            !lastNameField.getText().isBlank()  &&
                            !cnicField.getText().isBlank()      &&
                            !contactField.getText().isBlank()   &&
                            !passwordField.getText().isBlank()  &&
                            roleCombo.getValue() != null;
            addButton.setDisable(!ready);
        };

        firstNameField.textProperty().addListener((o, ov, nv) -> checkAllFilled.run());
        lastNameField .textProperty().addListener((o, ov, nv) -> checkAllFilled.run());
        cnicField     .textProperty().addListener((o, ov, nv) -> checkAllFilled.run());
        contactField  .textProperty().addListener((o, ov, nv) -> checkAllFilled.run());
        passwordField .textProperty().addListener((o, ov, nv) -> checkAllFilled.run());
        roleCombo     .valueProperty().addListener((o, ov, nv) -> checkAllFilled.run());

        // Auto-focus first field when dialog opens
        javafx.application.Platform.runLater(firstNameField::requestFocus);

        // ── Show dialog and process result ─────────────────────────
        Optional<ButtonType> result = dialog.showAndWait();

        if (result.isPresent() && result.get() == addButtonType) {

            Response<User> response = adminController.addUser(
                    firstNameField.getText().trim(),
                    lastNameField.getText().trim(),
                    cnicField.getText().trim(),
                    roleCombo.getValue(),
                    contactField.getText().trim(),
                    passwordField.getText().trim()
            );

            showStatus(response.message(), response.success());

            if (response.success()) {
                loadTable();
                userRoleCombo.setValue(null);
            }
        }
    }

    // ──────────────────────────────────────────────────────────────
    // View Details Dialog
    // ──────────────────────────────────────────────────────────────

    private void showUserDetailsDialog(User user) {

        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("User Details");
        alert.setHeaderText(user.getFullName() + "  [" + user.getRole() + "]");

        GridPane grid = new GridPane();
        grid.setHgap(16);
        grid.setVgap(8);
        grid.setPadding(new Insets(16, 24, 10, 10));

        int row = 0;
        grid.add(boldLabel("User ID:"),    0, row); grid.add(new Label(String.valueOf(user.getUserID())), 1, row++);
        grid.add(boldLabel("Username:"),   0, row); grid.add(new Label(user.getUsername()),               1, row++);
        grid.add(boldLabel("First Name:"), 0, row); grid.add(new Label(user.getFirstName()),              1, row++);
        grid.add(boldLabel("Last Name:"),  0, row); grid.add(new Label(user.getLastName()),               1, row++);
        grid.add(boldLabel("CNIC:"),       0, row); grid.add(new Label(user.getCnic()),                   1, row++);
        grid.add(boldLabel("Email:"),      0, row); grid.add(new Label(user.getEmail()),                  1, row++);
        grid.add(boldLabel("Phone:"),      0, row); grid.add(new Label(user.getPhoneNumber()),            1, row++);
        grid.add(boldLabel("Gender:"),     0, row); grid.add(new Label(user.getGender()),                 1, row++);
        grid.add(boldLabel("Role:"),       0, row); grid.add(new Label(user.getRole()),                   1, row++);

        Label statusVal = new Label(user.isActive() ? "Active" : "Inactive");
        statusVal.setTextFill(user.isActive() ? Color.GREEN : Color.RED);
        grid.add(boldLabel("Status:"), 0, row);
        grid.add(statusVal,            1, row);

        alert.getDialogPane().setContent(grid);
        alert.getDialogPane().setMinWidth(380);
        alert.showAndWait();
    }

    // ──────────────────────────────────────────────────────────────
    // Helpers
    // ──────────────────────────────────────────────────────────────

    private Label boldLabel(String text) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-font-weight: bold;");
        return lbl;
    }

    private void showStatus(String message, boolean success) {
        statusLabel.setText(message);
        statusLabel.setTextFill(success ? Color.GREEN : Color.RED);
    }

    private void clearStatus() {
        statusLabel.setText("");
    }
}