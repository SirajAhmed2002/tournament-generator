package Configurations.TournamentModes;

import Domain.Match;
import Persons.Participant;

import java.util.ArrayList;

public class KO implements TournamentMode {

//merged
    @Override
    public void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches) {
        matches.clear();
        for (int i = 0; i < participants.size(); i += 2) {
            Match match = new Match(participants.get(i), participants.get(i + 1));
            matches.add(match);
        }
    }

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
        ArrayList<Participant> winners = new ArrayList<>();
        for (Match match : parties) {
            if (match.getParticipant1Score() > match.getParticipant2Score()) {
                winners.add(match.getParticipant1());
            } else {
                winners.add(match.getParticipant2());
            }
        }
        createMatches(winners, parties);
    }

    @Override
    public void updateMatchResults(Match match, int participant1Score, int participant2Score) {
        match.setParticipant1Score(participant1Score);
        match.setParticipant2Score(participant2Score);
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
            status.append(match.getParticipant1().getName()).append(" vs ").append(match.getParticipant2().getName()).append(" - ");
            if (match.getParticipant1Score() == -1 && match.getParticipant2Score() == -1) {
                status.append("Not played yet\n");
            } else {
                status.append(match.getParticipant1Score()).append(" - ").append(match.getParticipant2Score()).append("\n");
            }
        }
        return status.toString();
    }

    @Override
    public Match getMatchById(ArrayList<Match> matches, int matchId) {
        if (matchId < 0 || matchId >= matches.size()) {
            return null;
        } else {
            return matches.get(matchId);
        }
    }

    @Override
    public void updateMatch(Match match, int participant1Score, int participant2Score) {
        match.setParticipant1Score(participant1Score);
        match.setParticipant2Score(participant2Score);
        match.setPlayed(true);
    }
}
