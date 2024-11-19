package com.zhaw.it.pm3.tournamentgenerator.domain;


import com.zhaw.it.pm3.tournamentgenerator.persons.Team;

public class Match {

    private Team team1;
    private Team team2;
    private int team1Score;
    private int team2Score;
    private boolean isPlayed;
    private Match nextMatch;

    public Match(Team participant1, Team participant2) {
        this.team1 = participant1;
        this.team2 = participant2;
        this.team1Score = 0;
        this.team2Score = 0;
        this.isPlayed = false;
    }

    public Match() {
        this.team1 = new Team("TBD"); // Muss noch geändert werden
        this.team2 = new Team("TBD"); // Muss noch geändert werden
        this.team1Score = 0;
        this.team2Score = 0;
        this.isPlayed = false;
    }

    public Team getTeam1() {
        return team1;
    }

    public Team getTeam2() {
        return team2;
    }

    public void setTeam1(Team team1) {
        this.team1 = team1;
    }

    public void setTeam2(Team team2) {
        this.team2 = team2;
    }

    public int getTeam1Score() {
        return team1Score;
    }

    public int getTeam2Score() {
        return team2Score;
    }

    public boolean isPlayed() {
        return isPlayed;
    }

    public void setTeam1Score(int team1Score) {
        this.team1Score = team1Score;
    }


    public void setTeam2Score(int team2Score) {
        this.team2Score = team2Score;
    }

    public void setPlayed(boolean isPlayed) {
        this.isPlayed = isPlayed;
    }

    public void playMatch(int participant1Score, int participant2Score) {
        this.team1Score = participant1Score;
        this.team2Score = participant2Score;
        this.isPlayed = true;
    }

    public Team getWinner() {
        if (isPlayed) {
            if (team1Score > team2Score) {
                return team1;
            } else {
                return team2;
            }
        } else {
            return null;
        }
    }

    public Team getLoser() {
        if (isPlayed) {
            if (team1Score < team2Score) {
                return team1;
            } else {
                return team2;
            }
        } else {
            return null;
        }
    }

    public boolean isDraw() {
        if (isPlayed) {
            return team1Score == team2Score;
        } else {
            return false;
        }
    }

    public String toString() {
        return team1.getName() + " " + team1Score + " - " + team2Score + " " + team2.getName();
    }

    public Match getNextMatch() {
        return nextMatch;
    }

    public void setNextMatch(Match nextMatch) {
        this.nextMatch = nextMatch;
    }
}
