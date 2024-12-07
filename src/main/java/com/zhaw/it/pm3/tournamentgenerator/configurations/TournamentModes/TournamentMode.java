package com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;

import java.util.ArrayList;

/**
 * Abstract class for the different tournament modes
 */
public abstract class TournamentMode {
    private String modeName;
    private ArrayList<Game> compatibleGames;

    public String getModeName() {
        return modeName;
    }

    public void playNextRound(TournamentTree tournamentTree, int round) {
        // to be implemented by the subclasses
    }

    public void setModeName(String modeName) {
        this.modeName = modeName;
    }
}