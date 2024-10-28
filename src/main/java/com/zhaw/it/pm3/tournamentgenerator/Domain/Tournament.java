package com.zhaw.it.pm3.tournamentgenerator.Domain;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.UI.Leaderboard;

import java.util.ArrayList;

public class Tournament {

    private String name;
    private TournamentTree tournamentTree;
    private TournamentMode tournamentMode;
    private ArrayList<Participant> participants;
    private Game game;
    private int round = 0;

    public Tournament(String name, Game game, TournamentMode tournamentMode, TournamentTree tournamentTree, ArrayList<Participant> participants) {
        this.name = name;
        this.game = game;
        this.tournamentMode = tournamentMode;
        this.tournamentTree = tournamentTree;
        this.participants = participants;
    }

    public void startNextRound() {
        if (round == tournamentTree.getNumberOfRounds()) {
            endTournament();
        } else if (tournamentTree.isRoundFinished(round)) {
            round++;
            updateTreeForRound(round);
        } else {
            throw new IllegalStateException("Round is not finished yet");
        }
    }

    public Leaderboard endTournament() {
        return null;
    }

    public void updateTreeForRound(int round) {
        tournamentMode.updateMatchesForRound(tournamentTree, round);
    }

    public TournamentMode getTournamentMode() {
        return tournamentMode;
    }

    public String getName() {
        return name;
    }

    public TournamentTree getTournamentTree() {
        return tournamentTree;
    }

    public ArrayList<Participant> getParticipants() {
        return participants;
    }
}