package Persons;

import com.zhaw.it.pm3.tournamentgenerator.Persons.Administrator;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Persons.UserRights;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AdministratorTest {

    private Administrator admin;
    private Team team1;
    private Team team2;
    private Player player1;
    private Player player2;
    private Match match;

    @BeforeEach
    void setUp() {
        admin = new Administrator("Admin");
        team1 = new Team("Team A");
        team2 = new Team("Team B");
        player1 = new Player("Player 1");
        player2 = new Player("Player 2");

        match = new Match(team1 ,team2 );
    }


    @Test
    void testRegisterParticipant() {
        admin.registerParticipant(player1, team1);
        assertTrue(team1.getTeamMember().contains(player1), "Player 1 should be registered to Team A");
    }

    @Test
    void testChangeMatchResult() {
        match.playMatch(0, 0);
        admin.changeMatchResult(3, 5, match);
        assertTrue(match.isPlayed(), "Match should be marked as played");
        assertEquals(3, match.getTeam1Score(), "Team 1 score should be 3");
        assertEquals(5, match.getTeam2Score(), "Team 2 score should be 5");
    }

    @Test
    void testGetRegisteredPlayer() {
        team1.addPlayer(player1);
        assertEquals(player1, admin.getRegisteredPlayer(team1, player1), "Should retrieve the registered player correctly");
        assertNull(admin.getRegisteredPlayer(team1, player2), "Non-registered player should return null");
    }

    @Test
    void testRemovePlayer() {
        team1.addPlayer(player1);
        admin.removePlayer(player1, team1);
        assertFalse(team1.getTeamMember().contains(player1), "Player 1 should be removed from Team A");
    }

    @Test
    void testMoveParticipant() {
        team1.addPlayer(player1);
        admin.moveParticipant(player1, team1, team2);
        assertFalse(team1.getTeamMember().contains(player1), "Player 1 should be removed from Team A");
        assertTrue(team2.getTeamMember().contains(player1), "Player 1 should be added to Team B");
    }

    @Test
    void testChangePlayerName() {
        admin.changePlayerName(player1, "New Player 1");
        assertEquals("New Player 1", player1.getName(), "Player's name should be changed to 'New Player 1'");
    }
}
