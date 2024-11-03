package com.zhaw.it.pm3.tournamentgenerator.Domain;


import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;

public class Match {

    private Participant participant1;
    private Participant participant2;
    private int participant1Score;
    private int participant2Score;
    private boolean isPlayed;

    public Match(Participant participant1, Participant participant2) {
        this.participant1 = participant1;
        this.participant2 = participant2;
        this.participant1Score = 0;
        this.participant2Score = 0;
        this.isPlayed = false;
    }

    public Match() {
        this.participant1 = new Player(null, null); // Muss noch geändert werden
        this.participant2 = new Player(null, null); // Muss noch geändert werden
        this.participant1Score = 0;
        this.participant2Score = 0;
        this.isPlayed = false;
    }

    public Participant getParticipant1() {
        return participant1;
    }

    public Participant getParticipant2() {
        return participant2;
    }

    public void setParticipant1(Participant participant1) {
        this.participant1 = participant1;
    }

    public void setParticipant2(Participant participant2) {
        this.participant2 = participant2;
    }

    public int getParticipant1Score() {
        return participant1Score;
    }

    public int getParticipant2Score() {
        return participant2Score;
    }

    public boolean isPlayed() {
        return isPlayed;
    }

    public void setParticipant1Score(int participant1Score) {
        this.participant1Score = participant1Score;
    }


    public void setParticipant2Score(int participant2Score) {
        this.participant2Score = participant2Score;
    }

    public void setPlayed(boolean isPlayed) {
        this.isPlayed = isPlayed;
    }

    public void playMatch(int participant1Score, int participant2Score) {
        this.participant1Score = participant1Score;
        this.participant2Score = participant2Score;
        this.isPlayed = true;
    }

    public Participant getWinner() {
        if (isPlayed) {
            if (participant1Score > participant2Score) {
                return participant1;
            } else {
                return participant2;
            }
        } else {
            return null;
        }
    }

    public Participant getLoser() {
        if (isPlayed) {
            if (participant1Score < participant2Score) {
                return participant1;
            } else {
                return participant2;
            }
        } else {
            return null;
        }
    }

    public boolean isDraw() {
        if (isPlayed) {
            return participant1Score == participant2Score;
        } else {
            return false;
        }
    }

    public String toString() {
        return participant1.getName() + " " + participant1Score + " - " + participant2Score + " " + participant2.getName();
    }

}
