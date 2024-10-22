package Configurations.TournamentMode;

import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.SingleElimination;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentGenerator;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;

public class SingleEliminationTest {
    private TournamentMode mockTournamentMode;
    private ArrayList<Participant> participants;
    private TournamentGenerator tournamentGenerator;
    private Tournament tournament;
    private Participant participant1;
    private Participant participant2;
    private Participant participant3;
    private Participant participant4;
    private Participant participant5;
    private Participant participant6;
    private Participant participant7;
    private Participant participant8;

    @BeforeEach
    public void setUp() {
        mockTournamentMode = new SingleElimination();
        participants = new ArrayList<>();
        participant1 = new Player("Player 1");
        participant2 = new Player("Player 2");
        participant3 = new Player("Player 3");
        participant4 = new Player("Player 4");
        participant5 = new Player("Player 5");
        participant6 = new Player("Player 6");
        participant7 = new Player("Player 7");
        participant8 = new Player("Player 8");


        participants.add(participant1);
        participants.add(participant2);
        participants.add(participant3);
        participants.add(participant4);
        participants.add(participant5);
        participants.add(participant6);
        participants.add(participant7);
        participants.add(participant8);

        tournamentGenerator = new TournamentGenerator(mockTournamentMode, participants);
        tournament = tournamentGenerator.createTournament();
    }

    @Test
    public void testCreateMatches() {
        ArrayList<ArrayList<Match>> matches = tournament.getTournamentTree().getMatches();
        assertEquals(3, tournament.getTournamentTree().getNumberOfRounds());
        assertEquals(4, matches.get(0).size());
        assertEquals(2, matches.get(1).size());
        assertEquals(1, matches.get(2).size());
    }


}
