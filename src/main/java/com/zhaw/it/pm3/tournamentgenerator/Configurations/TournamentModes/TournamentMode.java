package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;


import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import java.util.ArrayList;

/**
 * Abstract class for the different tournament modes
 */
public abstract class TournamentMode {
    private ArrayList<Game> compatibleGames;
}