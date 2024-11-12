package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.layout.Pane;

import java.io.IOException;

public class CreateNewTournamentUIController extends BaseMainController {
    
    public ComboBox tournamentTypeComboBox;
    public TextField teamCountTextField;
    @FXML
    private ComboBox gameComboBox;

    public TextField tournamentNameTextField;
    public TextField creatorIdTextField;


    Tournament tournament = new Tournament();

    public void saveInputs(){
        tournament.config.setCreatorId(creatorIdTextField.getText());
        tournament.config.setTournamentName(tournamentNameTextField.getText());
        //Todo möglicher Type Mismatch. Hier sollte noch ein TournamentMode erstellt werden
        tournament.config.setTournamentMode((TournamentMode) tournamentTypeComboBox.getValue());
        tournament.config.setGame((Game) gameComboBox.getValue());
    }

    @FXML
    public void switchToAddPlayers(ActionEvent actionEvent){
        saveInputs();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/PlayerAssignment.fxml"));
        try {
            Pane root = (Pane) loader.load();
            PlayerAssignmentController controller = loader.getController();
            controller.setTournament(tournament);

            openNextPage(loader, actionEvent, root);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    @FXML
    public void switchToTreeUI(ActionEvent actionEvent){
        saveInputs();
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/tournamentTreeUI.fxml"));
        try {
            Pane root = (Pane) loader.load();
            TreeUIController controller = loader.getController();
            controller.setTournament(tournament);

            openNextPage(loader, actionEvent, root);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void setTournament(Tournament tournament){
        this.tournament = tournament;
    }
}