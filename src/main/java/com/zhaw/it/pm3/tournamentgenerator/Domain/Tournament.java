package com.zhaw.it.pm3.tournamentgenerator.Domain;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.TournamentGenerator;


import java.util.ArrayList;

public class Tournament {

    private final int id;
    private String name;
    private TournamentTree tournamentTree;
    private TournamentMode tournamentMode;

    private Game game;

    private int round = 0;

    private static int tournamentID = 0;

    public Tournament(String name, Game game) {
        this.name = name;
        this.id = ++tournamentID;
    }

    public void createTournament(ArrayList<Participant> participants, TournamentMode tournamentMode) {
        TournamentGenerator tournamentGenerator = new TournamentGenerator(tournamentMode, participants);
        tournamentTree = tournamentGenerator.createTournamentTree();
    }


    public void playNextRound() {
        System.out.println("Playing the next round of the tournament " + name + " with game mode " + tournamentMode);
        tournamentTree.playNextRound();
        round++;
    }

    public TournamentMode getTournamentMode() {
        return tournamentMode;
    }

    public void setTournamentMode(TournamentMode tournamentMode) {
        this.tournamentMode = tournamentMode;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Game getGameMode() {
        return game;
    }

    public TournamentTree getTournamentTree() {
        return tournamentTree;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setGameMode(Game game) {
        this.game = game;
    }

    public void setTournamentTree(TournamentTree tournamentTree) {
        this.tournamentTree = tournamentTree;
    }


}