package Persons;

import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TeamTest {

    private Team team;

    @BeforeEach
    void setUp() {
        team = new Team("Team A");
    }

    @Test
    void testGetName() {
        assertEquals("Team A", team.getName());
    }

    @Test
    void testSetName() {
        team.setName("Team B");
        assertEquals("Team B", team.getName());
    }

    @Test
    void testAddPoints() {
        team.addPoints(10);
        assertEquals(10, team.getPoints());
    }

    @Test
    void testGetPoints() {
        assertEquals(0, team.getPoints());
        team.addPoints(5);
        assertEquals(5, team.getPoints());
    }

    @Test
    void testSetPoints() {
        team.setPoints(20);
        assertEquals(20, team.getPoints());
    }
}