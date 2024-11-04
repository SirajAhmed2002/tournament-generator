package com.zhaw.it.pm3.tournamentgenerator.Domain;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.UI.Leaderboard;

import java.util.ArrayList;

public class Tournament {

    private TournamentTree tournamentTree;
    public Config config = new Config();

    private int round = 0;

    public Tournament() {
    }

    public void startNextRound() {
        if (round == tournamentTree.getNumberOfRounds()) {
            endTournament();
        } else if (tournamentTree.isRoundFinished(round)) {
            round++;
//            updateTreeForRound(round);
        } else {
            throw new IllegalStateException("Round is not finished yet");
        }
    }

    public Leaderboard endTournament() {
        return null;
    }

//    public void updateTreeForRound(int round) {
//        tournamentMode.updateMatchesForRound(tournamentTree, round);
//    }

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