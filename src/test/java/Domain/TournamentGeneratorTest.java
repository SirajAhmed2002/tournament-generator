//package Domain;
//
//import com.zhaw.it.pm3.tournamentgenerator.Configurations.Games.Game;
//import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
//import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;
//import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
//import com.zhaw.it.pm3.tournamentgenerator.Domain.TournamentGenerator;
//import com.zhaw.it.pm3.tournamentgenerator.Persons.Participant;
//import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import static org.mockito.Mockito.*;
//import static org.junit.jupiter.api.Assertions.*;
//
//import java.util.ArrayList;
//
//public class TournamentGeneratorTest {
//
//    private TournamentMode mockTournamentMode;
//    private ArrayList<Participant> participants;
//    private TournamentGenerator tournamentGenerator;
//    private Participant participant1;
//    private Participant participant2;
//
//    @BeforeEach
//    public void setUp() {
//        mockTournamentMode = mock(TournamentMode.class);
//        participants = new ArrayList<>();
//        participant1 = new Player("Player 1");
//        participant2 = new Player("Player 2");
//
//        participants.add(participant1);
//        participants.add(participant2);
//
//        tournamentGenerator = new TournamentGenerator(mockTournamentMode, participants);
//    }
//
//    @Test
//    public void testCreateTournament() {
//        ArrayList<ArrayList<Match>> mockMatches = new ArrayList<>();
//        when(mockTournamentMode.createMatches(participants)).thenReturn(mockMatches);
//
//        Tournament tournament = tournamentGenerator.createTournament();
//
//        assertNotNull(tournament);
//        assertEquals(participants, tournament.getParticipants());
//        assertEquals(mockTournamentMode, tournament.getTournamentMode());
//        assertNotNull(tournament.getTournamentTree());
//
//        verify(mockTournamentMode).createMatches(participants);
//    }

//    @Test
//    public void testAddParticipant() {
//        Participant newParticipant = new Player("Player 3");
//
//        tournamentGenerator.addParticipant(newParticipant);
//
//        assertTrue(tournamentGenerator.getParticipants().contains(newParticipant));
//        assertEquals(3, tournamentGenerator.getParticipants().size());
//    }
//
//    @Test
//    public void testRemoveParticipant() {
//        tournamentGenerator.removeParticipant(participant1);
//
//        assertFalse(tournamentGenerator.getParticipants().contains(participant1));
//        assertEquals(1, tournamentGenerator.getParticipants().size());
//    }
//
//    @Test
//    public void testSetAndGetParticipants() {
//        ArrayList<Participant> newParticipants = new ArrayList<>();
//        newParticipants.add(new Player("Player 3"));
//        newParticipants.add(new Player("Player 4"));
//
//        tournamentGenerator.setParticipants(newParticipants);
//
//        assertEquals(newParticipants, tournamentGenerator.getParticipants());
//    }
//
//    @Test
//    public void testSetAndGetTournamentMode() {
//        TournamentMode newMode = mock(TournamentMode.class);
//
//        tournamentGenerator.setTournamentMode(newMode);
//
//        assertEquals(newMode, tournamentGenerator.getTournamentMode());
//    }
//
//    @Test
//    public void testSetAndGetGame() {
//        Game mockGame = mock(Game.class);
//
//        tournamentGenerator.setGame(mockGame);
//
//        assertEquals(mockGame, tournamentGenerator.getGame());
//    }
//}
