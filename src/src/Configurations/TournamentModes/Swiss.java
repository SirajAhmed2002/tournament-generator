package Configurations.TournamentModes;

import Domain.Match;
import Persons.Participant;

import java.util.ArrayList;
import java.util.Comparator;

//merged
public class Swiss implements TournamentMode {

    private ArrayList<Participant> winners = new ArrayList<>();
    private ArrayList<Participant> losers = new ArrayList<>();
    private ArrayList<Participant> tie = new ArrayList<>();

    @Override
    public void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches) {
        //Sort participants by highest points to lowest points
        participants.sort(Comparator.comparingInt(Participant::getPoints).reversed());

        // middle index
        int middleIndex = participants.size() / 2;

        // create matches
        if (participants.size() % 2 != 0) {
            Match byeMatch = new Match(participants.get(participants.size() - 1), participants.get(participants.size() - 1));
            matches.add(byeMatch);
        }

        for (int i = 0; i < middleIndex; i++) {
            Match match = new Match(participants.get(i), participants.get(i + middleIndex));
            matches.add(match);
        }
    }

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
        for (Match match : parties) {
            if (match.getParticipant1Score() == match.getParticipant2Score()) {
                updateMatch(match, match.getParticipant1Score(), match.getParticipant2Score() + 0);
                tie.add(match.getParticipant1());
                tie.add(match.getParticipant2());
            } else if (match.getParticipant1Score() > match.getParticipant2Score()) {
                updateMatch(match, match.getParticipant1Score() + 1, match.getParticipant2Score());
                winners.add(match.getParticipant1());
                losers.add(match.getParticipant2());
            } else {
                updateMatch(match, match.getParticipant1Score(), match.getParticipant2Score() + 1);
                winners.add(match.getParticipant2());
                losers.add(match.getParticipant1());
            }
        }
        // create matches for winners
        createMatches(winners, parties);
        //create matches for losers
        createMatches(losers, parties);
        //create matches for tie
        createMatches(tie, parties);
    }

    @Override
    public Participant getWinner(ArrayList<Participant> participants) {
        return participants.stream()
                .max(Comparator.comparingInt(Participant::getPoints))
                .orElse(null);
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
        return matches.get(matchId);
    }

    @Override
    public void updateMatch(Match match, int participant1Score, int participant2Score) {
        match.setParticipant1Score(participant1Score);
        match.setParticipant2Score(participant2Score);
    }

    private void afterNumberOfRoundSingleElimination(ArrayList<Participant> participants, ArrayList<Match> matches, int numberOfRounds) {
        KO koMode = new KO();
        koMode.playNextRound(participants, matches);
    }
}
