package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.domain.Tournament;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;

import java.io.IOException;

import static com.zhaw.it.pm3.tournamentgenerator.controller.BaseMainController.openNextPage;

public class WinnerPodestController {

    @FXML
    private Label labelFirstPlace;

    @FXML
    private Label labelSecondPlace;

    @FXML
    private Label labelThirdPlace;

    @FXML
    private Button returnButton;

    public String firstPlaceTeamName;
    public String secondPlaceTeamName;
    public String thirdPlaceTeamName;

    @FXML
    public void returnToMainMenu(ActionEvent actionEvent) {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/menuUI.fxml"));

        try {
            Pane pageRoot = loader.load();
            openNextPage(loader, actionEvent, pageRoot);

            if (SignInController.isLoginSuccessful) {
                MainMenuUIController mainMenuUIController = loader.getController();
                mainMenuUIController.enableLoadTournamentButton();
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void getFirstSecondThirdPlaceWinners(Tournament tournament){
        TreeUIController treeUIController = new TreeUIController();
        Match finalMatch = treeUIController.getFinalMatch();
        Match thirdPlaceMatch = treeUIController.getThirdPlaceMatch();

        firstPlaceTeamName = finalMatch.getWinner().getName();
        secondPlaceTeamName = finalMatch.getLoser().getName();
        thirdPlaceTeamName = thirdPlaceMatch.getWinner().getName();
    }

    public void showWinners(){
        labelFirstPlace.setText(firstPlaceTeamName);
        labelSecondPlace.setText(secondPlaceTeamName);
        labelThirdPlace.setText(thirdPlaceTeamName);
    }
}
