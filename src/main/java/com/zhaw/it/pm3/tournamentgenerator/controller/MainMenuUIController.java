package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainMenuUIController extends BaseMainController {

    public void openTournamentConfig(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/createNewTournamentUI.fxml"));

        try {
            Pane pageRoot = loader.load();
            openNextPage(loader, event, pageRoot);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void exit(ActionEvent event) {
        // Optional: Close the application
        Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
        stage.close();
    }
}