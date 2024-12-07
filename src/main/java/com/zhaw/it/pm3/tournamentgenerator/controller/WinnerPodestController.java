package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.persons.RankedTeam;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.services.ScoreKeeper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Pane;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import static com.zhaw.it.pm3.tournamentgenerator.controller.BaseMainController.openNextPage;

public class WinnerPodestController {

    @FXML
    private TableColumn<RankedTeam, Object> columnRank;

    @FXML
    private TableColumn<RankedTeam, Integer> columnScore;

    @FXML
    private TableColumn<RankedTeam, String> columnTeam;

    @FXML
    private Button returnButton;

    @FXML
    private TableView<RankedTeam> tableViewRanking;

    @FXML
    private Text textFirstPlace;

    @FXML
    private Text textSecondPlace;

    @FXML
    private Text textThirdPlace;


    private final ObservableList<RankedTeam> allData = FXCollections.observableArrayList();
    private HashMap<Team, Integer> top3Teams = new HashMap<>();

    @FXML
    public void initialize() {
        /*
        Team team1 = new Team("Team A");
        team1.setPoints(4);
        Team team2 = new Team("Team B");
        team2.setPoints(3);
        Team team3 = new Team("Team C");
        team3.setPoints(2);
        Team team4 = new Team("Team D");
        team4.setPoints(1);
        Team team5 = new Team("Team E");
        team5.setPoints(0);
        Team team6 = new Team("Team F");
        team6.setPoints(0);

        ScoreKeeper.allTeams.add(team1);
        ScoreKeeper.allTeams.add(team2);
        ScoreKeeper.allTeams.add(team3);
        ScoreKeeper.allTeams.add(team4);
        ScoreKeeper.allTeams.add(team5);
        ScoreKeeper.allTeams.add(team6);
        */

        if (!ScoreKeeper.allTeams.isEmpty()) {
            ScoreKeeper.sortAndRank();

            columnRank.setCellValueFactory(new PropertyValueFactory<RankedTeam, Object>("rank"));
            columnTeam.setCellValueFactory(new PropertyValueFactory<>("teamName"));
            columnScore.setCellValueFactory(new PropertyValueFactory<>("points"));

            convertRankingToObservableList();
            tableViewRanking.setItems(allData);
            tableViewRanking.getSortOrder().add(columnRank);

            top3Teams.clear();
            top3Teams = ScoreKeeper.getTop3Teams();
            int countFirstPlace = 0;
            int countSecondPlace = 0;
            int countThirdPlace = 0;
            StringBuilder firstPlace = new StringBuilder();
            StringBuilder secondPlace = new StringBuilder();
            StringBuilder thirdPlace = new StringBuilder();

            for (Map.Entry<Team, Integer> entry : top3Teams.entrySet()) {
                if (entry.getValue() == 1) {
                    firstPlace.append(entry.getKey().getName()).append("\n");
                    countFirstPlace++;
                } else if (entry.getValue() == 2) {
                    secondPlace.append(entry.getKey().getName()).append("\n");
                    countSecondPlace++;
                } else if (entry.getValue() == 3) {
                    thirdPlace.append(entry.getKey().getName()).append("\n");
                    countThirdPlace++;
                }
            }

            if (countFirstPlace > 1) {
                for (int count = 0; count < countFirstPlace; count++) {
                    textFirstPlace.setY(textFirstPlace.getY() - 10);
                }
            }

            if (countSecondPlace > 1) {
                for (int count = 0; count < countSecondPlace; count++) {
                    textSecondPlace.setY(textSecondPlace.getY() - 10);
                }
            }

            if (countThirdPlace > 1) {
                for (int count = 0; count < countThirdPlace; count++) {
                    textThirdPlace.setY(textThirdPlace.getY() - 10);
                }
            }

            textFirstPlace.setText(firstPlace.toString());
            textFirstPlace.setTextAlignment(TextAlignment.CENTER);
            textSecondPlace.setText(secondPlace.toString());
            textSecondPlace.setTextAlignment(TextAlignment.CENTER);
            textThirdPlace.setText(thirdPlace.toString());
            textThirdPlace.setTextAlignment(TextAlignment.CENTER);
        }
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
}
