package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;


import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

/**
 * Abstract class for the different tournament modes
 */
public abstract class TournamentMode {

    protected ArrayList<Participant> winners = new ArrayList<>();
    protected ArrayList<Participant> losers = new ArrayList<>();
    protected ArrayList<Participant> tie = new ArrayList<>();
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
     * Create matches for the tournament
     * @param participants
     * @param matches
     */

    public void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches) {
        matches.clear();
        for (int i = 0; i < participants.size(); i += 2) {
            if (i + 1 < participants.size()) {
                matches.add(new Match(participants.get(i), participants.get(i + 1)));
            }
        }
    }

    /**
     * Update the match
     * @param match
     * @param participant1Score
     * @param participant2Score
     */

    public void updateMatch(Match match, int participant1Score, int participant2Score) {
        match.setParticipant1Score(participant1Score);
        match.setParticipant2Score(participant2Score);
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
    public ArrayList<Participant> getWinners() {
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