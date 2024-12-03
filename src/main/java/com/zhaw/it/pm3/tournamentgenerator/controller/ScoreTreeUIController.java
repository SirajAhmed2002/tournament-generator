// ScoreTreeUIController.java
package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.SingleElimination;
import com.zhaw.it.pm3.tournamentgenerator.domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Line;
import javafx.stage.Stage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ScoreTreeUIController extends BaseMainController {

    @FXML
    public ToolBar toolBar;
    @FXML
    public AnchorPane anchorPane;
    @FXML
    public Button nextRoundButton;
    @FXML
    private Pane tournamentPane = new Pane();
    @FXML
    public Button generateNewTreeButton;
    @FXML
    public Button startTournamentButton;
    @FXML
    public HBox buttonContainer;
    @FXML
    private Label warningLabel;

    private double paneWidth = tournamentPane.getPrefWidth();
    private double paneHeight = tournamentPane.getPrefHeight();

    private final double BOXWIDTH = 100;
    private final double BOXHEIGHT = 50;
    private final double TOOLBARHEIGHT = 60;

    private ObservableList<Team> unassignedTeams;
    private Match finalMatch;
    private Tournament tournament;
    private Stage stage;

    private SingleElimination singleElimination = new SingleElimination();

    public void init(Tournament tournament) {
        this.tournament = createMockTournament4();

        if (this.tournament == null) {
            updateErrorMessage("Tournament data is missing.");
            return;
        }

        initComponents();
        drawTournamentTree();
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

    private void drawTournamentTree() {
        tournamentPane.getChildren().clear();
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
                        double startX, startY, endX, endY;

                        if (startPos[0] < centerX) {
                            startX = startPos[0] + BOXWIDTH;
                            startY = startPos[1] + BOXHEIGHT / 2;
                        } else if (startPos[0] > centerX) {
                            startX = startPos[0];
                            startY = startPos[1] + BOXHEIGHT / 2;
                        } else {
                            continue;
                        }

                        if (nextMatch.equals(finalMatch)) {
                            if (startPos[0] < centerX) {
                                endX = endPos[0];
                                endY = endPos[1] + BOXHEIGHT / 2;
                            } else {
                                endX = endPos[0] + BOXWIDTH;
                                endY = endPos[1] + BOXHEIGHT / 2;
                            }
                        } else {
                            if (endPos[0] < centerX) {
                                endX = endPos[0];
                                endY = endPos[1] + BOXHEIGHT / 2;
                            } else if (endPos[0] > centerX) {
                                endX = endPos[0] + BOXWIDTH;
                                endY = endPos[1] + BOXHEIGHT / 2;
                            } else {
                                endX = endPos[0];
                                endY = endPos[1] + BOXHEIGHT / 2;
                            }
                        }

                        drawLine(startX, startY, endX, endY);
                    }
                }
            }
        }
    }

    private void drawMatch(Match match, double x, double y) {
        VBox matchBox = new VBox();
        matchBox.setId("match-" + match.hashCode());
        matchBox.setLayoutX(x);
        matchBox.setLayoutY(y);
        matchBox.setPrefSize(BOXWIDTH, BOXHEIGHT);
        matchBox.setStyle("-fx-border-color: black; -fx-alignment: center;");

        Label team1Label = new Label(match.getTeam1() != null ? match.getTeam1().getName() : "TBD");
        team1Label.setId("team1-" + match.hashCode());
        team1Label.setWrapText(true);
        team1Label.setPrefWidth(BOXWIDTH - 20);

        Label team2Label = new Label(match.getTeam2() != null ? match.getTeam2().getName() : "TBD");
        team2Label.setId("team2-" + match.hashCode());
        team2Label.setWrapText(true);
        team2Label.setPrefWidth(BOXWIDTH - 20);

        HBox team1Box = new HBox(team1Label);
        team1Box.setSpacing(10);
        team1Box.setAlignment(Pos.CENTER);

        HBox team2Box = new HBox(team2Label);
        team2Box.setSpacing(10);
        team2Box.setAlignment(Pos.CENTER);

        if (!"TBD".equals(team1Label.getText())) {
            TextField team1Score = new TextField();
            team1Score.setId("score1-" + match.hashCode());
            team1Score.setPrefWidth(50);
            team1Box.getChildren().add(team1Score);
        }

        if (!"TBD".equals(team2Label.getText())) {
            TextField team2Score = new TextField();
            team2Score.setId("score2-" + match.hashCode());
            team2Score.setPrefWidth(50);
            team2Box.getChildren().add(team2Score);
        }

        matchBox.getChildren().addAll(team1Box, team2Box);
        tournamentPane.getChildren().add(matchBox);
    }

    private void drawLine(double startX, double startY, double endX, double endY) {
        Line line = new Line();
        line.setStartX(startX);
        line.setStartY(startY);
        line.setEndX(endX);
        line.setEndY(endY);
        tournamentPane.getChildren().add(line);
    }

    public double getPaneWidth() {
        return this.paneWidth;
    }

    public double getPaneHeight() {
        return this.paneHeight;
    }

    public Pane getTournamentPane() {
        return tournamentPane;
    }

    public void setStage(Stage stage) {
        this.stage = stage;
    }

    public void generateNewTree(ActionEvent actionEvent) {
        tournament.generateTree();
        drawTournamentTree();
    }

    public void openPlayTournament(ActionEvent actionEvent) {
        // Implementation for opening the next stage or handling the tournament play
    }

    public void updateStartTournamentButtonText(String text) {
        startTournamentButton.setText(text);
    }

    public void setTournament(Tournament tournament) {
        this.tournament = tournament;
    }

    public void setTreeUIController(TreeUIController treeUIController) {
        // Implementation if needed
    }

    private Tournament createMockTournament4() {
        Tournament mockTournament = new Tournament();
        TournamentTree mockTree = new TournamentTree();

        Team team1 = new Team("Team 1");
        Team team2 = new Team("Team 2");
        Team team3 = new Team("Team 3");
        Team team4 = new Team("Team 4");
        Team team5 = new Team("Team 5");
        Team team6 = new Team("Team 6");
        Team team7 = new Team("Team 7");
        Team team8 = new Team("Team 8");
        Team team9 = new Team("Team 9");
        Team team10 = new Team("Team 10");
        Team team11 = new Team("Team 11");
        Team team12 = new Team("Team 12");
        Team team13 = new Team("Team 13");
        Team team14 = new Team("Team 14");
        Team team15 = new Team("Team 15");
        Team team16 = new Team("Team 16");

        Match match1 = new Match(team1, team2);
        Match match2 = new Match(team3, team4);
        Match match3 = new Match(team5, team6);
        Match match4 = new Match(team7, team8);
        Match match5 = new Match(team9, team10);
        Match match6 = new Match(team11, team12);
        Match match7 = new Match(team13, team14);
        Match match8 = new Match(team15, team16);

        Match quarterFinalLeft1 = new Match();
        Match quarterFinalRight1 = new Match();
        Match quarterFinalLeft2 = new Match();
        Match quarterFinalRight2 = new Match();

        Match semiFinalLeft = new Match();
        Match semiFinalRight = new Match();

        Match finalMatch = new Match();

        match1.setNextMatch(quarterFinalLeft1);
        match2.setNextMatch(quarterFinalLeft1);
        match3.setNextMatch(quarterFinalLeft2);
        match4.setNextMatch(quarterFinalLeft2);
        match5.setNextMatch(quarterFinalRight1);
        match6.setNextMatch(quarterFinalRight1);
        match7.setNextMatch(quarterFinalRight2);
        match8.setNextMatch(quarterFinalRight2);

        quarterFinalLeft1.setNextMatch(semiFinalLeft);
        quarterFinalLeft2.setNextMatch(semiFinalLeft);
        quarterFinalRight1.setNextMatch(semiFinalRight);
        quarterFinalRight2.setNextMatch(semiFinalRight);

        semiFinalLeft.setNextMatch(finalMatch);
        semiFinalRight.setNextMatch(finalMatch);

        ArrayList<Match> firstRound = new ArrayList<>();
        firstRound.add(match1);
        firstRound.add(match2);
        firstRound.add(match3);
        firstRound.add(match4);
        firstRound.add(match5);
        firstRound.add(match6);
        firstRound.add(match7);
        firstRound.add(match8);

        ArrayList<Match> secondRound = new ArrayList<>();
        secondRound.add(quarterFinalLeft1);
        secondRound.add(quarterFinalLeft2);
        secondRound.add(quarterFinalRight1);
        secondRound.add(quarterFinalRight2);

        ArrayList<Match> thirdRound = new ArrayList<>();
        thirdRound.add(semiFinalLeft);
        thirdRound.add(semiFinalRight);

        ArrayList<Match> finalRound = new ArrayList<>();
        finalRound.add(finalMatch);

        ArrayList<ArrayList<Match>> rounds = new ArrayList<>();
        rounds.add(firstRound);
        rounds.add(secondRound);
        rounds.add(thirdRound);
        rounds.add(finalRound);

        mockTree.setMatches(rounds);
        mockTournament.setTournamentTree(mockTree);

        return mockTournament;
    }

    @FXML
    public void generateNextRound(ActionEvent actionEvent) {
        ArrayList<ArrayList<Match>> rounds = this.tournament.getTournamentTree().getMatches();
        int currentRound = this.tournament.getRoundsPlayed();

        if (currentRound >= rounds.size()) {
            updateErrorMessage("All rounds have been played.");
            return;
        }

        ArrayList<Match> matches = rounds.get(currentRound);

        // Check for draws and invalid inputs first
        for (Match match : matches) {
            if (match.getTeam1() == null || match.getTeam2() == null) {
                continue;
            }

            VBox matchBox = (VBox) tournamentPane.lookup("#match-" + match.hashCode());
            if (matchBox == null) {
                continue;
            }

            TextField team1ScoreField = (TextField) matchBox.lookup("#score1-" + match.hashCode());
            TextField team2ScoreField = (TextField) matchBox.lookup("#score2-" + match.hashCode());

            if (team1ScoreField != null && team2ScoreField != null) {
                try {
                    String team1ScoreText = team1ScoreField.getText();
                    String team2ScoreText = team2ScoreField.getText();

                    if (team1ScoreText.isEmpty() || team2ScoreText.isEmpty()) {
                        warningLabel.setText("Scores cannot be empty. Please enter valid scores.");
                        warningLabel.setVisible(true);
                        return;
                    }

                    int team1Score = Integer.parseInt(team1ScoreText);
                    int team2Score = Integer.parseInt(team2ScoreText);

                    if (team1Score == team2Score) {
                        warningLabel.setText("Draw not allowed. Please enter different scores.");
                        warningLabel.setVisible(true);
                        return;
                    }
                    if (team1Score < 0 || team2Score < 0) {
                        warningLabel.setText("Scores cannot be negative. Please enter valid scores.");
                        warningLabel.setVisible(true);
                        return;
                    }
                } catch (NumberFormatException e) {
                    warningLabel.setText("Invalid score input. Please enter valid numbers.");
                    warningLabel.setVisible(true);
                    return;
                }
            }
        }

        // Process matches if no draws or invalid inputs are found
        for (Match match : matches) {
            if (match.getTeam1() == null || match.getTeam2() == null) {
                continue;
            }

            VBox matchBox = (VBox) tournamentPane.lookup("#match-" + match.hashCode());
            if (matchBox == null) {
                continue;
            }

            TextField team1ScoreField = (TextField) matchBox.lookup("#score1-" + match.hashCode());
            TextField team2ScoreField = (TextField) matchBox.lookup("#score2-" + match.hashCode());

            if (team1ScoreField != null && team2ScoreField != null) {
                try {
                    int team1Score = Integer.parseInt(team1ScoreField.getText());
                    int team2Score = Integer.parseInt(team2ScoreField.getText());

                    match.playMatch(team1Score, team2Score);

                    if (match.getNextMatch() != null) {
                        if (team1Score > team2Score) {
                            match.getNextMatch().setTeam1(match.getTeam1());
                        } else {
                            match.getNextMatch().setTeam1(match.getTeam2());
                        }
                    }

                    replaceTextFieldWithLabel(matchBox, team1ScoreField, String.valueOf(team1Score),
                            "score1-" + match.hashCode(), match.getTeam1().getName());
                    replaceTextFieldWithLabel(matchBox, team2ScoreField, String.valueOf(team2Score),
                            "score2-" + match.hashCode(), match.getTeam2().getName());
                } catch (NumberFormatException e) {
                    updateErrorMessage("Invalid score input. Please enter valid numbers.");
                    return;
                }
            }
        }

        // Handle the final match explicitly
        if (currentRound == rounds.size() - 1 && this.finalMatch != null) {
            VBox matchBox = (VBox) tournamentPane.lookup("#match-" + this.finalMatch.hashCode());
            if (matchBox != null) {
                updateMatchBox(matchBox, this.finalMatch);
            }
        }

        this.tournament.startNextRound();
        singleElimination.playNextRound(this.tournament.getTournamentTree(), currentRound + 1);
        updateTournamentTree();
    }

    private void replaceTextFieldWithLabel(VBox matchBox, TextField textField, String value, String labelId, String teamName) {
        HBox parentBox = (HBox) textField.getParent();
        if (parentBox != null) {
            parentBox.getChildren().clear();

            Label teamLabel = new Label(teamName + ": " + value);
            teamLabel.setId(labelId);
            teamLabel.setPrefWidth(100);

            parentBox.getChildren().add(teamLabel);
        }
    }

    private void updateTournamentTree() {
        for (Node node : tournamentPane.getChildren()) {
            if (node instanceof VBox) {
                VBox matchBox = (VBox) node;
                String matchId = matchBox.getId();
                if (matchId != null && matchId.startsWith("match-")) {
                    Match match = findMatchById(matchId);
                    if (match != null) {
                        matchBox.getChildren().clear();
                        updateMatchBox(matchBox, match);
                    }
                }
            }
        }
    }

    private Match findMatchById(String matchId) {
        for (ArrayList<Match> round : this.tournament.getTournamentTree().getMatches()) {
            for (Match match : round) {
                if (("match-" + match.hashCode()).equals(matchId)) {
                    return match;
                }
            }
        }
        return null;
    }

    /**
     * Aktualisiert die Inhalte eines Match-Containers (z. B. Labels für Gewinner und Verlierer).
     */
    private void updateMatchBox(VBox matchBox, Match match) {
        matchBox.getChildren().clear(); // Clear the current content of the matchBox

        String team1Text = match.getTeam1() != null && !"TBD".equals(match.getTeam1().getName()) ? match.getTeam1().getName() + ": " : "TBD";
        String team2Text = match.getTeam2() != null && !"TBD".equals(match.getTeam2().getName()) ? match.getTeam2().getName() + ": " : "TBD";

        Label team1Label = new Label(team1Text);
        team1Label.setId("team1-" + match.hashCode());
        team1Label.setWrapText(true);
        team1Label.setPrefWidth(BOXWIDTH - 20);

        Label team2Label = new Label(team2Text);
        team2Label.setId("team2-" + match.hashCode());
        team2Label.setWrapText(true);
        team2Label.setPrefWidth(BOXWIDTH - 20);

        HBox team1Box = new HBox(team1Label);
        team1Box.setSpacing(10);
        team1Box.setAlignment(Pos.CENTER);

        HBox team2Box = new HBox(team2Label);
        team2Box.setSpacing(10);
        team2Box.setAlignment(Pos.CENTER);

        // Only add text fields if both teams are present and not "TBD"
        if (match.getTeam1() != null && match.getTeam2() != null &&
                !"TBD".equals(match.getTeam1().getName()) && !"TBD".equals(match.getTeam2().getName())) {
            if (match.isPlayed()) {
                // If the match has been played, show the result
                Label team1ScoreLabel = new Label(String.valueOf(match.getTeam1Score()));
                team1ScoreLabel.setId("score1-" + match.hashCode());
                team1ScoreLabel.setPrefWidth(50);
                team1Box.getChildren().add(team1ScoreLabel);

                Label team2ScoreLabel = new Label(String.valueOf(match.getTeam2Score()));
                team2ScoreLabel.setId("score2-" + match.hashCode());
                team2ScoreLabel.setPrefWidth(50);
                team2Box.getChildren().add(team2ScoreLabel);

                // Set colors based on the match result
                if (match.getTeam1Score() > match.getTeam2Score()) {
                    team1Label.setStyle("-fx-text-fill: green;");
                    team2Label.setStyle("-fx-text-fill: red;");
                } else {
                    team1Label.setStyle("-fx-text-fill: red;");
                    team2Label.setStyle("-fx-text-fill: green;");
                }
            } else {
                // If the match has not been played, add text fields
                TextField team1Score = new TextField();
                team1Score.setId("score1-" + match.hashCode());
                team1Score.setPrefWidth(50);
                team1Box.getChildren().add(team1Score);

                TextField team2Score = new TextField();
                team2Score.setId("score2-" + match.hashCode());
                team2Score.setPrefWidth(50);
                team2Box.getChildren().add(team2Score);
            }
        }

        matchBox.getChildren().addAll(team1Box, team2Box);
    }
}
