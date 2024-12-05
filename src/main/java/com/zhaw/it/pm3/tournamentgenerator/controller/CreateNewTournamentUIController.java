package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.persons.Administrator;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class CreateNewTournamentUIController {

    @FXML
    private TextField groupCountTextField;

    @FXML
    private TextField teamCountTextField;

    @FXML
    private Label creatorIdLabel;

    @FXML
    private TextField tournamentNameTextField;

    private Administrator admin;

    @FXML
    private void switchToPlayerAssignment(ActionEvent event) {
        // Validate inputs
        String groupCountText = groupCountTextField.getText();
        if (groupCountText == null || groupCountText.isEmpty()) {
            showAlert("Invalid Input", "Number of Groups is required.");
            return;
        }

        int groupCount;
        try {
            groupCount = Integer.parseInt(groupCountText);
            if (groupCount <= 0) {
                showAlert("Invalid Input", "Number of Groups must be greater than zero.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Number of Groups must be a valid integer.");
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/PlayerAssignment.fxml"));
            Parent playerAssignmentUIParent = loader.load();

            // Get the controller of the next scene
            PlayerAssignmentController controller = loader.getController();
            // Pass the number of groups to the controller
            controller.setGroupCount(groupCount);

            Scene playerAssignmentUIScene = new Scene(playerAssignmentUIParent);

            // Get current stage and set new scene
            Stage window = (Stage) ((Node) event.getSource()).getScene().getWindow();
            window.setScene(playerAssignmentUIScene);
            window.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Helper method to show alert dialogs
    private void showAlert(String title, String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }




    public void setAdminLabel(String adminName) {
        creatorIdLabel.setText(adminName);
    }

    public void setAdmin(Administrator currentAdmin) {
        this.admin = currentAdmin;
    }
}
