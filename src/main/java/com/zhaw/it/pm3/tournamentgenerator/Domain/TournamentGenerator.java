package com.zhaw.it.pm3.tournamentgenerator.Domain;


import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;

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

//    public Tournament createTournament() {
//        TournamentTree tournamentTree = new TournamentTree(participants, tournamentMode.createMatches(participants));
//        return new Tournament(name, game, participants);
//    }
    // creates the whole tournament tree for a single elimination tournament with byes if necessary
    public TournamentTree createTournamentSingleElimination() {
        TournamentTree tournamentTree = new TournamentTree();
        ArrayList<ArrayList<Match>> matches = new ArrayList<>();
        int power2 = 2;
        while (power2 < participants.size()) {
            power2 *= 2;
        }
        int totalParticipants = participants.size();
        int firstRoundByes = power2 - totalParticipants;

        ArrayList<Match> firstRound = new ArrayList<>();

        for (int i = 0; i < totalParticipants; i += 2) {
            if (firstRoundByes > 0) {
                Match match = new Match(participants.get(i), new Player("Bye"));
                match.playMatch(1,0);
                firstRound.add(match);
                firstRoundByes--;
                i--;
            } else {
                Match match = new Match(participants.get(i), participants.get(i + 1));
                firstRound.add(match);
            }
        }
        matches.add(firstRound);

        int remainingParticipants = firstRound.size();
        while (remainingParticipants > 1) {
            ArrayList<Match> nextRound = new ArrayList<>();
            for (int i = 0; i < remainingParticipants / 2; i++) {
                nextRound.add(new Match());
            }
            matches.add(nextRound);
            remainingParticipants /= 2;
        }
        tournamentTree.setMatches(matches);
        tournamentTree.setParticipants(participants);
        return tournamentTree;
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
