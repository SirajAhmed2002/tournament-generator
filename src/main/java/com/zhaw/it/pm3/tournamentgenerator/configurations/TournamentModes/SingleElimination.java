package com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;

import java.util.ArrayList;

public class SingleElimination extends TournamentMode {

    @Override
    public void playNextRound(TournamentTree tournamentTree, int round) {
        ArrayList<Team> winners = tournamentTree.getWinnersForRound(round - 1);
        ArrayList<Match> matches = tournamentTree.getMatchesForRound(round);
        for (int i = 0; i < matches.size(); i++) {
            matches.get(i).setTeam1(winners.get(i * 2));
            matches.get(i).setTeam2(winners.get(i * 2 + 1));
        }
    }

    @Override public String toString(){
        return "Single Elimination";
    }
}
