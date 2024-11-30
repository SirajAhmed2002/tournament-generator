package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.services.RankedTeam;
import com.zhaw.it.pm3.tournamentgenerator.services.ScoreKeeper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;

import java.io.IOException;
import java.util.Map;

import static com.zhaw.it.pm3.tournamentgenerator.controller.BaseMainController.openNextPage;

public class WinnerPodestController {

    @FXML
    private Label labelFirstPlace;

    @FXML
    private Label labelSecondPlace;

    @FXML
    private Label labelThirdPlace;

    @FXML
    private TableView<RankedTeam> tableViewRanking;

    @FXML
    private TableColumn<RankedTeam, Integer> columnRank;

    @FXML
    private TableColumn<RankedTeam, String> columnTeam;

    @FXML
    private TableColumn<RankedTeam, Integer> columnScore;

    @FXML
    private Button returnButton;

    private ObservableList<RankedTeam> allData = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        Team team1 = new Team("Team A");
        team1.setPoints(4);
        Team team2 = new Team("Team B");
        team2.setPoints(4);
        Team team3 = new Team("Team C");
        team3.setPoints(3);
        Team team4 = new Team("Team D");
        team4.setPoints(1);

        ScoreKeeper.allTeams.add(team1);
        ScoreKeeper.allTeams.add(team2);
        ScoreKeeper.allTeams.add(team3);
        ScoreKeeper.allTeams.add(team4);

        ScoreKeeper.sortAndRank();

        columnRank.setCellValueFactory(new PropertyValueFactory<>("rank"));
        columnTeam.setCellValueFactory(new PropertyValueFactory<>("teamName"));
        columnScore.setCellValueFactory(new PropertyValueFactory<>("points"));

        convertRankingToObservableList();
        tableViewRanking.setItems(allData);
        tableViewRanking.getSortOrder().add(columnRank);
        //labelFirstPlace.setText(ScoreKeeper.getTop3Teams().get(1).getName());
        //labelSecondPlace.setText(ScoreKeeper.getTop3Teams().get(2).getName());
        //labelThirdPlace.setText(ScoreKeeper.getTop3Teams().get(3).getName());
    }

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

    private void convertRankingToObservableList() {
        for (Map.Entry<Team, Integer> entry : ScoreKeeper.ranking.entrySet()) {
            int rank = entry.getValue();
            Team team = entry.getKey();
            allData.add(new RankedTeam(rank, team.getName(), team.getPoints()));
        }
    }

    public static void main(String[] args) {
        Team team1 = new Team("Team A");
        team1.setPoints(4);
        Team team2 = new Team("Team B");
        team2.setPoints(4);
        Team team3 = new Team("Team C");
        team3.setPoints(3);
        Team team4 = new Team("Team D");
        team4.setPoints(1);

        ScoreKeeper.allTeams.add(team1);
        ScoreKeeper.allTeams.add(team2);
        ScoreKeeper.allTeams.add(team3);
        ScoreKeeper.allTeams.add(team4);

        ScoreKeeper.sortAndRank();

        for (Team team : ScoreKeeper.allTeams) {
            System.out.println(ScoreKeeper.ranking.get(team) + ". " + team.getName() + " (" + team.getPoints() + " Punkte)");
        }

    }
}
