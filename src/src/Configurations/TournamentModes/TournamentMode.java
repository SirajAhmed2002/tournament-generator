package Configurations.TournamentModes;

import Domain.Match;
import Persons.Participant;

import java.util.ArrayList;

public interface TournamentMode {

    /**
     * Create matches for the tournament
     * @param participants
     * @param matches
     */
    void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches);

    /**
     * Play the next round of the tournament
     * @param participants
     * @param parties
     */
    void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties);

    /**
     * Update the match results
     * @param match, participant1Score, participant2Score
     */
    void updateMatch(Match match, int participant1Score, int participant2Score);

    /**
     * Get the winner of the tournament
     * @param participants
     * @return
     */
    Participant getWinner(ArrayList<Participant> participants);

    /**
     * Get the status of the match
     * @param matches
     * @return
     */
    String getMatchStatus(ArrayList<Match> matches);

    /**
     * Get the match by id
     * @param matches
     * @param matchId
     * @return
     */
    Match getMatchById(ArrayList<Match> matches, int matchId);

    /**
     * Update the match
     * @param match
     * @param participant1Score
     * @param participant2Score
     */
    void updateMatch(Match match, int participant1Score, int participant2Score);

}