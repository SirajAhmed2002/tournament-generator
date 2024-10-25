package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public class SingleElimination implements TournamentMode {
    @Override
    public void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches) {
        for (int i = 0; i < participants.size(); i += 2) {
            Match match = new Match(participants.get(i), participants.get(i + 1));
            matches.add(match);
        }
    }

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> matches) {
        ArrayList<Participant> winners = new ArrayList<>();
        for (Match match : matches) {
            match.playMatch();
            winners.add(match.getWinner());
        }
        matches.clear();
        participants.clear();
        participants.addAll(winners);
        createMatches(participants, matches);
    }

    public String toString() {
        return "Single Elimination";
    }

}