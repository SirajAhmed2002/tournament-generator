package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;


import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;

import java.util.ArrayList;

/**
 * Abstract class for the different tournament modes
 */
public abstract class TournamentMode {

    protected ArrayList<Team> winners = new ArrayList<>();
    protected ArrayList<Team> losers = new ArrayList<>();
    protected ArrayList<Team> tie = new ArrayList<>();
    protected ArrayList<Match> matchesWinners = new ArrayList<>();
    protected ArrayList<Match> matchesLosers = new ArrayList<>();
    protected ArrayList<Match> matchesTie = new ArrayList<>();

    /**
     * Play the next round of the tournament
     *
     *
     *
     */
    public  void playNextRound(TournamentTree tournamentTree, int round) {
    }

    /**
     * Update the match
     * @param match
     * @param participant1Score
     * @param participant2Score
     */

    public void updateMatch(Match match, int participant1Score, int participant2Score) {
        match.setTeam1Score(participant1Score);
        match.setTeam2Score(participant2Score);
        match.setPlayed(true);
    }

    /**
     * Get the match by id
     * @param matches
     * @param matchId
     * @return
     */
    public Match getMatchById(ArrayList<Match> matches, int matchId) {
        if (matchId < 0 || matchId >= matches.size()) {
            return null;
        } else {
            return matches.get(matchId);
        }
    }

    /**
     * Get the winner of the tournament
     * @param -
     * @return list of winners
     */
    public ArrayList<Team> getWinners() {
        return winners;
    }

    /**
     * Get the matches of the winners
     * @param -
     * @return list of matches
     */
    public ArrayList<Match> getMatchesWinners() {
        return matchesWinners;
    }

}