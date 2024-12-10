package com.zhaw.it.pm3.tournamentgenerator.domain;

import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class DataModel {

    private static DataModel instance = null;

    private ObservableList<Player> players;
    private ObservableList<Team> teams;

    private String tournamentName;
    private String creatorId;
    private int teamCount;

    private String selectedGame;
    private String selectedTournamentMode;

    private DataModel() {
        players = FXCollections.observableArrayList();
        teams = FXCollections.observableArrayList();
    }

    public static DataModel getInstance() {
        if (instance == null) {
            instance = new DataModel();
        }
        return instance;
    }

    public void reset() {
        players.clear();
        teams.clear();
        tournamentName = null;
        creatorId = null;
        teamCount = 0;
        selectedGame = null;
        selectedTournamentMode = null;
    }

    public String getTournamentName() {
        return tournamentName;
    }

    public void setTournamentName(String tournamentName) {
        this.tournamentName = tournamentName;
    }

    public String getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public int getTeamCount() {
        return teamCount;
    }

    public void setTeamCount(int teamCount) {
        this.teamCount = teamCount;
    }

    public ObservableList<Player> getPlayers() {
        return players;
    }

    public ObservableList<Team> getTeams() {
        return teams;
    }

    public void setTeams(ObservableList<Team> teams) {
        this.teams = teams;
    }

    public String getSelectedGame() {
        return selectedGame;
    }

    public void setSelectedGame(String selectedGame) {
        this.selectedGame = selectedGame;
    }

    public String getSelectedTournamentMode() {
        return selectedTournamentMode;
    }

    public void setSelectedTournamentMode(String selectedTournamentMode) {
        this.selectedTournamentMode = selectedTournamentMode;
    }
}
