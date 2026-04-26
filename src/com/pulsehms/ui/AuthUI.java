package com.pulsehms.ui;

import com.pulsehms.model.User;
import com.pulsehms.util.Session;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.scene.control.Label;

import com.pulsehms.controller.AuthController;
import javafx.stage.Stage;

public class AuthUI {

    AuthController authController = new AuthController();

    @FXML private TextField usernameInput;
    @FXML private TextField passwordInput;
    @FXML private Button loginButton;
    @FXML private Label messageLabel;

    @FXML
    void onLoginButtonClick() {
        String userID = usernameInput.getText();
        String password = passwordInput.getText();
        boolean success = authController.login(userID, password);
        if (success) {
            User user = Session.getInstance().getCurrentUser();
            String name = user.getUsername();
            messageLabel.setText("Login Successful. Welcome " + name);
            navigateToDashboard();
        }
        else{
            messageLabel.setText("Login Failed");
        }
    }

    void navigateToDashboard() {
        try{
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("dashboard.fxml")
            );
            Parent root = loader.load();
            Scene scene = new Scene(root, 640, 400);
            Stage stage = (Stage) loginButton.getScene().getWindow();
            stage.setScene(scene);
            stage.setTitle("Pulse HMS - Dashboard");
        }
        catch(Exception e){
            System.out.println("Switch failed: " + e.getMessage());
        }


    }
}