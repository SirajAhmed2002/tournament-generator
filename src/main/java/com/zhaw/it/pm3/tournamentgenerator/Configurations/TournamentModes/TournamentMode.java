package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;


import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public interface TournamentMode {
    void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches);
    void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties);
}