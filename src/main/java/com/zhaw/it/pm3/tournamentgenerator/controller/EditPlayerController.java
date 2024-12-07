package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditPlayerController extends BaseMainController {

    @FXML
    private TextField playerName;
    @FXML
    private TextField playerEmail;
    @FXML
    private Label errorLabel;
    @FXML
    private Button saveButton;

    private Player player;

    public void setPlayer(Player player) {
        this.player = player;
        playerName.setText(player.getName());
    }


    @FXML
    private void savePlayer() {
        String name = playerName.getText();
        String email = playerEmail.getText();
        if (name == null || name.isEmpty()) {
            errorLabel.setText("Player name cannot be empty");
            errorLabel.setVisible(true);
        } else if (email.isEmpty() || email == null) {
            player.setName(name);
            Stage stage = (Stage) saveButton.getScene().getWindow();
            stage.close();
        } else if (!playerEmail.getText().matches("[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}")) {
            errorLabel.setText("Please enter a valid email address");
            errorLabel.setVisible(true);
        } else {
            player.setName(name);
            player.setEmail(email);
            Stage stage = (Stage) saveButton.getScene().getWindow();
            stage.close();
        }
    }

    @FXML
    private void backToCreateTournament(ActionEvent event) {
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
    }
}
