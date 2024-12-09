package com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;

/**
 * Abstract class for the different tournament modes
 */
public class TournamentMode {
    private String modeName;

    public void playNextRound(TournamentTree tournamentTree, int round) {
        // to be implemented by the subclasses
    }

}