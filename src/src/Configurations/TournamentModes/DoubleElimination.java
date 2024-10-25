package Configurations.TournamentModes;

import Domain.Match;
import Persons.Participant;

import java.util.ArrayList;

//merged
public class DoubleElimination implements TournamentMode {
    //better add to TournamentMode --> double Code
    @Override
    public void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches) {
        matches.clear();
        for (int i = 0; i < participants.size(); i += 2) {
            if (i + 1 < participants.size()) {
                matches.add(new Match(participants.get(i), participants.get(i + 1)));
            }
        }
    }

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
        ArrayList<Participant> winners = new ArrayList<>();
        ArrayList<Participant> losers = new ArrayList<>();
        for (Match match : parties) {
            if (!match.isPlayed()) {
                match.playMatch();
            }
            winners.add(match.getWinner());
            losers.add(match.getLoser());
        }
        createMatches(winners, parties);
        createMatches(losers, parties);
    }

    @Override
    public Participant getWinner(ArrayList<Participant> participants) {
        //TODO: Implement this method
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

    //better add to TournamentMode --> double Code
    @Override
    public Match getMatchById(ArrayList<Match> matches, int matchId) {
        if (matchId >= 0 && matchId < matches.size()) {
            return matches.get(matchId);
        }
        return null;
    }

    //better add to TournamentMode --> double Code
    @Override
    public void updateMatch(Match match, int participant1Score, int participant2Score) {
        match.setParticipant1Score(participant1Score);
        match.setParticipant2Score(participant2Score);
        match.setPlayed(true);
    }
}
