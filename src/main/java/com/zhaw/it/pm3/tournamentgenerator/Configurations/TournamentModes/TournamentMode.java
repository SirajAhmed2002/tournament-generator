package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;


import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public interface TournamentMode {
    ArrayList<ArrayList<Match>> createMatches(ArrayList<Participant> participants);

    void updateMatchesForRound(TournamentTree tournamentTree, int round);

    void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties);
}