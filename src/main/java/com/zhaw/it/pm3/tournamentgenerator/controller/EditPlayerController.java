package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import com.zhaw.it.pm3.tournamentgenerator.persons.Player;

import java.io.IOException;

public class EditPlayerController extends BaseMainController {

    @FXML
    private TextField playerName;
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
        if (name == null || name.isEmpty()) {
            errorLabel.setText("Player name cannot be empty");
            errorLabel.setVisible(true);
        } else {
            player.setName(name);
            Stage stage = (Stage) saveButton.getScene().getWindow();
            stage.close();
        }
    }

    @FXML
    private void backToCreateTournament(ActionEvent event) {
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
    }
}
