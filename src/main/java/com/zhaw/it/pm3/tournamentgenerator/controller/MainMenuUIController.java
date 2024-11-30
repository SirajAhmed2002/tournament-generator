package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class MainMenuUIController extends BaseMainController {

    @FXML
    private Button exitButton;

    @FXML
    private Button loadTournamentButton;

    @FXML
    private Button loginButton;

    @FXML
    private Button signInButton;

    @FXML
    private Button startTournamentButton;

    @FXML
    private Button treeUIButton;

    @FXML
    private Button winnersButton;

    public void openTournamentConfig(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/createNewTournamentUI.fxml"));

        try {
            Pane pageRoot = loader.load();
            openNextPage(loader, event, pageRoot);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void enableLoadTournamentButton() {
        loadTournamentButton.setDisable(false);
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
            // Todo pass tournament correctly
            controller.init(null);
            pageRoot.setPrefHeight(controller.getPaneHeight());
            pageRoot.setPrefWidth(controller.getPaneWidth());
            openNextPage(loader, actionEvent, pageRoot);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    private void openSignInUI(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/SignInUI.fxml"));
            Parent signInUIParent = loader.load();

            SignInController signInController = loader.getController();
            signInController.setSignInController(this);

            Stage stage = new Stage();
            stage.setScene(new Scene(signInUIParent));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void openLoginUI(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/LoginUI.fxml"));
            Parent loginUIParent = loader.load();

            LoginController loginController = loader.getController();
            loginController.setLoginController(this);

            Stage stage = new Stage();
            stage.setScene(new Scene(loginUIParent));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    void openLoadTournamentPage(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/loadTournamentUI.fxml"));
        try {
            Pane pageRoot = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(pageRoot);
            stage.setMinWidth(1000);
            stage.setMinHeight(402);
            stage.show();

            LoadTournamentController loadTournamentController = loader.getController();
            loadTournamentController.setLabelAdminID(SignInController.currentAdminName);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    void openWinnerPodestUI(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/finalWinnerPodestUI.fxml"));
        try {
            Pane pageRoot = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.getScene().setRoot(pageRoot);
            stage.setMinWidth(650);
            stage.setMinHeight(400);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
