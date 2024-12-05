package com.zhaw.it.pm3.tournamentgenerator.controller;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.DoubleElimination;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.SingleElimination;
import com.zhaw.it.pm3.tournamentgenerator.domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.persons.Administrator;
import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.services.MessageCaster;
import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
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

import javax.mail.MessagingException;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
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

    private Administrator admin;


    private double              paneWidth = tournamentPane.getPrefWidth();
    private double              paneHeight = tournamentPane.getPrefHeight();

    private final double        BOXWIDTH = 120;
    private final double        BOXHEIGHT = 60;
    private final double        TOOLBARHEIGHT = 60;

    private ObservableList<Team> observableListTeams;
    private final HashMap<Team, Boolean> teamStatus = new HashMap<>();
    private ObservableList<Team> observableAllTeams;
    private Map<ComboBox<Team>, Team> comboBoxTeamMap = new HashMap<>();
    private Set<Team> selectedTeams = new HashSet<>();
    private Match finalMatch;
    private Tournament tournament;
    private Stage stage;

    public void init(Tournament tournament) {
        this.tournament = createMockTournament3();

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

    public void updateTeams(){
        int i = 0;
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
        mockTournament.getConfig().setTournamentMode(new DoubleElimination());

        Team team1 = new Team("Team 1");
        Team team2 = new Team("Team 2");
        Team team3 = new Team("Team 3");
        Team team4 = new Team("Team 4");


        ArrayList<Team> teams = new ArrayList<>();
        teams.add(team1);
        teams.add(team2);
        teams.add(team3);
        teams.add(team4);

        mockTournament.getConfig().setTeams(teams);

        mockTournament.generateTree();
        System.out.println(mockTournament.getTournamentTree());

        return mockTournament;
    }

    private Tournament createMockTournament4() {
        Tournament mockTournament = new Tournament();
        TournamentTree mockTree = new TournamentTree();
        mockTournament.getConfig().setTournamentMode(new SingleElimination());

        Tournament tournament = new Tournament();
        tournament.getConfig().setTournamentMode(new SingleElimination());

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
        ArrayList<Team> teams = new ArrayList<>();
        teams.add(team1);
        teams.add(team2);
        teams.add(team3);
        teams.add(team4);
        teams.add(team5);
        teams.add(team6);
        teams.add(team7);
        teams.add(team8);
        teams.add(team9);
        teams.add(team10);
        teams.add(team11);
        teams.add(team12);
        teams.add(team13);
        teams.add(team14);
        teams.add(team15);
        teams.add(team16);
        mockTournament.getConfig().setTeams(teams);
        tournament.getConfig().setTeams(teams);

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
        System.out.println(mockTournament.getTournamentTree());

        tournament.generateTree();
        System.out.println(tournament.getTournamentTree());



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

    public void updateMatchStatus(){
        teamStatus.forEach((team, status) -> {
            if(!team.getName().equals("Nicht zugewiesen")){
                if(!status) {
                    observableListTeams.add(team);
                } else {
                    observableListTeams.remove(team);
                }
            }
        });
    }

    private void drawMatch(Match match, double x, double y) {
        VBox matchBox = new VBox();
        matchBox.setLayoutX(x);
        matchBox.setLayoutY(y);
        matchBox.setPrefSize(BOXWIDTH, BOXHEIGHT);
        matchBox.setStyle("-fx-border-color: black; -fx-alignment: center;");

        Team team1 = match.getTeam1();
        Team team2 = match.getTeam2();

        if (team1.getName().equals("TBD") || team2.getName().equals("TBD")) {
            Label team1Label = new Label(team1 != null ? team1.getName() : "TBD");
            Label team2Label = new Label(team2 != null ? team2.getName() : "TBD");
            matchBox.getChildren().addAll(team1Label, team2Label);
        } else {
            // Team 1 ComboBox
            ComboBox<Team> team1ComboBox = new ComboBox<>(observableAllTeams);
            team1ComboBox.setMaxWidth(100);
            team1ComboBox.setValue(team1);
            comboBoxTeamMap.put(team1ComboBox, team1);
            if (!team1.getName().equals("Nicht zugewiesen")) {
                selectedTeams.add(team1);
            }

            team1ComboBox.setCellFactory(lv -> new ListCell<Team>() {
                @Override
                protected void updateItem(Team item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                        setDisable(false);
                    } else {
                        setText(item.getName());
                        boolean isItemSelectedElsewhere = selectedTeams.contains(item) && !item.equals(team1ComboBox.getValue());
                        setDisable(isItemSelectedElsewhere && !item.getName().equals("Nicht zugewiesen"));
                    }
                }
            });

            team1ComboBox.setButtonCell(new ListCell<Team>() {
                @Override
                protected void updateItem(Team item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(item == null ? null : item.getName());
                }
            });

            team1ComboBox.setOnAction(e -> {
                Team oldTeam = comboBoxTeamMap.get(team1ComboBox);
                Team newTeam = team1ComboBox.getValue();
                if (oldTeam != null && !oldTeam.getName().equals("Nicht zugewiesen")) {
                    selectedTeams.remove(oldTeam);
                }
                if (newTeam != null && !newTeam.getName().equals("Nicht zugewiesen")) {
                    selectedTeams.add(newTeam);
                }
                comboBoxTeamMap.put(team1ComboBox, newTeam);
                match.setTeam1(newTeam);
                updateComboBoxDisableStates();
            });

            // Team 2 ComboBox
            ComboBox<Team> team2ComboBox = new ComboBox<>(observableAllTeams);
            team2ComboBox.setMaxWidth(100);
            team2ComboBox.setValue(team2);
            comboBoxTeamMap.put(team2ComboBox, team2);
            if (!team2.getName().equals("Nicht zugewiesen")) {
                selectedTeams.add(team2);
            }

            team2ComboBox.setCellFactory(lv -> new ListCell<Team>() {
                @Override
                protected void updateItem(Team item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                        setDisable(false);
                    } else {
                        setText(item.getName());
                        boolean isItemSelectedElsewhere = selectedTeams.contains(item) && !item.equals(team2ComboBox.getValue());
                        setDisable(isItemSelectedElsewhere && !item.getName().equals("Nicht zugewiesen"));
                    }
                }
            });

            team2ComboBox.setButtonCell(new ListCell<Team>() {
                @Override
                protected void updateItem(Team item, boolean empty) {
                    super.updateItem(item, empty);
                    setText(item == null ? null : item.getName());
                }
            });

            team2ComboBox.setOnAction(e -> {
                Team oldTeam = comboBoxTeamMap.get(team2ComboBox);
                Team newTeam = team2ComboBox.getValue();
                if (oldTeam != null && !oldTeam.getName().equals("Nicht zugewiesen")) {
                    selectedTeams.remove(oldTeam);
                }
                if (newTeam != null && !newTeam.getName().equals("Nicht zugewiesen")) {
                    selectedTeams.add(newTeam);
                }
                comboBoxTeamMap.put(team2ComboBox, newTeam);
                match.setTeam2(newTeam);
                updateComboBoxDisableStates();
            });

            matchBox.getChildren().addAll(team1ComboBox, team2ComboBox);
        }
        tournamentPane.getChildren().add(matchBox);
    }

    private void updateComboBoxDisableStates() {
        for (ComboBox<Team> comboBox : comboBoxTeamMap.keySet()) {
            comboBox.setCellFactory(lv -> new ListCell<Team>() {
                @Override
                protected void updateItem(Team item, boolean empty) {
                    super.updateItem(item, empty);
                    if (empty || item == null) {
                        setText(null);
                        setDisable(false);
                    } else {
                        setText(item.getName());
                        boolean isItemSelectedElsewhere = selectedTeams.contains(item) && !item.equals(comboBox.getValue());
                        setDisable(isItemSelectedElsewhere && !item.getName().equals("Nicht zugewiesen"));
                    }
                }
            });
        }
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
        this.tournament.getConfig().getTeams().forEach(team -> teamStatus.put(team, true));
        drawTournamentTree();
    }

    @FXML
    void openPlayTournament(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/scoreTreeUI.fxml"));
            Pane pageRoot = loader.load();
            ScoreTreeUIController controller = loader.getController();

            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            controller.setStage(stage);
            controller.setTournament(tournament);
            controller.init(tournament);

            stage.getScene().setRoot(pageRoot);

            if (admin.getSenderEmail() != null || admin.getSenderPassword() != null ) {
                MessageCaster messageCaster = new MessageCaster(admin.getSenderEmail(),admin.getSenderPassword());
                messageCaster.sendEmailToAllPlayers(pageRoot,Paths.get( "tournament_tree.png").toString(), tournament.getConfig().getTeams());
            }

            stage.setMinWidth(1000);
            stage.setMinHeight(402);
            stage.show();
        } catch (IOException e) {
            throw new RuntimeException("Failed to load the FXML file.", e);
        } catch (MessagingException e) {
            throw new RuntimeException(e);
        }
    }

    public void setAdmin(Administrator admin){
        this.admin = admin;
    }
}