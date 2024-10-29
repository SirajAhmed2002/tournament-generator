package com.zhaw.it.pm3.tournamentgenerator;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.SingleElimination;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Player player1 = new Player("Player1");
        Player player2 = new Player("Player2");
        Player player3 = new Player("Player3");
        Player player4 = new Player("Player4");
        Player player5 = new Player("Player5");
        Player player6 = new Player("Player6");
        Player player7 = new Player("Player7");
        Player player8 = new Player("Player8");
        Player player9 = new Player("Player9");

        ArrayList<Participant> players = new ArrayList<>();
        players.add(player1);
        players.add(player2);
        players.add(player3);
        players.add(player4);
        players.add(player5);
        players.add(player6);
        players.add(player7);
        players.add(player8);
        players.add(player9);

        Tournament tournament = new Tournament("test", new Game("test"),players, new SingleElimination());

        tournament.initTournament();
        System.out.println(tournament.getTournamentTree());
        tournament.getTournamentTree().getMatchesForRound(0).get(0).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(0).get(1).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(0).get(2).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(0).get(3).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(0).get(4).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(0).get(5).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(0).get(6).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(0).get(7).playMatch(1, 0);

        tournament.startNextRound();

        System.out.println(tournament.getTournamentTree());

        tournament.getTournamentTree().getMatchesForRound(1).get(0).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(1).get(1).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(1).get(2).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(1).get(3).playMatch(1, 0);

        tournament.startNextRound();

        System.out.println(tournament.getTournamentTree());

        tournament.getTournamentTree().getMatchesForRound(2).get(0).playMatch(1, 0);
        tournament.getTournamentTree().getMatchesForRound(2).get(1).playMatch(1, 0);

        tournament.startNextRound();

        System.out.println(tournament.getTournamentTree());
    }
}