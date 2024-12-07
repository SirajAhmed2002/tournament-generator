package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.SingleElimination;
import com.zhaw.it.pm3.tournamentgenerator.domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.*;

public class TreeUIController extends BaseMainController {

    @FXML
    public ToolBar toolBar;
    @FXML
    public AnchorPane anchorPane;

    @FXML
    private Pane tournamentPane = new Pane();

    @FXML
    public Button generateNewTreeButton;
    @FXML
    public Button startTournamentButton;
    @FXML
    public HBox buttonContainer;

    private double paneWidth = tournamentPane.getPrefWidth();
    private double paneHeight = tournamentPane.getPrefHeight();

    private final double BOXWIDTH = 120;
    private final double BOXHEIGHT = 60;
    private final double TOOLBARHEIGHT = 60;

    private ObservableList<Team> observableListTeams;
    private final HashMap<Team, Boolean> teamStatus = new HashMap<>();
    private ObservableList<Team> observableAllTeams;
    private Map<ComboBox<Team>, Team> comboBoxTeamMap = new HashMap<>();
    private Set<Team> selectedTeams = new HashSet<>();
    private Match finalMatch;
    private Match thirdPlaceMatch;
    private Tournament tournament;
    private Stage stage;

    public void init(Tournament tournament) {
        this.tournament = createMockTournament4();

        if (this.tournament == null) {
            updateErrorMessage("Tournament data is missing.");
            return;
        }
        Team unassigned = new Team("Nicht zugewiesen");
        ArrayList<Team> unassignedTeams = new ArrayList<>();
        unassignedTeams.add(unassigned);

        this.tournament.getConfig().getTeams().forEach(team -> teamStatus.put(team, true));

        this.observableAllTeams = FXCollections.observableArrayList(this.tournament.getConfig().getTeams());
        this.observableAllTeams.add(unassigned);

        initComponents();
        drawTournamentTree();
    }

    public void updateTeams() {
        int i = 0; // Placeholder for future updates
    }

    public void initComponents() {
        int numberOfRounds = this.tournament.getTournamentTree().getNumberOfRounds();

        this.paneHeight = numberOfRounds * 200;
        this.paneWidth = numberOfRounds * 266;

        stage.setMaxWidth(paneWidth);
        stage.setMaxHeight(paneHeight + TOOLBARHEIGHT);
        stage.setHeight(paneHeight + TOOLBARHEIGHT);
        stage.setWidth(paneWidth);

        tournamentPane.setPrefWidth(paneWidth);
        tournamentPane.setPrefHeight(paneHeight);
        tournamentPane.setLayoutY(TOOLBARHEIGHT);

        toolBar.setPrefHeight(TOOLBARHEIGHT);
        toolBar.setLayoutY(0);
        toolBar.prefWidthProperty().bind(tournamentPane.prefWidthProperty());
    }

    public void drawTournamentTree() {
        tournamentPane.getChildren().clear(); // Clear previous contents
        ArrayList<ArrayList<Match>> rounds = this.tournament.getTournamentTree().getMatches();

        Map<Match, double[]> matchPositions = new HashMap<>();

        double centerX = paneWidth / 2;
        double centerY = paneHeight / 2;

        int totalRounds = rounds.size();
        double xSpacing = paneWidth / (2 * rounds.size() - 1);

        for (int roundIndex = 0; roundIndex < totalRounds; roundIndex++) {
            List<Match> matches = rounds.get(roundIndex);
            int matchesInRound = matches.size();
            double xDifferencePerRound = xSpacing * ((totalRounds - 1) - roundIndex);

            double xLeft = centerX - xDifferencePerRound - BOXWIDTH / 2;
            double xRight = centerX + xDifferencePerRound - BOXWIDTH / 2;
            double ySpacing = paneHeight / ((double) matchesInRound / 2);

            if (roundIndex == totalRounds - 1) {
                double x = centerX - BOXWIDTH / 2;
                double y = centerY - BOXHEIGHT / 2;
                Match finalMatch = matches.get(0);
                drawMatch(finalMatch, x, y);
                matchPositions.put(finalMatch, new double[]{x, y});
                this.finalMatch = finalMatch;
                continue;
            }

            for (int matchIndex = 0; matchIndex < matchesInRound / 2; matchIndex++) {
                Match match = matches.get(matchIndex);
                double y = (-ySpacing / 2) + ySpacing * (matchIndex + 1);
                double x = xLeft;

                drawMatch(match, x, y);
                matchPositions.put(match, new double[]{x, y});
            }

            for (int matchIndex = matchesInRound / 2; matchIndex < matchesInRound; matchIndex++) {
                Match match = matches.get(matchIndex);
                double y = (-ySpacing / 2) + ySpacing * ((matchIndex - matchesInRound / 2) + 1);
                double x = xRight;

                drawMatch(match, x, y);
                matchPositions.put(match, new double[]{x, y});
            }
        }

        for (ArrayList<Match> round : rounds) {
            for (Match match : round) {
                Match nextMatch = match.getNextMatch();
                if (nextMatch != null) {
                    double[] startPos = matchPositions.get(match);
                    double[] endPos = matchPositions.get(nextMatch);

                    if (startPos != null && endPos != null) {
                        double startX = startPos[0] + BOXWIDTH;
                        double startY = startPos[1] + BOXHEIGHT / 2;
                        double endX = endPos[0];
                        double endY = endPos[1] + BOXHEIGHT / 2;

                        drawLine(startX, startY, endX, endY);
                    }
                }
            }
        }
    }

    @FXML
    public void generateNewTree(ActionEvent actionEvent) {
        tournament.generateTree();
        this.tournament.getConfig().getTeams().forEach(team -> teamStatus.put(team, true));
        drawTournamentTree();
    }

    @FXML
    public void openPlayTournament(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/scoreTreeUI.fxml"));
            Pane pageRoot = loader.load();
            ScoreTreeUIController controller = loader.getController();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            controller.setStage(stage);
            controller.setTournament(tournament);
            controller.init(tournament);

            stage.getScene().setRoot(pageRoot);
            stage.setMinWidth(1000);
            stage.setMinHeight(402);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load the FXML file.", e);
        }
    }

    public double getPaneWidth() {
        return this.paneWidth;
    }

    public double getPaneHeight() {
        return this.paneHeight;
    }

    public Match getFinalMatch() {
        return finalMatch;
    }

    public Match getThirdPlaceMatch() {
        return thirdPlaceMatch;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }
}
