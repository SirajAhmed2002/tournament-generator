package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;

import java.util.ArrayList;

public class SingleElimination implements TournamentMode {
    @Override
    public ArrayList<ArrayList<Match>> createMatches(ArrayList<Participant> participants) {
        ArrayList<ArrayList<Match>> matches = new ArrayList<>();
        int power2 = 2;

        while (power2 < participants.size()) {
            power2 *= 2;
        }

        int totalParticipants = participants.size();
        int firstRoundByes = power2 - totalParticipants;

        ArrayList<Match> firstRound = new ArrayList<>();
        for (int i = 0; i < totalParticipants; i += 2) {
            if (firstRoundByes > 0) {
                Match match = new Match(participants.get(i), new Player("Bye"));
                match.playMatch(1,0);
                firstRound.add(match);
                firstRoundByes--;
                i--;
            } else {
                Match match = new Match(participants.get(i), participants.get(i + 1));
                firstRound.add(match);
            }
        }
        matches.add(firstRound);

        int remainingParticipants = firstRound.size();
        while (remainingParticipants > 1) {
            ArrayList<Match> nextRound = new ArrayList<>();
            for (int i = 0; i < remainingParticipants / 2; i++) {
                nextRound.add(new Match());
            }
            matches.add(nextRound);
            remainingParticipants /= 2;
        }

        return matches;
    }

    @Override
    public void updateMatchesForRound(TournamentTree tournamentTree, int round) {
        ArrayList<Participant> winners = tournamentTree.getWinnersForRound(round - 1);
        ArrayList<Match> matches = tournamentTree.getMatchesForRound(round);
        for (int i = 0; i < matches.size(); i++) {
            matches.get(i).setParticipant1(winners.get(i * 2));
            matches.get(i).setParticipant2(winners.get(i * 2 + 1));
        }
    }


    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> matches) {
    }

    @Override public String toString(){
        return "Single Elimination";
    }
}
