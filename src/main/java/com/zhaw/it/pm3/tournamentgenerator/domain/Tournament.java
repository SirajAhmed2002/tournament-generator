package com.zhaw.it.pm3.tournamentgenerator.domain;

import com.zhaw.it.pm3.tournamentgenerator.configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.services.Database;
import com.zhaw.it.pm3.tournamentgenerator.ui.Leaderboard;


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
        this.tournamentTree = tournamentGenerator.createTournamentTree(config.getTournamentMode());
        // todo: tournamentTree = tournamentGenerator.createTournamentTree();

    }

    public void saveTournamentState(){
        System.out.println("Attempting to save tournament: " + config.getTournamentName());
        //db.saveTournamentState(this);
    }

    public void startNextRound() {
        if (roundsPlayed == tournamentTree.getNumberOfRounds()) {
            endTournament();

        } else if (tournamentTree.isRoundFinished(roundsPlayed)) {
            roundsPlayed++;
//            config.getTournamentMode().playNextRound(tournamentTree, roundsPlayed);
            //Todo finish once caster exists
            //caster.notifyAllParticipants(tournamentTree);
            //Todo persist round played, once DB Service exists
        } else {
            throw new IllegalStateException("Round is not finished yet");
        }
    }

//    public void sendEmail(String email) throws MessagingException, IOException {
//        MessageCaster messageCaster = new MessageCaster("igelguzi2.0@gmail.com","dlal mxgw qbez hjtj"); //put in gmail sender address and app pw
//        messageCaster.captureTournamentTree();
//        messageCaster.sendEmail(email,"C:\\Users\\Thomas\\IdeaProjects\\TournamentGenerator\\tournament_tree.png");
//    }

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

    public Config getConfig() {
        return config;
    }

}


