package com.example.demo.controllers;

import com.example.demo.dao.CustomerDAO;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class AddCustomerController {
    @FXML private TextField nameField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;
    @FXML private Label statusLabel;

    @FXML
    private void handleAddCustomer() {
        String name = nameField.getText();
        String phone = phoneField.getText();
        String email = emailField.getText();
        if (name.isEmpty() || phone.isEmpty() || email.isEmpty()) {
            statusLabel.setText("All fields are required.");
            return;
        }
        boolean success = CustomerDAO.addCustomer(name, phone, email);
        if (success) {
            statusLabel.setText("Customer added successfully.");
            nameField.clear();
            phoneField.clear();
            emailField.clear();
        } else {
            statusLabel.setText("Failed to add customer.");
        }
    }

    @FXML
    private void handleBack() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/example/demo/employee-dashboard-view.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) nameField.getScene().getWindow();
            stage.setScene(new Scene(root));
        } catch (IOException e) {
            statusLabel.setText("Failed to go back.");
        }
    }
}
