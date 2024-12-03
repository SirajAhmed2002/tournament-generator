package com.zhaw.it.pm3.tournamentgenerator.domain;


import com.zhaw.it.pm3.tournamentgenerator.configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;

import java.util.ArrayList;

import static java.util.Collections.shuffle;

public class TournamentGenerator {
    private final Config config;

    public TournamentGenerator(Config config) {
        this.config = config;
    }

    public TournamentTree createTournamentTree(TournamentMode tournamentMode) {
        return switch (tournamentMode.toString()) {
            case "Single Elimination" -> createSingleEliminationTree();
            case "Double Elimination" -> createDoubleEliminationTree();
            case "RoundRobin" -> createRoundRobinTree();
            case "Swiss" -> createSwissTree();
            default -> null;
        };
    }

    // creates the whole tournament tree for a single elimination tournament with byes if necessary
    private TournamentTree createSingleEliminationTree() {
        TournamentTree tournamentTree = new TournamentTree();
        ArrayList<ArrayList<Match>> matches = new ArrayList<>();
        shuffle(config.getTeams());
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
                match.playMatch(1, 0);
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
//        //TODO: Is not working right for odd number of teams
//        TournamentTree tournamentTreeDoubleElimination = new TournamentTree();
//        TournamentTree winnerBracketTree = this.createSingleEliminationTree();
//        ArrayList<ArrayList<Match>> winnerBracketMatches = winnerBracketTree.getMatches();
//        ArrayList<ArrayList<Match>> loserBracketMatches = new ArrayList<>();
//
//        int numTeams = config.getTeams().size();
//        int totalRounds = winnerBracketMatches.size() - 1;
//
//        for (int round = 0; round < totalRounds; round++) {
//            ArrayList<Match> roundMatches = new ArrayList<>();
//            int numMatches = (int) Math.ceil(numTeams / Math.pow(2, round + 1)); // Calculate matches per round
//
//            for (int i = 0; i < numMatches; i++) {
//                Match match = new Match(new Team("Loser TBD"), new Team("Loser TBD"));
//                if (numMatches % 2 != 0 && i == numMatches - 1) {
//                    match = new Match(new Team("Loser Bye"), new Team("Loser TBD"));
//                }
//                roundMatches.add(match);
//            }
//            loserBracketMatches.add(roundMatches);
//        }
//
//        ArrayList<Match> finalMatch = new ArrayList<>();
//        finalMatch.add(new Match());
//
//        ArrayList<ArrayList<Match>> combinedMatches = new ArrayList<>();
//        for (int i = 0; i < loserBracketMatches.size(); i++) {
//            ArrayList<Match> combinedRound = new ArrayList<>();
//            combinedRound.addAll(winnerBracketMatches.get(i));
//            combinedRound.addAll(loserBracketMatches.get(i));
//            combinedMatches.add(combinedRound);
//        }
//        combinedMatches.add(finalMatch);
//        tournamentTreeDoubleElimination.setParticipants(config.getTeams());
//        tournamentTreeDoubleElimination.setMatches(combinedMatches);
//        return tournamentTreeDoubleElimination;

//    }
        return null;
    }

    private TournamentTree createSwissTree() {
        return null;
    }

    private TournamentTree createRoundRobinTree() {
        return null;
    }

}
