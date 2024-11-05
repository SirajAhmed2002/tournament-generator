package com.zhaw.it.pm3.tournamentgenerator.Domain;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.SingleElimination;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Person;
import com.zhaw.it.pm3.tournamentgenerator.Services.Database;
import com.zhaw.it.pm3.tournamentgenerator.Services.MessageCaster;
import com.zhaw.it.pm3.tournamentgenerator.UI.Leaderboard;

import java.util.ArrayList;

public class Tournament {
  
    private TournamentTree                  tournamentTree;

    private final MessageCaster             caster = new MessageCaster();
    // todo private final ScoreKeeper   scoreKeeper = new ScoreKeeper(tournamentName);
    private final Database                  db = new Database();
    private TournamentGenerator             tournamentGenerator;
    private Config                          config = new Config();

    private int                             roundsPlayed = 0;

    public Tournament() {}

    public void generateTree() {
        System.out.println("Creating Tournament: " + tournamentName + " with game mode " + tournamentMode);
        //todo Launch config UI controller to get user defined parameters
        //db.fetchUserPreferences(creatorID) for possible presets in config UI
        //Config userConfig = configController.get();
        tournamentGenerator = new TournamentGenerator(tournamentMode, participants); //, config);
        this.tournamentTree = tournamentGenerator.createTournamentSingleElimination();
        // todo: tournamentTree = tournamentGenerator.createTournamentTree();

    }

    public void startNextRound() {
        if (roundsPlayed == tournamentTree.getNumberOfRounds()) {
            endTournament();

        } else if (tournamentTree.isRoundFinished(roundsPlayed)) {
            roundsPlayed++;
            tournamentMode.playNextRound(tournamentTree, roundsPlayed);
            //Todo finish once caster exists
            //caster.notifyAllParticipants(tournamentTree);
            //Todo persist round played, once DB Service exists
        } else {
            throw new IllegalStateException("Round is not finished yet");
        }
    }

    public Leaderboard endTournament() {
        return null;
    }

    public TournamentMode getTournamentMode() {
        return config.getTournamentMode();
    }

    public String getName() {
        return config.getTournamentName();
    }

    public TournamentTree getTournamentTree() {
        return tournamentTree;
    }

    public ArrayList<Participant> getParticipants() {
        return config.getParticipants();
    }
}