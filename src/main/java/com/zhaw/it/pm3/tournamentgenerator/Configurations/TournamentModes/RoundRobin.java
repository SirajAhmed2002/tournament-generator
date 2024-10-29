package com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import java.util.ArrayList;
import java.util.List;

public class RoundRobin extends TournamentMode {

    private int numberOfRounds = 0;
    private ArrayList<Participant> currentWinners = new ArrayList<>();
    private ArrayList<Match> currentWinnerMatches = new ArrayList<>();

    public RoundRobin() {
        this.numberOfRounds = 0;
    }

    @Override
    public void playNextRound(ArrayList<Participant> participants, ArrayList<Match> matches) {
        numberOfRounds++;
        rotateParticipants(participants);
        matches.clear(); // Clear previous round matches

        if (numberOfRounds <= participants.size() - 1) {
            createMatches(participants, matches);
            updateWinners(matches);
        } else {
            System.out.println("Round Robin tournament is finished");
        }
    }

    @Override
    public Match getMatchById(ArrayList<Match> matches, int matchId) {
        return matches.get(matchId);
    }

    public ArrayList<Participant> getWinners() {
        return currentWinners;
    }

    public ArrayList<Match> getMatchesWinners() {
        return currentWinnerMatches;
    }

    private void rotateParticipants(ArrayList<Participant> participants) {
        if (participants.size() <= 1) return;

        Participant first = participants.remove(1);
        participants.add(first);
    }

    private void updateWinners(ArrayList<Match> matches) {
        currentWinners.clear();
        currentWinnerMatches.clear();

        for (Match match : matches) {
            Participant winner;
            if (match.getParticipant1Score() > match.getParticipant2Score()) {
                winner = match.getParticipant1();
            } else {
                winner = match.getParticipant2();
            }
            currentWinners.add(winner);
            currentWinnerMatches.add(match);
        }
    }
}
