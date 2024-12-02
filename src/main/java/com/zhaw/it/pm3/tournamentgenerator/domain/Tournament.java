package com.zhaw.it.pm3.tournamentgenerator.domain;

import com.zhaw.it.pm3.tournamentgenerator.configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.services.Database;
import com.zhaw.it.pm3.tournamentgenerator.services.MessageCaster;
import com.zhaw.it.pm3.tournamentgenerator.ui.Leaderboard;

import javax.mail.MessagingException;
import java.util.ArrayList;

public class Tournament {

    private TournamentTree                  tournamentTree;


    // todo private final ScoreKeeper   scoreKeeper = new ScoreKeeper(tournamentName);
    //private final MessageCaster             caster = new MessageCaster();
    //private final ScoreKeeper             scoreKeeper = new ScoreKeeper(tournamentName);
    private final Database                  db = new Database();
    public Config                           config = new Config();

    private int                             roundsPlayed = 0;

    public Tournament() {}

    public Tournament(String id, String name) {
        config.setCreatorId(id);
        config.setTournamentName(name);
    }

    public void generateTree() {
        System.out.println("Creating Tournament: " + config.getTournamentName() + " with game mode " + config.getTournamentMode());
        //db.fetchUserPreferences(creatorID) for possible presets in config UI
        TournamentGenerator tournamentGenerator = new TournamentGenerator(config); //, config);
        this.tournamentTree = tournamentGenerator.createTournamentTree();
    }

    public void saveTournamentState(){
        System.out.println("Attempting to save tournament: " + config.getTournamentName());
        //db.saveTournamentState(this);
    }

    public void startNextRound() {
        if (roundsPlayed >= tournamentTree.getNumberOfRounds()) {
            endTournament();
        } else if (tournamentTree.isRoundFinished(roundsPlayed)) {
            roundsPlayed++;
            ArrayList<Team> winners = tournamentTree.getWinnersForRound(roundsPlayed - 1);
            ArrayList<Match> matches = tournamentTree.getMatchesForRound(roundsPlayed);
            for (int i = 0; i < matches.size(); i++) {
                matches.get(i).setTeam1(winners.get(i * 2));
                matches.get(i).setTeam2(winners.get(i * 2 + 1));
            }
            // Notify participants and persist round played if necessary
        } else {
            throw new IllegalStateException("Round is not finished yet");
        }
    }

    public void sendEmail(String email, String message) throws MessagingException {
        String subject = "Tournament Update";
        MessageCaster messageCaster = new MessageCaster("",""); //put in gmail sender address and app pw
        messageCaster.sendEmail(email, subject, message);
    }

    public Leaderboard endTournament() {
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
}


