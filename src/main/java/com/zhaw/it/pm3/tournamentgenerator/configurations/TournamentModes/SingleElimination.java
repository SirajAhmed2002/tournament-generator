package com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;

import java.util.ArrayList;

public class SingleElimination extends TournamentMode {

    @Override public String toString(){
        return "Single Elimination";
    }
}
