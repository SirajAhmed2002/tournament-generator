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
        while(power2 < participants.size()) {
            power2 *= 2;
        }

        int size = participants.size();
        int firstRoundFree = power2 - participants.size();

        int r = 0;
        while (size > 1) {
            ArrayList<Match> round = new ArrayList<>();
            matches.add(round);
            size /= 2;
            if (r == 0) {
                for (int i = 0; i < participants.size() - firstRoundFree; i += 2) {
                    Match match = new Match(participants.get(i), participants.get(i + 1));
                    matches.get(r).add(match);
                }
                r++;
            } else if (r ==1) {
                for (int i = 0; i < size; i++) {
                    if (firstRoundFree > 1) {
                        Match match = new Match(participants.get(participants.size() - firstRoundFree), participants.get(participants.size() - firstRoundFree-1));
                        matches.get(r).add(match);
                        firstRoundFree -=2;
                    } else if (firstRoundFree == 1) {
                        Match match = new Match(participants.get(participants.size() - firstRoundFree), new Player("TBD"));
                        matches.get(r).add(match);
                        firstRoundFree--;
                    } else {
                        Match match = new Match();
                        matches.get(r).add(match);
                    }

                }

                r++;

            } else {
                for (int i = 0; i < size; i++) {
                    Match match = new Match();
                    matches.get(r).add(match);
                }
                r++;
            }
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
}
