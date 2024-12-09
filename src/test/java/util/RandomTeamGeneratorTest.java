package util;

import com.zhaw.it.pm3.tournamentgenerator.domain.DataModel;
import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.util.RandomTeamGenerator;
import javafx.collections.ObservableList;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class RandomTeamGeneratorTest {

    private DataModel dataModel;

    @BeforeEach
    public void setUp() {
        dataModel = DataModel.getInstance();
        dataModel.getPlayers().clear();
        dataModel.getTeams().clear();
    }

    @Test
    public void testGenerateTeams() {
        // Arrange
        ObservableList<Player> players = dataModel.getPlayers();
        players.add(new Player("Player 1"));
        players.add(new Player("Player 2"));
        players.add(new Player("Player 3"));
        players.add(new Player("Player 4"));

        // Act
        RandomTeamGenerator.generateTeams(2);

        // Assert
        ObservableList<Team> teams = dataModel.getTeams();
        assertEquals(2, teams.size(), "There should be 2 teams");
        assertTrue(teams.stream().allMatch(team -> team.getPlayers().size() == 2),
                "Each team should have 2 players");
        assertTrue(players.isEmpty(), "The players list should be empty after assignment");
    }

    @Test
    public void testGenerateTeamsWithZeroTeams() {
        // Arrange
        ObservableList<Player> players = dataModel.getPlayers();
        players.add(new Player("Player 1"));
        players.add(new Player("Player 2"));

        // Act
        RandomTeamGenerator.generateTeams(0);

        // Assert
        ObservableList<Team> teams = dataModel.getTeams();
        assertEquals(0, teams.size(), "There should be no teams");
        assertFalse(players.isEmpty(), "Players list should remain unchanged");
    }

    @Test
    public void testGenerateTeamsWithNoPlayers() {
        // Act
        RandomTeamGenerator.generateTeams(2);

        // Assert
        ObservableList<Team> teams = dataModel.getTeams();
        assertEquals(2, teams.size(), "Teams should be created even with no players");
        assertTrue(teams.stream().allMatch(team -> team.getPlayers().isEmpty()),
                "All teams should have no players assigned");
    }

    @Test
    public void testGenerateTeamsWithUnevenPlayers() {
        // Arrange
        ObservableList<Player> players = dataModel.getPlayers();
        players.add(new Player("Player 1"));
        players.add(new Player("Player 2"));
        players.add(new Player("Player 3"));

        // Act
        RandomTeamGenerator.generateTeams(2);

        // Assert
        ObservableList<Team> teams = dataModel.getTeams();
        assertEquals(2, teams.size(), "There should be 2 teams");
        assertEquals(3, teams.stream().mapToInt(team -> team.getPlayers().size()).sum(),
                "All players should be assigned to teams");
        assertTrue(teams.stream().anyMatch(team -> team.getPlayers().size() == 2),
                "One team should have 2 players");
        assertTrue(teams.stream().anyMatch(team -> team.getPlayers().size() == 1),
                "One team should have 1 player");
    }

    @Test
    public void testGenerateTeamsWithMoreTeamsThanPlayers() {
        // Arrange
        ObservableList<Player> players = dataModel.getPlayers();
        players.add(new Player("Player 1"));
        players.add(new Player("Player 2"));

        // Act
        RandomTeamGenerator.generateTeams(5);

        // Assert
        ObservableList<Team> teams = dataModel.getTeams();
        assertEquals(5, teams.size(), "There should be 5 teams");
        assertEquals(2, teams.stream().mapToInt(team -> team.getPlayers().size()).sum(),
                "All players should be assigned to teams");
        assertEquals(3, teams.stream().filter(team -> team.getPlayers().isEmpty()).count(),
                "Three teams should have no players assigned");
    }

    @Test
    public void testGenerateTeamsWithNegativeTeams() {
        // Arrange
        ObservableList<Player> players = dataModel.getPlayers();
        players.add(new Player("Player 1"));
        players.add(new Player("Player 2"));

        // Act
        RandomTeamGenerator.generateTeams(-1);

        // Assert
        ObservableList<Team> teams = dataModel.getTeams();
        assertEquals(0, teams.size(), "Negative number of teams should result in no teams created");
        assertFalse(players.isEmpty(), "Players list should remain unchanged");
    }
}
