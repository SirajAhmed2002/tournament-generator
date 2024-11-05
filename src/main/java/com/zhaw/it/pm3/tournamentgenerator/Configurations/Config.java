package com.zhaw.it.pm3.tournamentgenerator.Configurations;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;

import java.util.ArrayList;

public class Config {

    private String tournamentName;
    private String creatorId;
    private TournamentMode tournamentMode;
    private ArrayList<Team> teams;
    private Game game;

    public Config() {
        super();
    }

    //Getters
    public String getTournamentName() {
        return tournamentName;
    }

    public String getCreatorId() {
        return creatorId;
    }

    public TournamentMode getTournamentMode() {
        return tournamentMode;
    }

    public ArrayList<Team> getTeams() {
        return teams;
    }

    public Game getGame() {
        return game;
    }

    //Setters
    public void setTournamentName(String tournamentName) {
        this.tournamentName = tournamentName;
    }

    public void setCreatorId(String creatorId) {
        this.creatorId = creatorId;
    }

    public void setTournamentMode(TournamentMode tournamentMode) {
        this.tournamentMode = tournamentMode;
    }

    public void setTeams(ArrayList<Team> teams) {
        this.teams = teams;
    }

    public void setGame(Game game) {
        this.game = game;
    }
}
