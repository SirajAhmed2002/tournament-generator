package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainMenuUIController extends BaseMainController {

    @FXML
    private Button exitButton;

    public void openTournamentConfig(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/createNewTournamentUI.fxml"));

        try {
            Pane pageRoot = loader.load();
            openNextPage(loader, event, pageRoot);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void exit(ActionEvent event) {
        Stage stage = (Stage) exitButton.getScene().getWindow();
        stage.close();
    }

    @FXML
    public void showTree(ActionEvent actionEvent) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/treeUI.fxml"));

        try {
            Pane pageRoot = loader.load();
            TreeUIController controller = loader.getController();
            //Todo pass tournament correctly
            controller.init(null);
            pageRoot.setPrefHeight(controller.getPaneHeight());
            pageRoot.setPrefWidth(controller.getPaneWidth());
            openNextPage(loader, actionEvent, pageRoot);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}