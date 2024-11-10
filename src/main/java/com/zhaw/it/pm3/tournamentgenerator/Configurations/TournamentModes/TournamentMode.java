package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;


import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;

import java.util.ArrayList;

/**
 * Abstract class for the different tournament modes
 */
public abstract class TournamentMode {
    private ArrayList<Game> compatibleGames;
}