package com.zhaw.it.pm3.tournamentgenerator.domain;

import com.zhaw.it.pm3.tournamentgenerator.persons.Team;

import java.util.ArrayList;

public class TournamentTree {
    private ArrayList<Team> participants;
    private ArrayList<ArrayList<Match>> matches;

    public TournamentTree(ArrayList<Team> participants, ArrayList<ArrayList<Match>> matches) {
        this.participants = participants;
        this.matches = matches;
    }

    public TournamentTree() {
        this.participants = new ArrayList<>();
        this.matches = new ArrayList<>();
    }

    public ArrayList<Team> getTeams() {
        return participants;
    }

    public ArrayList<ArrayList<Match>> getMatches() {
        return matches;
    }

    public void setParticipants(ArrayList<Team> participants) {
        this.participants = participants;
    }

    public void setMatches(ArrayList<ArrayList<Match>> matches) {
        this.matches = matches;
    }

    public ArrayList<Match> getMatchesForRound(int round) {
        return matches.get(round);
    }

    public ArrayList<Team> getWinnersForRound(int round) {
        ArrayList<Team> winners = new ArrayList<>();
        for (Match match : matches.get(round)) {
            if (match.getWinner() != null) {
                winners.add(match.getWinner());
            }
        }
        return winners;
    }

    public ArrayList<Team> getLosersForRound(int round) {
        ArrayList<Team> losers = new ArrayList<>();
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

    public ArrayList<Team> getParticipantsForRound(int round) {
        ArrayList<Team> participants = new ArrayList<>();
        for (Match match : matches.get(round)) {
            participants.add(match.getTeam1());
            participants.add(match.getTeam2());
        }
        return participants;
    }

    public ArrayList<Match> getMatchesForParticipant(Team participant) {
        ArrayList<Match> participantMatches = new ArrayList<>();
        for (ArrayList<Match> round : matches) {
            for (Match match : round) {
                if (match.getTeam1().equals(participant) || match.getTeam2().equals(participant)) {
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