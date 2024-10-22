import Domain.Tournament;
import Configurations.Games.Game;
import Persons.Participant;
import Persons.Player;
import Configurations.TournamentModes.SingleElimination;

import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        Player player1 = new Player("Player 1");
        Player player2 = new Player("Player 2");
        Player player3 = new Player("Player 3");
        Player player4 = new Player("Player 4");

        ArrayList<Participant> players = new ArrayList<>();
        players.add(player1);
        players.add(player2);
        players.add(player3);
        players.add(player4);


//        Team team1 = new Team("Team 1");
//        Team team2 = new Team("Team 2");
//        team1.addPlayer(player1);
//        team1.addPlayer(player2);
//        team2.addPlayer(player3);
//        team2.addPlayer(player4);

//        ArrayList<Participant> teams = new ArrayList<>();
//        teams.add(team1);
//        teams.add(team2);

        Tournament tournament = new Tournament("Tournament 1", new Game("Game 1"));
        tournament.createTournament(players, new SingleElimination());

        System.out.println(tournament.getTournamentTree().toString());

        tournament.playNextRound();

        System.out.println(tournament.getTournamentTree().toString());
    }
}