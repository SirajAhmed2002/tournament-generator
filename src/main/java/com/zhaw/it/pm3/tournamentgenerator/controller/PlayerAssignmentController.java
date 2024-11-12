package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
// Additional necessary imports
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import java.io.IOException;
import java.util.Optional;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.persons.Group;

public class PlayerAssignmentController extends BaseMainController {

    @FXML
    private TableView<Player> availablePlayersTableView;
    @FXML
    private TableColumn<Player, String> playerNameColumn;

    @FXML
    private TableView<Group> groupsTableView;
    @FXML
    private TableColumn<Group, String> groupNameColumn;

    @FXML
    private TableView<Player> groupPlayersTableView;
    @FXML
    private TableColumn<Player, String> groupPlayerNameColumn;

    private ObservableList<Player> availablePlayers;
    private ObservableList<Group> groups;

    private int groupCount = -1; // Default to invalid value

    public void setGroupCount(int groupCount) {
        this.groupCount = groupCount;
        initializeGroups();
    }

    public void initialize() {
        // Initialize available players
        availablePlayers = FXCollections.observableArrayList();
        availablePlayersTableView.setItems(availablePlayers);
        playerNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));

        // Set up selection listener for groups
        groupsTableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                groupPlayersTableView.setItems(newSelection.getPlayers());
            } else {
                groupPlayersTableView.setItems(null);
            }
        });

        groupPlayerNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
    }

    private void initializeGroups() {
        if (groupCount > 0) {
            // Initialize groups
            groups = FXCollections.observableArrayList(generateGroups());
            groupsTableView.setItems(groups);
            groupNameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        } else {
            // Handle error: groupCount not set properly
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText("Invalid Group Count");
            alert.setContentText("Group count must be greater than zero.");
            alert.showAndWait();
        }
    }

    private ObservableList<Group> generateGroups() {
        // Logic to generate groups
        ObservableList<Group> generatedGroups = FXCollections.observableArrayList();
        for (int i = 1; i <= groupCount; i++) {
            generatedGroups.add(new Group("Group " + i));
        }
        return generatedGroups;
    }

    @FXML
    private void addPlayerToGroup(ActionEvent event) {
        Player selectedPlayer = availablePlayersTableView.getSelectionModel().getSelectedItem();
        Group selectedGroup = groupsTableView.getSelectionModel().getSelectedItem();

        if (selectedPlayer != null && selectedGroup != null) {
            selectedGroup.getPlayers().add(selectedPlayer);
            availablePlayers.remove(selectedPlayer);
        }
    }

    @FXML
    private void removePlayerFromGroup(ActionEvent event) {
        Player selectedPlayer = groupPlayersTableView.getSelectionModel().getSelectedItem();
        Group selectedGroup = groupsTableView.getSelectionModel().getSelectedItem();

        if (selectedPlayer != null && selectedGroup != null) {
            selectedGroup.getPlayers().remove(selectedPlayer);
            availablePlayers.add(selectedPlayer);
        }
    }

    @FXML
    private void addNewPlayer(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/AddPlayer.fxml"));
            Parent addPlayerUIParent = loader.load();

            AddPlayerController addPlayerController = loader.getController();
            addPlayerController.setPlayerAssignmentController(this);

            Stage stage = new Stage();
            stage.setScene(new Scene(addPlayerUIParent));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void editPlayer(ActionEvent event) {
        Player selectedPlayer = availablePlayersTableView.getSelectionModel().getSelectedItem();

        if (selectedPlayer != null) {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/com/zhaw/it/pm3/tournamentgenerator/view/EditPlayer.fxml"));
                Parent editPlayerUIParent = loader.load();

                EditPlayerController editPlayerController = loader.getController();
                editPlayerController.setPlayer(selectedPlayer);

                Stage stage = new Stage();
                stage.setScene(new Scene(editPlayerUIParent));
                stage.showAndWait();

                // Refresh the table view
                availablePlayersTableView.refresh();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } else {
            // Display an alert if no player is selected
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Player Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select a player to edit.");
            alert.showAndWait();
        }
    }

    @FXML
    private void deletePlayer(ActionEvent event) {
        Player selectedPlayer = availablePlayersTableView.getSelectionModel().getSelectedItem();

        if (selectedPlayer != null) {
            // Confirmation dialog
            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
            alert.setTitle("Delete Player");
            alert.setHeaderText("Are you sure you want to delete this player?");
            alert.setContentText("Player: " + selectedPlayer.getName());

            Optional<ButtonType> result = alert.showAndWait();
            if (result.isPresent() && result.get() == ButtonType.OK) {
                availablePlayers.remove(selectedPlayer);
            }
        } else {
            // Display an alert if no player is selected
            Alert alert = new Alert(Alert.AlertType.WARNING);
            alert.setTitle("No Player Selected");
            alert.setHeaderText(null);
            alert.setContentText("Please select a player to delete.");
            alert.showAndWait();
        }
    }

    public void addAvailablePlayer(Player player) {
        availablePlayers.add(player);
    }

    @FXML
    private void backToCreateTournament(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/createNewTournamentUI.fxml"));

        try {
            Pane pageRoot = loader.load();
            openNextPage(loader, event, pageRoot);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}



