package com.pulsehms.ui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;

public class AuthUI {

    @FXML private TextField userIDinput;
    @FXML private TextField passwordInput;
    @FXML private Button loginButton;

    @FXML
    void onloginbuttonClick() {
        System.out.println("hello");
    }
}