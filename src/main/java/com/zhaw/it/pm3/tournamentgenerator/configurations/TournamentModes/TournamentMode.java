package com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;

/**
 * Abstract class for the different tournament modes
 */
public class TournamentMode {
    private String modeName;

    /**
     * Returns the name of the tournament mode.
     *
     * @return The name of the tournament mode.
     */
    public void playNextRound(TournamentTree tournamentTree, int round) {
        // to be implemented by the subclasses
    }

}