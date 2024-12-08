package com.zhaw.it.pm3.tournamentgenerator.configurations;

import com.zhaw.it.pm3.tournamentgenerator.configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;

import java.util.ArrayList;

public class Config {

    private String tournamentName;
    private String creatorId;
    private String password;
    private TournamentMode tournamentMode;
    private ArrayList<Team> teams;
    private Game game;

    public Config() {
    }

    //Getters
    public String getTournamentName() {
        return tournamentName;
    }

    //Setters
    public void setTournamentName(String tournamentName) {
        this.tournamentName = tournamentName;
    }

    public String getCreatorId() {
        return creatorId;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public TournamentMode getTournamentMode() {
        return tournamentMode;
    }

    public void setTournamentMode(TournamentMode tournamentMode) {
        this.tournamentMode = tournamentMode;
    }

    public ArrayList<Team> getTeams() {
        return teams;
    }

    public void setTeams(ArrayList<Team> teams) {
        this.teams = teams;
    }

    public Game getGame() {
        return game;
    }

    public void setGame(Game game) {
        this.game = game;
    }
}
