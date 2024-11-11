package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class AddPlayerController extends BaseMainController {

    @FXML
    private TextField playerName;

    @FXML
    private Label errorLabel;


    private PlayerAssignmentController playerAssignmentController;

    List<Player> playersList = new ArrayList<>();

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
//        Team team = playerAssignmentController.getTeam();
//        if (team != null) {
//            team.addPlayer(newPlayer);
//        }

        if(playersList != null) {
            playersList.add(newPlayer);
        }

        Stage stage = (Stage) playerName.getScene().getWindow();
        stage.close();
    }

    @FXML
    private void exitPlayerEditor(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/zhaw/it/pm3/tournamentgenerator/createNewTournamentUI.fxml"));

        try {
            Pane pageRoot = loader.load();
            openNextPage(loader, event, pageRoot);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
