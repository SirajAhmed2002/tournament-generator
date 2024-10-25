package com.zhaw.it.pm3.tournamentgenerator.Domain;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public class TournamentTree {
    private ArrayList<Participant> participants;
    private ArrayList<Match> matches;
    private final TournamentMode tournamentMode;

    public TournamentTree(ArrayList<Participant> participants, TournamentMode tournamentMode) {
        this.participants = participants;
        this.matches = new ArrayList<>();
        this.tournamentMode = tournamentMode;
        tournamentMode.createMatches(participants, matches);
    }

    public ArrayList<Participant> getParticipants() {
        return participants;
    }

    public ArrayList<Match> getMatches() {
        return matches;
    }

    public void setParticipants(ArrayList<Participant> participants) {
        this.participants = participants;
    }

    public void setMatches(ArrayList<Match> matches) {
        this.matches = matches;
    }

    public void play() {
        for (Match match : matches) {
            match.playMatch();
        }
    }

    public void playNextRound() {
        tournamentMode.playNextRound(participants, matches);
    }

    @Override
    public String toString() {
        return "TournamentTree{" +
                "participants=" + participants +
                ", matches=" + matches +
                '}';
    }
}