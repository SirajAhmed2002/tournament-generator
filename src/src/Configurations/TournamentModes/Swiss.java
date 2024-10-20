package Configurations.TournamentModes;

import Domain.Match;
import Persons.Participant;

import java.util.ArrayList;

public class Swiss implements TournamentMode {


    @Override
    public void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches) {
        //TODO: Better to add to TournamentMode interface --> double Code
    }

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
        //TODO: implement method
    }

    @Override
    public Participant getWinner(ArrayList<Participant> participants) {
        //TODO: implement method
        return null;
    }

    @Override
    public String getMatchStatus(ArrayList<Match> matches) {
        StringBuilder status = new StringBuilder();
        for (Match match : matches) {
            status.append(match.toString()).append("\n");
        }
        return status.toString();
    }

    @Override
    public Match getMatchById(ArrayList<Match> matches, int matchId) {
        //TODO: Better to add to TournamentMode interface --> double Code
        return null;
    }

    @Override
    public void updateMatch(Match match, int participant1Score, int participant2Score) {
        //TODO: Better to add to TournamentMode interface --> double Code
    }
}
