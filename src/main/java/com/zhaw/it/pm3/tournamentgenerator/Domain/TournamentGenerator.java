package com.zhaw.it.pm3.tournamentgenerator.Domain;


import com.zhaw.it.pm3.tournamentgenerator.Configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;

import java.util.ArrayList;

public class TournamentGenerator {
    private final Config config;

    public TournamentGenerator(Config config) {
        this.config = config;
    }

    public TournamentTree createTournamentTree(TournamentMode tournamentMode) {
        switch(tournamentMode.toString()){
            case "SingleElimination": return createSingleEliminationTree();

            case "DoubleElimination": return createDoubleEliminationTree();

            case "RoundRobin": return createRoundRobinTree();

            case "Swiss": return createSwissTree();

            default: return null;
        }
    }

    // creates the whole tournament tree for a single elimination tournament with byes if necessary
    private TournamentTree createSingleEliminationTree() {
        TournamentTree tournamentTree = new TournamentTree();
        ArrayList<ArrayList<Match>> matches = new ArrayList<>();
        int power2 = 2;
        while (power2 < config.getTeams().size()) {
            power2 *= 2;
        }
        int totalParticipants = config.getTeams().size();
        int firstRoundByes = power2 - totalParticipants;

        ArrayList<Match> firstRound = new ArrayList<>();

        for (int i = 0; i < totalParticipants; i += 2) {
            if (firstRoundByes > 0) {
                Match match = new Match(config.getTeams().get(i), new Team("Bye"));
                match.playMatch(1,0);
                firstRound.add(match);
                firstRoundByes--;
                i--;
            } else {
                Match match = new Match(config.getTeams().get(i), config.getTeams().get(i + 1));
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
        tournamentTree.setParticipants(config.getTeams());
        return tournamentTree;
    }

    private TournamentTree createDoubleEliminationTree() {
        return null;
    }

    private TournamentTree createSwissTree() {
        return null;
    }

    private TournamentTree createRoundRobinTree() {
        return null;
    }

    }
