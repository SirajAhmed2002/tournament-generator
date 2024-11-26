package com.zhaw.it.pm3.tournamentgenerator.controller;
import com.zhaw.it.pm3.tournamentgenerator.domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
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


    private double              paneWidth = tournamentPane.getPrefWidth();
    private double              paneHeight = tournamentPane.getPrefHeight();

    private final double        BOXWIDTH = 100;
    private final double        BOXHEIGHT = 50;
    private final double        TOOLBARHEIGHT = 60;

    private ObservableList<Team> unassignedTeams;
    private Match finalMatch;
    private Tournament tournament;
    private Stage stage;

    public void init(Tournament tournament) {
            this.tournament = createMockTournament4();

        // Check if the Tournament object is not null
        if (this.tournament == null) {
            updateErrorMessage("Tournament data is missing.");
            return;
        }

        initComponents();
        // Draw the tournament tree based on the rounds
        drawTournamentTree();
    }

    public void initComponents(){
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

//        buttonContainer.setPrefWidth(paneWidth);
    }

    private Tournament createMockTournament3() {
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

        Match match1 = new Match(team1, team2);
        Match match2 = new Match(team3, team4);
        Match match3 = new Match(team5, team6);
        Match match4 = new Match(team7, team8);

        Match semiFinalLeft = new Match();
        Match semiFinalRight = new Match();

        Match finalMatch = new Match();

        match1.setNextMatch(semiFinalLeft);
        match2.setNextMatch(semiFinalLeft);
        match3.setNextMatch(semiFinalRight);
        match4.setNextMatch(semiFinalRight);

        semiFinalLeft.setNextMatch(finalMatch);
        semiFinalRight.setNextMatch(finalMatch);

        ArrayList<Match> firstRound = new ArrayList<>();
        firstRound.add(match1);
        firstRound.add(match2);
        firstRound.add(match3);
        firstRound.add(match4);

        ArrayList<Match> secondRound = new ArrayList<>();
        secondRound.add(semiFinalLeft);
        secondRound.add(semiFinalRight);

        ArrayList<Match> finalRound = new ArrayList<>();
        finalRound.add(finalMatch);

        ArrayList<ArrayList<Match>> rounds = new ArrayList<>();
        rounds.add(firstRound);
        rounds.add(secondRound);
        rounds.add(finalRound);

        mockTree.setMatches(rounds);
        mockTournament.setTournamentTree(mockTree);

        return mockTournament;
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

    private void drawTournamentTree() {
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

            // Calculate horizontal positions for left and right
            double xLeft = centerX - xDifferencePerRound - BOXWIDTH / 2;
            double xRight = centerX + xDifferencePerRound - BOXWIDTH / 2;

            // Calculate vertical spacing between matches
            double ySpacing = paneHeight / ((double) matchesInRound / 2);

            // Final Round
            if (roundIndex == totalRounds - 1) {
                // Final round, draw the match in the center
                double x = centerX - BOXWIDTH / 2;
                double y = centerY - BOXHEIGHT / 2;
                Match finalMatch = matches.get(0);
                drawMatch(finalMatch, x, y);
                matchPositions.put(finalMatch, new double[]{x, y});
                this.finalMatch = finalMatch; // Store reference to the final match
                continue;
            }

            // Draw Left Side
            for (int matchIndex = 0; matchIndex < matchesInRound / 2; matchIndex++) {
                Match match = matches.get(matchIndex);
                double y = (-ySpacing / 2) + ySpacing * (matchIndex + 1);
                double x = xLeft;

                // Draw match box
                drawMatch(match, x, y);
                matchPositions.put(match, new double[]{x, y});
            }

            // Draw Right Side
            for (int matchIndex = matchesInRound / 2; matchIndex < matchesInRound; matchIndex++) {
                Match match = matches.get(matchIndex);
                double y = (-ySpacing / 2) + ySpacing * ((matchIndex - matchesInRound / 2) + 1);
                double x = xRight;

                // Draw match box
                drawMatch(match, x, y);
                matchPositions.put(match, new double[]{x, y});
            }
        }

        // Now, draw lines between matches
        for (ArrayList<Match> round : rounds) {
            for (Match match : round) {
                Match nextMatch = match.getNextMatch();
                if (nextMatch != null) {
                    double[] startPos = matchPositions.get(match);
                    double[] endPos = matchPositions.get(nextMatch);

                    if (startPos != null && endPos != null) {
                        double startX, startY, endX, endY;

                        // Determine side of the current match
                        if (startPos[0] < centerX) {
                            // Left side match
                            startX = startPos[0] + BOXWIDTH; // Right edge of current box
                            startY = startPos[1] + BOXHEIGHT / 2;
                        } else if (startPos[0] > centerX) {
                            // Right side match
                            startX = startPos[0]; // Left edge of current box
                            startY = startPos[1] + BOXHEIGHT / 2;
                        } else {
                            // Center match (final match)
                            continue; // No lines starting from the center match
                        }

                        // Determine end position
                        if (nextMatch.equals(finalMatch)) {
                            // Next match is the final match
                            if (startPos[0] < centerX) {
                                // Coming from left side
                                endX = endPos[0]; // Left edge of final box
                                endY = endPos[1] + BOXHEIGHT / 2;
                            } else {
                                // Coming from right side
                                endX = endPos[0] + BOXWIDTH; // Right edge of final box
                                endY = endPos[1] + BOXHEIGHT / 2;
                            }
                        } else {
                            // Next match is not the final match
                            if (endPos[0] < centerX) {
                                // Next match is on the left side
                                endX = endPos[0]; // Left edge of next box
                                endY = endPos[1] + BOXHEIGHT / 2;
                            } else if (endPos[0] > centerX) {
                                // Next match is on the right side
                                endX = endPos[0] + BOXWIDTH; // Right edge of next box
                                endY = endPos[1] + BOXHEIGHT / 2;
                            } else {
                                // Next match is center (should not happen here)
                                endX = endPos[0]; // Left edge of next box
                                endY = endPos[1] + BOXHEIGHT / 2;
                            }
                        }

                        // Draw the line
                        drawLine(startX, startY, endX, endY);
                    }
                }
            }
        }
    }

    private void drawMatch(Match match, double x, double y) {
        VBox matchBox = new VBox();
        matchBox.setLayoutX(x);
        matchBox.setLayoutY(y);
        matchBox.setPrefSize(BOXWIDTH, BOXHEIGHT);
        matchBox.setStyle("-fx-border-color: black; -fx-alignment: center;");

        Label team1Label = new Label(match.getTeam1() != null ? match.getTeam1().getName() : "TBD");
        Label team2Label = new Label(match.getTeam2() != null ? match.getTeam2().getName() : "TBD");
    //    ComboBox team1ComboBox = new ComboBox(unassignedTeams);
    //    team1ComboBox.setPlaceholder(team1Label);
    //    ComboBox team2ComboBox = new ComboBox(unassignedTeams);
    //    team1ComboBox.setPlaceholder(team2Label);

        matchBox.getChildren().addAll(team1Label, team2Label);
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

    public double getPaneWidth(){
        return this.paneWidth;
    }

    public double getPaneHeight(){
        return this.paneHeight;
    }

    public Pane getTournamentPane() {
        return tournamentPane;
    }

    public void setStage(Stage stage){
        this.stage = stage;
    }

    public void generateNewTree(ActionEvent actionEvent) {
        tournament.generateTree();
        drawTournamentTree();
    }

    public void openPlayTournament(ActionEvent actionEvent) {
        //        //Todo: set correct page destination
//        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/treeUI.fxml"));
//
//        try {
//            Pane pageRoot = loader.load();
//            //Todo: set correct controller
//            TreeUIController controller = loader.getController();
//
//            pageRoot.setPrefHeight(controller.getPaneHeight());
//            pageRoot.setPrefWidth(controller.getPaneWidth());
//
//            //Done manually here, to pass stage reference to controller
//            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
//            controller.setStage(stage);
//            stage.getScene().setRoot(pageRoot);
////            -controller.init(null);
//            stage.show();
//        } catch (IOException e) {
//            throw new RuntimeException(e);
//        }
    }
}