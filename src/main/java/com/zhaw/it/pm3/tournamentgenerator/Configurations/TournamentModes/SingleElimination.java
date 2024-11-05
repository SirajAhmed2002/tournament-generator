package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public class SingleElimination extends TournamentMode {


    @Override
    public void playNextRound(TournamentTree tournamentTree, int round) {
        ArrayList<Participant> winners = tournamentTree.getWinnersForRound(round - 1);
        ArrayList<Match> matches = tournamentTree.getMatchesForRound(round);
        for (int i = 0; i < matches.size(); i++) {
            matches.get(i).setParticipant1(winners.get(i * 2));
            matches.get(i).setParticipant2(winners.get(i * 2 + 1));
        }
    }

    public String toString() {
        return "Single Elimination";
    }

    @Override public String toString(){
        return "Single Elimination";
    }
}
