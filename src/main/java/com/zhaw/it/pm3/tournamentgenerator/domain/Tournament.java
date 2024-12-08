package com.zhaw.it.pm3.tournamentgenerator.domain;

import com.zhaw.it.pm3.tournamentgenerator.configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.ui.Leaderboard;


public class Tournament {

    private TournamentTree tournamentTree;
    private Config config = new Config();

    private int roundsPlayed = 0;

    public Tournament() {
    }

    public Tournament(String id, String name) {
        config.setCreatorId(id);
        config.setTournamentName(name);
    }

    public void generateTree() {
        if (config.getTournamentName() == null || config.getTournamentName().isEmpty()) {
            throw new IllegalStateException("Tournament name not set.");
        }
        if (config.getTeams() == null || config.getTeams().isEmpty()) {
            throw new IllegalStateException("No teams set.");
        }
        if (config.getTournamentMode() == null) {
            throw new IllegalStateException("Tournament mode not set.");
        }

        System.out.println("Creating Tournament: " + config.getTournamentName() + " with game mode " + config.getTournamentMode());

        // db.fetchUserPreferences(creatorID) für mögliche Voreinstellungen in der Config-UI
        TournamentGenerator tournamentGenerator = new TournamentGenerator(config);
        this.tournamentTree = tournamentGenerator.createTournamentTree();
        if (tournamentTree == null) {
            throw new IllegalStateException("Failed to generate the tournament tree.");
        }
    }

    public void startNextRound() {
        if (roundsPlayed == tournamentTree.getNumberOfRounds() - 1 &&
                tournamentTree.getMatches().getLast().get(0).isPlayed()) {
            endTournament();
        } else if (tournamentTree.isRoundFinished(roundsPlayed)) {
            roundsPlayed++;
            config.getTournamentMode().playNextRound(tournamentTree, roundsPlayed);
            // Notify participants and save the round if necessary
        } else {
            throw new IllegalStateException("Round is not finished yet");
        }
    }


    public Leaderboard endTournament() {
        System.out.println("Tournament " + config.getTournamentName() + " has ended.");
        return null;
    }

    public TournamentTree getTournamentTree() {
        return tournamentTree;
    }

    public void setTournamentTree(TournamentTree tournamentTree) {
        this.tournamentTree = tournamentTree;
    }

    public String getName() {
        return config.getTournamentName();
    }

    public String getId() {
        return config.getCreatorId();
    }

    public int getRoundsPlayed() {
        return roundsPlayed;
    }

    public Config getConfig() {
        return config;
    }
}
