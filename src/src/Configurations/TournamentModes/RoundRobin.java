package Configurations.TournamentModes;

import Domain.Match;
import Persons.Participant;

import java.util.ArrayList;
import java.util.Comparator;

//merged
public class RoundRobin implements TournamentMode {

    private int numberOfRounds = 0;
    private int numberOfParticipants;

    public RoundRobin(int numberOfParticipants) {
        this.numberOfParticipants = numberOfParticipants;
    }

    @Override
    public void createMatches(ArrayList<Participant> participants, ArrayList<Match> matches) {
        for (int i = 0; i < participants.size(); i++) {
            for (int j = i + 1; j < participants.size(); j++) {
                matches.add(new Match(participants.get(i), participants.get(j)));
            }
            rotateParticipants(participants);
        }
    }

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> parties) {
        rotateParticipants(participants);
        numberOfRounds++;

        if (numberOfRounds < participants.size() - 1) {
            for (int i = 0; i < participants.size(); i++) {
                for (int j = i + 1; j < participants.size(); j++) {
                    parties.add(new Match(participants.get(i), participants.get(j)));
                }
            }
        } else {
            System.out.println("The tournament is over!");
        }
    }

    @Override
    public Participant getWinner(ArrayList<Participant> participants) {
        return participants.stream()
                .max(Comparator.comparingInt(Participant::getPoints))
                .orElse(null);
    }

    @Override
    public String getMatchStatus(ArrayList<Match> matches) {
        if (numberOfRounds < numberOfParticipants - 1) {
            return "The tournament is still ongoing!";
        } else {
            return "The tournament is over!";
        }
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

    private void rotateParticipants(ArrayList<Participant> participants) {
        Participant fixedParticipant = participants.get(0);
        for (int i = 1; i < participants.size(); i++) {
            Participant temp = participants.get(i);
            participants.set(i, participants.get(i + 1));
            participants.set(i + 1, temp);
        }
    }
}
