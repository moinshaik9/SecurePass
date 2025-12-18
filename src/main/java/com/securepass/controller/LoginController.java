package com.securepass.controller;

import com.securepass.service.AuthService;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class LoginController {

    @FXML
    private TextField usernameField;

    @FXML
    private PasswordField passwordField;

    @FXML
    public void handleRegister() {
        boolean success = AuthService.register(
                usernameField.getText(),
                passwordField.getText()
        );
        showAlert(success ? "User Registered" : "Registration Failed");
    }

    @FXML
    public void handleLogin() {
        boolean success = AuthService.login(
                usernameField.getText(),
                passwordField.getText()
        );
        showAlert(success ? "Login Successful" : "Invalid Credentials");
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
