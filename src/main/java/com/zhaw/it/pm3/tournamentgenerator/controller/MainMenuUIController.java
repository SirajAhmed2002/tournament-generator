package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.stage.Stage;

public class MainMenuUIController extends BaseMainController {

    public void openTournamentConfig(ActionEvent event) {
        openNextPage("/com.zhaw.it.pm3.tournamentgenerator/createNewTournamentUI.fxml", event);
    }

    public void exit(ActionEvent event) {
        // Optional: Close the application
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}