package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;



import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public class DoubleElimination implements TournamentMode {

    public ArrayList<ArrayList<Match>> createMatches(ArrayList<Participant> participants) {
        return null;
    }

    @Override
    public void updateMatchesForRound(TournamentTree tournamentTree, int round) {

    }

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {

    }

    @Override public String toString(){
        return "DoubleElimination";
    }
}
