package com.zhaw.it.pm3.tournamentgenerator.Domain;

import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public class TournamentTree {
    private ArrayList<Participant> participants;
    private ArrayList<ArrayList<Match>> matches;

    public TournamentTree(ArrayList<Participant> participants, ArrayList<ArrayList<Match>> matches) {
        this.participants = participants;
        this.matches = matches;
    }

    public TournamentTree() {
        this.participants = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    public ArrayList<Participant> getParticipants() {
        return participants;
    }

    public ArrayList<ArrayList<Match>> getMatches() {
        return matches;
    }

    public void setParticipants(ArrayList<Participant> participants) {
        this.participants = participants;
    }

    public void setMatches(ArrayList<ArrayList<Match>> matches) {
        this.matches = matches;
    }

    public ArrayList<Match> getMatchesForRound(int round) {
        return matches.get(round);
    }

    public ArrayList<Participant> getWinnersForRound(int round) {
        ArrayList<Participant> winners = new ArrayList<>();
        for (Match match : matches.get(round)) {
            if (match.getWinner() != null) {
                winners.add(match.getWinner());
            }
        }
        return winners;
    }

    public ArrayList<Participant> getLosersForRound(int round) {
        ArrayList<Participant> losers = new ArrayList<>();
        for (Match match : matches.get(round)) {
            if (match.getLoser() != null) {
                losers.add(match.getLoser());
            }
        }
        return losers;
    }

    public boolean isRoundFinished(int round) {
        for (Match match : matches.get(round)) {
            if (!match.isPlayed()) {
                return false;
            }
        }
        return true;
    }

    public int getNumberOfRounds() {
        return matches.size();
    }

    public int getNumberOfMatchesForRound(int round) {
        return matches.get(round).size();
    }

    public ArrayList<Participant> getParticipantsForRound(int round) {
        ArrayList<Participant> participants = new ArrayList<>();
        for (Match match : matches.get(round)) {
            participants.add(match.getParticipant1());
            participants.add(match.getParticipant2());
        }
        return participants;
    }

    public ArrayList<Match> getMatchesForParticipant(Participant participant) {
        ArrayList<Match> participantMatches = new ArrayList<>();
        for (ArrayList<Match> round : matches) {
            for (Match match : round) {
                if (match.getParticipant1().equals(participant) || match.getParticipant2().equals(participant)) {
                    participantMatches.add(match);
                }
            }
        }
        return participantMatches;
    }

    public ArrayList<Match> getDrawsForRound(int round) {
        ArrayList<Match> draws = new ArrayList<>();
        for (Match match : matches.get(round)) {
            if (match.isDraw()) {
                draws.add(match);
            }
        }
        return draws;
    }

    @Override
    public String toString() {
        return "TournamentTree{" + ", matches=" + matches + '}';
    }
}