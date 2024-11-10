package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.scene.control.TableView;

import java.io.IOException;

public class PlayerAssignmentController extends BaseMainController{

    private Team team;

    private Player player;

    private final ObservableList<Team> teamList = FXCollections.observableArrayList();

    private final ObservableList<Player> playersList = FXCollections.observableArrayList();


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
        allTeamsTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            team = newValue;
            if(team!=null){
                playersList.setAll(team.getTeamMember());
            } else{
                playersList.clear();
            }
        });
        teamPlayersTableView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> player = newValue);

        teamNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        teamCapacityColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getTeamCapacity()));
        teamPlayerNameColumn.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getName()));
        teamPlayerAgeColumn.setCellValueFactory(cellData -> new SimpleIntegerProperty(cellData.getValue().getAge()).asObject());

        allTeamsTableView.setItems(teamList);
        teamPlayersTableView.setItems(playersList);
    }

    @FXML
    private void addPlayerToTeamButtonAction(){
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/path/to/AddPlayer.fxml"));
            Pane addPlayerPane = loader.load();

            Stage stage = new Stage();
            stage.setScene(new Scene(addPlayerPane));
            stage.setTitle("Add Player");
            stage.show();
        } catch(IOException e){
            e.printStackTrace();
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
    private void editSelectedPlayer(){
        if(player!=null){
            try{
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/path/to/AddPlayer.fxml"));
                Pane editPlayerPane = loader.load();

                AddPlayerController controller = loader.getController();
                controller.setPlayer(player);

                Stage stage = new Stage();
                stage.setScene(new Scene(editPlayerPane));
                stage.setTitle("Edit Player");
                stage.show();
            } catch(IOException e){
                e.printStackTrace();
            }
        }
    }
}
