package com.pulsehms.admin.ui;

import com.pulsehms.admin.controller.AdminController;
import com.pulsehms.shared.model.Doctor;
import com.pulsehms.shared.model.Nurse;
import com.pulsehms.shared.model.Patient;
import com.pulsehms.shared.model.Staff;
import com.pulsehms.shared.model.User;
import com.pulsehms.shared.util.Response;
import com.pulsehms.shared.util.SceneNavigator;
import com.pulsehms.shared.util.Session;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ButtonBar;
import javafx.scene.control.ButtonType;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Dialog;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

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
    private int selectedUserId = -1;

    @FXML
    public void initialize() {

        filterRoleCombo.getItems().addAll("All Roles", "Doctor", "Nurse", "Staff", "Patient");
        filterRoleCombo.setValue("All Roles");
        userRoleCombo.getItems().addAll("Doctor", "Nurse", "Staff", "Patient");

        userIdColumn.setCellValueFactory(new PropertyValueFactory<>("userID"));
        userNameColumn.setCellValueFactory(new PropertyValueFactory<>("fullName"));
        cnicColumn.setCellValueFactory(new PropertyValueFactory<>("cnic"));
        roleColumn.setCellValueFactory(new PropertyValueFactory<>("role"));
        contactColumn.setCellValueFactory(new PropertyValueFactory<>("phoneNumber"));
        accountStatusColumn.setCellValueFactory(cellData ->
                new javafx.beans.property.SimpleStringProperty(
                        cellData.getValue().isActive() ? "Active" : "Inactive"));
        uniqueUsernameColumn.setCellValueFactory(new PropertyValueFactory<>("username"));
        dateCreatedColumn.setCellValueFactory(cellData -> {
            LocalDateTime dt = cellData.getValue().getDateCreated();
            String formatted = dt != null
                    ? dt.format(java.time.format.DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm"))
                    : "—";
            return new javafx.beans.property.SimpleStringProperty(formatted);
        });
        TableColumn<User, Void> editColumn = new TableColumn<>("Edit");
        editColumn.setPrefWidth(100);
        editColumn.setResizable(false);
        editColumn.setSortable(false);
        editColumn.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button("Edit");
            {
                btn.setStyle(
                        "-fx-background-color: #2980b9; -fx-text-fill: white;" +
                                "-fx-font-size: 11px; -fx-cursor: hand; -fx-padding: 3 8 3 8;"
                );
                btn.setOnAction(e -> {
                    User user = getTableView().getItems().get(getIndex());
                    showUserDialog(user);
                });
            }
            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : btn);
            }
        });

        usersTable.getColumns().add(editColumn);

        usersTable.getSelectionModel().selectedItemProperty()
                .addListener((obs, oldVal, newVal) -> {
                    if (newVal != null) {
                        selectedUserId = newVal.getUserID();
                        userRoleCombo.setValue(newVal.getRole());
                        clearStatus();
                    }
                });

        filterRoleCombo.valueProperty().addListener((obs, oldVal, newVal) -> loadTable());

        TableColumn<User, Void> activateColumn = new TableColumn<>("Activate/Deactivate");
        activateColumn.setPrefWidth(140);
        activateColumn.setResizable(false);
        activateColumn.setSortable(false);
        activateColumn.setCellFactory(col -> new TableCell<>() {
            private final Button btn = new Button();
            {
                btn.setStyle(
                        "-fx-text-fill: white; -fx-font-size: 11px;" +
                                "-fx-cursor: hand; -fx-padding: 3 8 3 8;"
                );
                btn.setOnAction(e -> {
                    User user = getTableView().getItems().get(getIndex());
                    deactivateUser(user);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    User user = getTableView().getItems().get(getIndex());
                    if (user.isActive()) {
                        btn.setText("Deactivate");
                        btn.setStyle("-fx-background-color: #bd0d0d; -fx-text-fill: white;" +
                                "-fx-font-size: 11px; -fx-cursor: hand; -fx-padding: 3 8 3 8;");
                    } else {
                        btn.setText("Activate");
                        btn.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white;" +
                                "-fx-font-size: 11px; -fx-cursor: hand; -fx-padding: 3 8 3 8;");
                    }
                    setGraphic(btn);
                }
            }
        });
        usersTable.getColumns().add(activateColumn);

        loadTable();
    }

    public void deactivateUser(User user) {
        Response<Void> response = adminController.deactivateUser(user.getUserID());
        showStatus(response.message(), response.success());
        if (response.success()) {
            loadTable();
        }
    }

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
        usersTable.setItems(FXCollections.observableArrayList(users));
        selectedUserId = -1;
        usersTable.getSelectionModel().clearSelection();
    }

    @FXML void onSearchClick(ActionEvent event) {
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

    @FXML void onClearSearchClick(ActionEvent event) {
        searchUserField.clear();
        loadTable();
        clearStatus();
    }


    @FXML void onRefreshClick(ActionEvent event) {
        loadTable();
        clearStatus();
    }

    @FXML void onClickBackButton(ActionEvent event) {
        SceneNavigator.goBack(event);
    }

    @FXML void onLogoutClick(ActionEvent event) {
        Session.setCurrentUser(null);
        SceneNavigator.switchTo(SceneNavigator.LOGIN, event);
    }
    @FXML void onAddDoctorClick(ActionEvent event) {
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_DOCTOR, event);
        loadTable();
    }

    @FXML void onAddNurseClick(ActionEvent event) {
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_NURSE, event);
        loadTable();
    }

    @FXML void onAddStaffClick(ActionEvent event) {
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_STAFF, event);
        loadTable();
    }

    @FXML void onAddPatientClick(ActionEvent event) {
        SceneNavigator.showDialog(SceneNavigator.ADMIN_ADD_PATIENT, event);
        loadTable();
    }

    private void showUserDialog(User userToEdit) {

        boolean isEditMode = (userToEdit != null);

        Dialog<ButtonType> dialog = new Dialog<>();
        dialog.setTitle(isEditMode ? "Edit User" : "Add New User");
        dialog.setHeaderText(isEditMode
                ? "Viewing / editing: " + userToEdit.getFullName() + "  [" + userToEdit.getRole() + "]"
                : "Enter details for the new user.");

        ButtonType saveButtonType = new ButtonType(
                isEditMode ? "Save Changes" : "Add User", ButtonBar.ButtonData.OK_DONE);
        dialog.getDialogPane().getButtonTypes().addAll(saveButtonType, ButtonType.CANCEL);

        TextField firstNameField = makeTextField(230,
                isEditMode ? safe(userToEdit.getFirstName()) : "", "e.g. Kamran");
        TextField lastNameField  = makeTextField(230,
                isEditMode ? safe(userToEdit.getLastName())  : "", "e.g. Ahmed");
        TextField cnicField      = makeTextField(230,
                isEditMode ? safe(userToEdit.getCnic())         : "", "XXXXX-XXXXXXX-X");
        TextField emailField     = makeTextField(230,
                isEditMode ? safe(userToEdit.getEmail())        : "", "e.g. user@hospital.com");
        TextField phoneField     = makeTextField(230,
                isEditMode ? safe(userToEdit.getPhoneNumber())  : "", "e.g. 0300-1234567");

        ComboBox<String> genderCombo = new ComboBox<>();
        genderCombo.getItems().addAll("Male", "Female", "Other");
        genderCombo.setPrefWidth(230);
        genderCombo.setPromptText("Select gender");
        if (isEditMode && userToEdit.getGender() != null)
            genderCombo.setValue(userToEdit.getGender());

        ComboBox<String> roleCombo = new ComboBox<>();
        roleCombo.getItems().addAll("Doctor", "Nurse", "Staff", "Patient");
        roleCombo.setPrefWidth(230);
        if (isEditMode) {
            roleCombo.setValue(userToEdit.getRole());
            roleCombo.setDisable(true);
        } else {
            roleCombo.setPromptText("Select role");

            String preSelected = userRoleCombo.getValue();
            if (preSelected != null && !preSelected.isBlank())
                roleCombo.setValue(preSelected);
        }

        PasswordField passwordField = new PasswordField();
        passwordField.setPrefWidth(230);
        passwordField.setPromptText("Initial password");

        ComboBox<String> statusCombo = new ComboBox<>();
        statusCombo.getItems().addAll("Active", "Inactive");
        statusCombo.setPrefWidth(230);
        if (isEditMode) statusCombo.setValue(userToEdit.isActive() ? "Active" : "Inactive");

        TextField deptIdField_D  = makeTextField(200,
                isEditMode && userToEdit instanceof Doctor d ? String.valueOf(d.getDepartmentID()) : "",
                "Department ID");
        TextField specField      = makeTextField(200,
                isEditMode && userToEdit instanceof Doctor d ? safe(d.getSpecialization()) : "",
                "e.g. Cardiology");
        TextField qualField      = makeTextField(200,
                isEditMode && userToEdit instanceof Doctor d ? safe(d.getQualification()) : "",
                "e.g. MBBS, FCPS");
        TextArea  aboutField     = makeTextArea(200, 3,
                isEditMode && userToEdit instanceof Doctor d ? safe(d.getAboutMe()) : "",
                "Brief professional bio");
        TextField feeField       = makeTextField(200,
                isEditMode && userToEdit instanceof Doctor d ? String.valueOf(d.getConsultationFee()) : "",
                "e.g. 1500");
        TextField ratingField    = makeTextField(200,
                isEditMode && userToEdit instanceof Doctor d ? String.valueOf(d.getRating()) : "—",
                "");
        ratingField.setEditable(false);
        ratingField.setStyle("-fx-background-color: #f0f0f0; -fx-text-fill: #555;");

        GridPane doctorGrid = buildRoleGrid(
                new String[]{ "Department ID:", "Specialization:", "Qualification:",
                        "About / Bio:", "Consultation Fee (PKR):", "Rating (system):" },
                new Node[] { deptIdField_D, specField, qualField,
                        aboutField, feeField, ratingField }
        );

        TextField deptIdField_N  = makeTextField(200,
                isEditMode && userToEdit instanceof Nurse n ? String.valueOf(n.getDepartmentID()) : "",
                "Department ID");
        ComboBox<String> shiftCombo_N = makeShiftCombo();
        if (isEditMode && userToEdit instanceof Nurse n && n.getShift() != null)
            shiftCombo_N.setValue(n.getShift());

        GridPane nurseGrid = buildRoleGrid(
                new String[]{ "Department ID:", "Shift:" },
                new Node[] { deptIdField_N, shiftCombo_N }
        );

        TextField deptIdField_S  = makeTextField(200,
                isEditMode && userToEdit instanceof Staff s ? String.valueOf(s.getDepartmentID()) : "",
                "Department ID");
        ComboBox<String> shiftCombo_S = makeShiftCombo();
        if (isEditMode && userToEdit instanceof Staff s && s.getShift() != null)
            shiftCombo_S.setValue(s.getShift());

        GridPane staffGrid = buildRoleGrid(
                new String[]{ "Department ID:", "Shift:" },
                new Node[] { deptIdField_S, shiftCombo_S }
        );

        DatePicker dobPicker = new DatePicker();
        dobPicker.setPrefWidth(200);
        if (isEditMode && userToEdit instanceof Patient p && p.getDob() != null)
            dobPicker.setValue(p.getDob());

        ComboBox<String> bloodGroupCombo = new ComboBox<>();
        bloodGroupCombo.getItems().addAll("A+", "A-", "B+", "B-", "AB+", "AB-", "O+", "O-");
        bloodGroupCombo.setPrefWidth(200);
        bloodGroupCombo.setPromptText("Blood group");
        if (isEditMode && userToEdit instanceof Patient p && p.getBloodGroup() != null)
            bloodGroupCombo.setValue(p.getBloodGroup());

        TextField addressField    = makeTextField(200,
                isEditMode && userToEdit instanceof Patient p ? safe(p.getAddress())       : "", "Street address");
        TextField cityField       = makeTextField(200,
                isEditMode && userToEdit instanceof Patient p ? safe(p.getCity())          : "", "City");
        TextField emergNameField  = makeTextField(200,
                isEditMode && userToEdit instanceof Patient p ? safe(p.getEmergencyName()) : "", "Contact person");
        TextField emergPhoneField = makeTextField(200,
                isEditMode && userToEdit instanceof Patient p ? safe(p.getEmergencyPhone()): "", "e.g. 0300-7654321");
        TextField heightField     = makeTextField(200,
                isEditMode && userToEdit instanceof Patient p && p.getHeightCm() > 0
                        ? String.valueOf(p.getHeightCm()) : "", "cm");
        TextField weightField     = makeTextField(200,
                isEditMode && userToEdit instanceof Patient p && p.getWeightKg() > 0
                        ? String.valueOf(p.getWeightKg()) : "", "kg");
        TextArea  allergiesField  = makeTextArea(200, 2,
                isEditMode && userToEdit instanceof Patient p ? safe(p.getAllergies())    : "", "List known allergies");
        TextArea  diseasesField   = makeTextArea(200, 2,
                isEditMode && userToEdit instanceof Patient p ? safe(p.getDiseases())    : "", "Chronic / existing conditions");
        TextArea  medicationsField= makeTextArea(200, 2,
                isEditMode && userToEdit instanceof Patient p ? safe(p.getMedications()) : "", "Current medications");

        GridPane patientGrid = buildRoleGrid(
                new String[]{ "Date of Birth:", "Blood Group:", "Address:", "City:",
                        "Emergency Contact:", "Emergency Phone:",
                        "Height (cm):", "Weight (kg):",
                        "Allergies:", "Diseases:", "Medications:" },
                new Node[] { dobPicker, bloodGroupCombo, addressField, cityField,
                        emergNameField, emergPhoneField, heightField, weightField,
                        allergiesField, diseasesField, medicationsField }
        );

        GridPane commonGrid = new GridPane();
        commonGrid.setHgap(12);
        commonGrid.setVgap(10);

        int row = 0;
        commonGrid.add(boldLabel("First Name:"), 0, row); commonGrid.add(firstNameField, 1, row++);
        commonGrid.add(boldLabel("Last Name:"),  0, row); commonGrid.add(lastNameField,  1, row++);
        commonGrid.add(boldLabel("CNIC:"),       0, row); commonGrid.add(cnicField,      1, row++);
        commonGrid.add(boldLabel("Email:"),      0, row); commonGrid.add(emailField,     1, row++);
        commonGrid.add(boldLabel("Phone:"),      0, row); commonGrid.add(phoneField,     1, row++);
        commonGrid.add(boldLabel("Gender:"),     0, row); commonGrid.add(genderCombo,    1, row++);
        commonGrid.add(boldLabel("Role:"),       0, row); commonGrid.add(roleCombo,      1, row++);
        if (!isEditMode) {
            commonGrid.add(boldLabel("Password:"), 0, row); commonGrid.add(passwordField, 1, row++);
        } else {
            commonGrid.add(boldLabel("Status:"),   0, row); commonGrid.add(statusCombo,   1, row++);
        }

        Separator sep = new Separator();
        sep.setPadding(new Insets(6, 0, 6, 0));

        Label roleHeader = new Label("— Role-Specific Details —");
        roleHeader.setStyle("-fx-font-weight: bold; -fx-text-fill: #2c3e50; -fx-font-size: 12px;");

        StackPane rolePane = new StackPane();

        Runnable updateRolePane = () -> {
            rolePane.getChildren().clear();
            switch (safe(roleCombo.getValue())) {
                case "Doctor"  -> rolePane.getChildren().add(doctorGrid);
                case "Nurse"   -> rolePane.getChildren().add(nurseGrid);
                case "Staff"   -> rolePane.getChildren().add(staffGrid);
                case "Patient" -> rolePane.getChildren().add(patientGrid);
            }
        };
        roleCombo.valueProperty().addListener((o, ov, nv) -> updateRolePane.run());
        updateRolePane.run();

        VBox mainBox = new VBox(12, commonGrid, sep, roleHeader, rolePane);
        mainBox.setPadding(new Insets(20, 30, 16, 20));

        ScrollPane scrollPane = new ScrollPane(mainBox);
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(540);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");

        dialog.getDialogPane().setContent(scrollPane);
        dialog.getDialogPane().setMinWidth(470);
        dialog.getDialogPane().setPrefWidth(490);

        Node saveButton = dialog.getDialogPane().lookupButton(saveButtonType);

        Runnable checkReady = () -> {
            boolean ready = !firstNameField.getText().isBlank()
                    && !lastNameField.getText().isBlank()
                    && !cnicField.getText().isBlank()
                    && !phoneField.getText().isBlank()
                    && genderCombo.getValue() != null
                    && roleCombo.getValue()   != null
                    && (isEditMode || !passwordField.getText().isBlank());
            saveButton.setDisable(!ready);
        };

        firstNameField.textProperty().addListener((o, ov, nv) -> checkReady.run());
        lastNameField .textProperty().addListener((o, ov, nv) -> checkReady.run());
        cnicField     .textProperty().addListener((o, ov, nv) -> checkReady.run());
        phoneField    .textProperty().addListener((o, ov, nv) -> checkReady.run());
        genderCombo   .valueProperty().addListener((o, ov, nv) -> checkReady.run());
        roleCombo     .valueProperty().addListener((o, ov, nv) -> checkReady.run());
        if (!isEditMode)
            passwordField.textProperty().addListener((o, ov, nv) -> checkReady.run());
        checkReady.run();

        javafx.application.Platform.runLater(firstNameField::requestFocus);

        Optional<ButtonType> result = dialog.showAndWait();

        if (result.isPresent() && result.get() == saveButtonType) {

            String chosenRole = roleCombo.getValue();

            if (!isEditMode) {

                Response<User> response = adminController.addUser(
                        firstNameField.getText().trim(),
                        lastNameField.getText().trim(),
                        cnicField.getText().trim(),
                        chosenRole,
                        phoneField.getText().trim(),
                        passwordField.getText().trim()
                );
                showStatus(response.message(), response.success());
                if (response.success()) {
                    loadTable();
                    userRoleCombo.setValue(null);
                }

            } else {

                userToEdit.setFirstName(firstNameField.getText().trim());
                userToEdit.setLastName (lastNameField.getText().trim());
                userToEdit.setCnic     (cnicField.getText().trim());
                userToEdit.setEmail    (emailField.getText().trim());
                userToEdit.setPhoneNumber(phoneField.getText().trim());
                userToEdit.setGender   (genderCombo.getValue());
                userToEdit.setActive   ("Active".equals(statusCombo.getValue()));

                switch (chosenRole) {
                    case "Doctor" -> {
                        Doctor d = (Doctor) userToEdit;
                        parseDeptId(deptIdField_D.getText(), d::setDepartmentID);
                        d.setSpecialization(specField.getText().trim());
                        d.setQualification (qualField.getText().trim());
                        d.setAboutMe       (aboutField.getText().trim());
                        parseDouble(feeField.getText(), d::setConsultationFee);
                    }
                    case "Nurse" -> {
                        Nurse n = (Nurse) userToEdit;
                        parseDeptId(deptIdField_N.getText(), n::setDepartmentID);
                        n.setShift(shiftCombo_N.getValue());
                    }
                    case "Staff" -> {
                        Staff s = (Staff) userToEdit;
                        parseDeptId(deptIdField_S.getText(), s::setDepartmentID);
                        s.setShift(shiftCombo_S.getValue());
                    }
                    case "Patient" -> {
                        Patient p = (Patient) userToEdit;
                        p.setDob          (dobPicker.getValue());
                        p.setBloodGroup   (bloodGroupCombo.getValue());
                        p.setAddress      (addressField.getText().trim());
                        p.setCity         (cityField.getText().trim());
                        p.setEmergencyName (emergNameField.getText().trim());
                        p.setEmergencyPhone(emergPhoneField.getText().trim());
                        parseDouble(heightField.getText(), p::setHeightCm);
                        parseDouble(weightField.getText(), p::setWeightKg);
                        p.setAllergies  (allergiesField.getText().trim());
                        p.setDiseases   (diseasesField.getText().trim());
                        p.setMedications(medicationsField.getText().trim());
                    }
                }

                Response<User> response = adminController.updateUser(userToEdit);
                showStatus(response.message(), response.success());
                if (response.success()) loadTable();
            }
        }
    }

    private GridPane buildRoleGrid(String[] labels, Node[] controls) {
        GridPane grid = new GridPane();
        grid.setHgap(12);
        grid.setVgap(8);
        for (int i = 0; i < labels.length; i++) {
            grid.add(boldLabel(labels[i]), 0, i);
            grid.add(controls[i],          1, i);
        }
        return grid;
    }

    private TextField makeTextField(double prefWidth, String value, String prompt) {
        TextField tf = new TextField(value);
        tf.setPrefWidth(prefWidth);
        tf.setPromptText(prompt);
        return tf;
    }

    private TextArea makeTextArea(double prefWidth, int rows, String value, String prompt) {
        TextArea ta = new TextArea(value);
        ta.setPrefWidth(prefWidth);
        ta.setPrefRowCount(rows);
        ta.setPromptText(prompt);
        ta.setWrapText(true);
        return ta;
    }

    private ComboBox<String> makeShiftCombo() {
        ComboBox<String> cb = new ComboBox<>();
        cb.getItems().addAll("Morning", "Evening", "Night");
        cb.setPromptText("Select shift");
        cb.setPrefWidth(200);
        return cb;
    }

    private Label boldLabel(String text) {
        Label lbl = new Label(text);
        lbl.setStyle("-fx-font-weight: bold; -fx-text-fill: black;");
        return lbl;
    }

    private void parseDeptId(String text, java.util.function.IntConsumer setter) {
        try { setter.accept(Integer.parseInt(text.trim())); } catch (NumberFormatException ignored) {}
    }

    private void parseDouble(String text, java.util.function.DoubleConsumer setter) {
        try { setter.accept(Double.parseDouble(text.trim())); } catch (NumberFormatException ignored) {}
    }

    private String safe(String s) {
        return s != null ? s : "";
    }

    private void showStatus(String message, boolean success) {
        statusLabel.setText(message);
        statusLabel.setTextFill(success ? Color.GREEN : Color.RED);
    }

    private void clearStatus() {
        statusLabel.setText("");
    }
}