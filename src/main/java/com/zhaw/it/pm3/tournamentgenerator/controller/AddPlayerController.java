package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class AddPlayerController extends BaseMainController {

    @FXML
    private TextField playerName;
    @FXML
    private TextField playerEmail;
    @FXML
    private Label errorLabel;
    @FXML
    private Button addPlayerButton;

    private PlayerAssignmentController playerAssignmentController;

    public void setPlayerAssignmentController(PlayerAssignmentController controller) {
        this.playerAssignmentController = controller;
    }

    @FXML
    private void addPlayerToList() {
        String name = playerName.getText();
        String email = playerEmail.getText();
        if (name == null || name.isEmpty()) {
            errorLabel.setText("Player name cannot be empty");
            errorLabel.setVisible(true);
        } else if (!name.matches("[a-zA-Z\\s]+")) {
            errorLabel.setText("Please enter a valid name");
            errorLabel.setVisible(true);
        } else if (email.isEmpty() || email == null) {
            Player newPlayer = new Player(name);
            playerAssignmentController.addAvailablePlayer(newPlayer);

            addPlayerButton.getScene().getWindow().hide();
        } else if (!email.matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
            errorLabel.setText("Please enter a valid email address");
            errorLabel.setVisible(true);
        } else {
            Player newPlayer = new Player(name, email);
            playerAssignmentController.addAvailablePlayer(newPlayer);

            addPlayerButton.getScene().getWindow().hide();
        }
    }

    @FXML
    private void exitPlayerEditor(ActionEvent event) {
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
    }
}
