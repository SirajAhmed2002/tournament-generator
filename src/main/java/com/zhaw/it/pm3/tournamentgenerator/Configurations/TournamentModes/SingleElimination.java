package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public class SingleElimination extends TournamentMode {


    @Override
    public void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches) {
        for (int i = 0; i < participants.size(); i += 2) {
            Match match = new Match(participants.get(i), participants.get(i + 1));
            matches.add(match);
        }
    }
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

}
