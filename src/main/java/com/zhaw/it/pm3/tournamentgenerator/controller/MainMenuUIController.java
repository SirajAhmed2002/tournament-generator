package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.io.IOException;

public class MainMenuUIController extends BaseMainController {

    @FXML
    private Button exitButton;

    @FXML
    private Button loadTournamentButton;

    @FXML
    private Button startTournamentButton;

    @FXML
    private Label welcomeAccountLabel;

    @FXML
    public void initialize() {
        Timeline timeline = new Timeline(new KeyFrame(Duration.seconds(0.1), event -> {
            if (SignInController.currentAdminName != null) {
                welcomeAccountLabel.setText("Welcome " + SignInController.currentAdminName + "!");
                welcomeAccountLabel.setVisible(true);

                boolean isExistingAccount = SignInController.isLoginSuccessful;
                boolean isNewAccount = NewAccountController.isNewAccountLoginSuccesful;

                loadTournamentButton.setDisable(!isExistingAccount);
                startTournamentButton.setDisable(!(isExistingAccount || isNewAccount));
            }
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    public void openTournamentConfig(ActionEvent event) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/createNewTournamentUI.fxml"));

        try {
            Pane pageRoot = loader.load();
            openNextPage(loader, event, pageRoot);

            CreateNewTournamentUIController createNewTournamentUIController = loader.getController();
            createNewTournamentUIController.setAdmin(SignInController.currentAdmin);
            createNewTournamentUIController.setAdminLabel(SignInController.currentAdminName);

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public void changeLoadTournamentButton(boolean enable) {
        loadTournamentButton.setDisable(enable);
    }

    public void changeStartTournamentButton(boolean enable) {
        startTournamentButton.setDisable(enable);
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

            pageRoot.setPrefHeight(controller.getPaneHeight());
            pageRoot.setPrefWidth(controller.getPaneWidth());

            //Done manually here, to pass stage reference to controller
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            controller.setStage(stage);
            controller.setAdmin(SignInController.currentAdmin);
            stage.getScene().setRoot(pageRoot);
            controller.init(null);
            stage.show();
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
            loadTournamentController.setAdmin(SignInController.currentAdmin);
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
            stage.setMinWidth(664);
            stage.setMinHeight(400);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            throw new RuntimeException("Fehler beim Laden der FXML-Datei: " + e.getMessage(), e);
        }
    }
}
