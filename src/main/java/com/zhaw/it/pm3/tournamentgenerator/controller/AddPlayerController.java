package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class AddPlayerController{

    @FXML
    private TextField playerName;

    @FXML
    private Label errorLabel;


    private PlayerAssignmentController playerAssignmentController;

    public void setPlayerAssignmentController(PlayerAssignmentController playerAssignmentController) {
        this.playerAssignmentController = playerAssignmentController;
    }

    public void setPlayer(Player player) {
        playerName.setText(player.getName());
    }

    @FXML
    private void initialize(){
        errorLabel.setVisible(false);
    }

    @FXML
    private void addPlayerToTeam() {
        String name = playerName.getText();
        if(name.isEmpty()){
            errorLabel.setText("Please enter a name");
            errorLabel.setVisible(true);
            return;
        }
        if(!name.matches("[a-zA-Z\\s]+")){
            errorLabel.setText("Please enter a valid name");
            errorLabel.setVisible(true);
            return;
        }

        Player newPlayer = new Player(name);
        Team team = playerAssignmentController.getTeam();
        if (team != null) {
            team.addPlayer(newPlayer);
        }

        Stage stage = (Stage) playerName.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void exitPlayerEditor() {
        Stage stage = (Stage) playerName.getScene().getWindow();
        stage.close();
    }

    public void exit(ActionEvent actionEvent) {
    }
}
