package com.zhaw.it.pm3.tournamentgenerator.Domain;


import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;

import java.util.ArrayList;

public class TournamentGenerator {
    private TournamentMode tournamentMode;
    private ArrayList<Participant> participants;
    private Game game;
    private String name;

    public TournamentGenerator(TournamentMode tournamentMode, ArrayList<Participant> participants) {
        this.tournamentMode = tournamentMode;
        this.participants = participants;
    }

    public Tournament createTournament() {
        TournamentTree tournamentTree = new TournamentTree(participants, tournamentMode.createMatches(participants));
        return new Tournament(name, game, tournamentMode, tournamentTree, participants);
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getName() {
        return this.name;
    }

    public TournamentMode getTournamentMode() {
        return this.tournamentMode;
    }

    public void setTournamentMode(TournamentMode tournamentMode) {
        this.tournamentMode = tournamentMode;
    }

    public void addParticipant(Participant participant) {
        this.participants.add(participant);
    }

    public void removeParticipant(Participant participant) {
        this.participants.remove(participant);
    }

    public ArrayList<Participant> getParticipants() {
        return this.participants;
    }

    public void setParticipants(ArrayList<Participant> participants) {
        this.participants = participants;
    }

    public Game getGame() {
        return this.game;
    }

    public void setGame(Game game) {
        this.game = game;
    }


}
