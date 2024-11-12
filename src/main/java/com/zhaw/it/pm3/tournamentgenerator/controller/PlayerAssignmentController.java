package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;


import java.io.IOException;

public class PlayerAssignmentController extends BaseMainController{

    private Team team;

    private Player player;

    private final ObservableList<Team> teamList = FXCollections.observableArrayList();

    private final ObservableList<Player> playersList = FXCollections.observableArrayList();

    private Tournament tournament;


    @FXML
    private TableView<Team> allTeamsTableView;

    @FXML
    private TableColumn<Team, String> teamNameColumn;

    @FXML
    private TableColumn<Team, String> teamCapacityColumn;


    @FXML
    private TableView<Player> teamPlayersTableView;

    @FXML
    private TableColumn<Player, String> teamPlayerNameColumn;


    @FXML
    private TableColumn<Player, Integer> teamPlayerAgeColumn;


    @FXML
    private void initialize(){
//        teamList.setAll(tournament.config.getTeams());
        allTeamsTableView.setItems(teamList);

        allTeamsTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            team = newValue;
            if(team!=null){
                playersList.setAll(team.getTeamMembers());
            } else{
                playersList.clear();
            }
        });
        teamPlayersTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> player = newValue);

        teamNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        teamCapacityColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTeamCapacity()));
        teamPlayerNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        teamPlayerAgeColumn.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getAge()).asObject());

        teamPlayersTableView.setItems(playersList);
    }

    @FXML
    private void addPlayerToTeamButtonAction(ActionEvent actionEvent){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/AddPlayer.fxml"));
        try {
            Pane root = (Pane) loader.load();
            openNextPage(loader, actionEvent, root);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void removeSelectedPlayer(){
        if(player!=null && team!=null){
            team.removePlayer(player);
            playersList.remove(player);
        }
    }

    @FXML
    private void editSelectedPlayer(ActionEvent actionEvent){
        if(player!=null){
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/AddPlayer.fxml"));
            try {
                Pane root = (Pane) loader.load();
                AddPlayerController controller = loader.getController();
                controller.setPlayer(player);

                openNextPage(loader, actionEvent, root);
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }

    @FXML
    private void backToCreateTournament(ActionEvent actionEvent){
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/createNewTournamentUI.fxml"));
        try {
            Pane root = (Pane) loader.load();
            CreateNewTournamentUIController controller = loader.getController();
            controller.setTournament(tournament);

            openNextPage(loader, actionEvent, root);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public Team getTeam(){
        return team;
    }

    public void setTournament(Tournament tournament){
        this.tournament = tournament;
    }
}
