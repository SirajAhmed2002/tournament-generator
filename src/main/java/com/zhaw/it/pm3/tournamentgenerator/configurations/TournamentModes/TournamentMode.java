package com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.configurations.Games.Game;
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

    public void setModeName(String modeName) {
        this.modeName = modeName;
    }
}