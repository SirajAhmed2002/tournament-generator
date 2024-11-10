package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Line;

import java.util.ArrayList;
import java.util.List;

public class TreeUIController extends BaseMainController {

    @FXML
    private Pane tournamentPane;

    private double boxWidth = 100;
    private double boxHeight = 50;
    private double verticalSpacing = 20;
    private double horizontalSpacing = 100;

    private Tournament tournament;

    public void setTournament(Tournament tournament) {
        if (tournament == null) {
            this.tournament = createMockTournament();
        } else {
            this.tournament = tournament;
        }

        // Check if the Tournament object is not null
        if (this.tournament == null) {
            updateErrorMessage("Tournament data is missing.");
            return;
        }

        // Extract rounds from the Tournament object
        ArrayList<ArrayList<Match>> rounds = tournament.getTournamentTree().getMatches();

        if (rounds == null || rounds.isEmpty()) {
            updateErrorMessage("No matches available to display.");
            return;
        }

        // Draw the tournament tree based on the rounds
        drawTournamentTree(rounds);
    }

    public void setTournamentPane(Pane tournamentPane) {
        this.tournamentPane = tournamentPane;
    }

    public Pane getTournamentPane() {
        return tournamentPane;
    }

    private Tournament createMockTournament() {
        Tournament mockTournament = new Tournament();
        TournamentTree mockTree = new TournamentTree();

        Team team1 = new Team("Team 1");
        Team team2 = new Team("Team 2");
        Team team3 = new Team("Team 3");
        Team team4 = new Team("Team 4");

        Match match1 = new Match(team1, team2);
        Match match2 = new Match(team3, team4);
        Match finalMatch = new Match();

        match1.setNextMatch(finalMatch);
        match2.setNextMatch(finalMatch);

        ArrayList<Match> firstRound = new ArrayList<>();
        firstRound.add(match1);
        firstRound.add(match2);

        ArrayList<Match> finalRound = new ArrayList<>();
        finalRound.add(finalMatch);

        ArrayList<ArrayList<Match>> rounds = new ArrayList<>();
        rounds.add(firstRound);
        rounds.add(finalRound);

        mockTree.setMatches(rounds);
        mockTournament.setTournamentTree(mockTree);

        return mockTournament;
    }

    private void drawTournamentTree(ArrayList<ArrayList<Match>> rounds) {
        tournamentPane.getChildren().clear(); // Clear previous contents

        double paneWidth = tournamentPane.getPrefWidth();
        double paneHeight = tournamentPane.getPrefHeight();

        double centerX = paneWidth / 2;
        double centerY = paneHeight / 2;

        int totalRounds = rounds.size();

        for (int roundIndex = 0; roundIndex < totalRounds; roundIndex++) {
            List<Match> matches = rounds.get(roundIndex);
            int matchesInRound = matches.size();

            // Calculate horizontal spacing per round
            double xSpacing = horizontalSpacing * (totalRounds - roundIndex);
            double xLeft = centerX - xSpacing;
            double xRight = centerX + xSpacing - boxWidth;

            // Calculate vertical spacing between matches
            double ySpacing = paneHeight / (matchesInRound + 1);

            boolean isFinalRound = (roundIndex == totalRounds - 1);

            for (int matchIndex = 0; matchIndex < matchesInRound; matchIndex++) {
                Match match = matches.get(matchIndex);

                double y = ySpacing * (matchIndex + 1);

                if (isFinalRound) {
                    // Final round, draw the match in the center
                    double x = centerX - boxWidth / 2;
                    drawMatch(match, x, y);
                } else {
                    // Draw matches on both sides
                    drawMatch(match, xLeft, y);
                    drawMatch(match, xRight, y);

                    // Connect to the next match
                    if (match.getNextMatch() != null) {
                        double nextY = ySpacing * (((double) matchIndex / 2) + 1);

                        // Line to the next round (left)
                        drawLine(xLeft + boxWidth, y + boxHeight / 2, xLeft + boxWidth + horizontalSpacing, nextY + boxHeight / 2);

                        // Line to the next round (right)
                        drawLine(xRight, y + boxHeight / 2, xRight - horizontalSpacing, nextY + boxHeight / 2);
                    }
                }
            }
        }
    }

    private void drawMatch(Match match, double x, double y) {
        VBox matchBox = new VBox();
        matchBox.setLayoutX(x);
        matchBox.setLayoutY(y);
        matchBox.setPrefSize(boxWidth, boxHeight);
        matchBox.setStyle("-fx-border-color: black; -fx-alignment: center;");

        Label team1Label = new Label(match.getTeam1() != null ? match.getTeam1().getName() : "TBD");
        Label team2Label = new Label(match.getTeam2() != null ? match.getTeam2().getName() : "TBD");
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
}