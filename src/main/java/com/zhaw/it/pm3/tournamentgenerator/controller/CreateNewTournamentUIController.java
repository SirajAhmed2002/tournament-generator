package com.zhaw.it.pm3.tournamentgenerator.controller;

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

import com.zhaw.it.pm3.tournamentgenerator.domain.DataModel;

import java.io.IOException;

public class CreateNewTournamentUIController {

    @FXML
    private TextField teamCountTextField;

    @FXML
    private Label creatorIdLabel;

    @FXML
    private TextField tournamentNameTextField;

    private DataModel dataModel;

    @FXML
    public void initialize() {
        dataModel = DataModel.getInstance();

        // Load existing data into text fields
        if (dataModel.getTournamentName() != null) {
            tournamentNameTextField.setText(dataModel.getTournamentName());
        }
        if (dataModel.getCreatorId() != null) {
            creatorIdTextField.setText(dataModel.getCreatorId());
        }
        if (dataModel.getTeamCount() > 0) {
            teamCountTextField.setText(String.valueOf(dataModel.getTeamCount()));
        }
    }

    @FXML
    private void switchToPlayerAssignment(ActionEvent event) {
        // Validate inputs
        String teamCountText = teamCountTextField.getText();
        if (teamCountText == null || teamCountText.isEmpty()) {
            showAlert("Invalid Input", "Number of Teams is required.");
            return;
        }

        int teamCount;
        try {
            teamCount = Integer.parseInt(teamCountText);
            if (teamCount <= 0) {
                showAlert("Invalid Input", "Number of Teams must be greater than zero.");
                return;
            }
        } catch (NumberFormatException e) {
            showAlert("Invalid Input", "Number of Teams must be a valid integer.");
            return;
        }

        // Save data to DataModel
        dataModel.setTournamentName(tournamentNameTextField.getText());
        dataModel.setCreatorId(creatorIdTextField.getText());
        dataModel.setTeamCount(teamCount);

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/PlayerAssignment.fxml"));
            Parent playerAssignmentUIParent = loader.load();

            // Get the controller of the next scene
            PlayerAssignmentController controller = loader.getController();
            // No need to pass teamCount; it will be retrieved from DataModel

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
}
