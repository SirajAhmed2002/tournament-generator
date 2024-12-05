//package persistenceTests;
//
//import com.google.gson.Gson;
//import com.google.gson.reflect.TypeToken;
//import com.zhaw.it.pm3.tournamentgenerator.configurations.Config;
//import com.zhaw.it.pm3.tournamentgenerator.domain.Tournament;
//import com.zhaw.it.pm3.tournamentgenerator.Persistence.PersistenceTournaments;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import java.io.IOException;
//import java.io.Reader;
//import java.io.StringReader;
//import java.lang.reflect.Type;
//import java.util.ArrayList;
//
//import static org.junit.jupiter.api.Assertions.assertEquals;
//
//public class PersistenceTournamentsTest {
//
//    @BeforeEach
//    void setUp() {
//        // Clear the currentTournaments list before each test
//        PersistenceTournaments.currentTournaments.clear();
//    }
//
//    @Test
//    void testAddTournamentToJSON() {
//        Tournament tournament = new Tournament();
//        tournament.getConfig().setTournamentName("TestTournament");
//        tournament.getConfig().setCreatorId("TestCreator");
//
//        PersistenceTournaments.addTournamentToJSON(tournament);
//
//        assertEquals(1, PersistenceTournaments.currentTournaments.size());
//        assertEquals("TestTournament", PersistenceTournaments.currentTournaments.get(0).config.getTournamentName());
//    }
//
//    @Test
//    void testFindAllTournamentBySameTournamentName() throws IOException {
//        PersistenceTournaments.clearTournamentsFromJSON();
//
//        // Mock data
//        Tournament tournament1 = new Tournament();
//        tournament1.config = new Config(); // Ensure config is initialized
//        tournament1.config.setTournamentName("Tournament1");
//
//        Tournament tournament2 = new Tournament();
//        tournament2.config = new Config(); // Ensure config is initialized
//        tournament2.config.setTournamentName("Tournament2");
//
//        // Add mock data to currentTournaments
//        PersistenceTournaments.addTournamentToJSON(tournament1);
//        PersistenceTournaments.addTournamentToJSON(tournament2);
//
//        // Call the method under test
//        ArrayList<Tournament> result = PersistenceTournaments.findAllTournamentBySameTournamentName("Tournament1");
//
//        // Verify the result
//        assertEquals(1, result.size());
//        assertEquals("Tournament1", result.get(0).config.getTournamentName());
//    }
//
//    @Test
//    void testDeleteTournamentFromJSON() {
//        Tournament tournament = new Tournament();
//        tournament.config.setTournamentName("ToDelete");
//
//        PersistenceTournaments.currentTournaments.add(tournament);
//        assertEquals(1, PersistenceTournaments.currentTournaments.size());
//
//        PersistenceTournaments.deleteTournamentFromJSON(tournament);
//        assertEquals(0, PersistenceTournaments.currentTournaments.size());
//    }
//
//    @Test
//    void testClearTournamentsFromJSON() {
//        Tournament tournament1 = new Tournament();
//        tournament1.config.setTournamentName("Tournament1");
//
//        Tournament tournament2 = new Tournament();
//        tournament2.config.setTournamentName("Tournament2");
//
//        PersistenceTournaments.addTournamentToJSON(tournament1);
//        PersistenceTournaments.addTournamentToJSON(tournament2);
//
//        assertEquals(2, PersistenceTournaments.currentTournaments.size());
//
//        PersistenceTournaments.clearTournamentsFromJSON();
//        assertEquals(0, PersistenceTournaments.currentTournaments.size());
//    }
//
//    @Test
//    void testFindAllTournamentsFromCreatorID() throws IOException {
//        PersistenceTournaments.clearTournamentsFromJSON();
//
//        Tournament tournament1 = new Tournament();
//        tournament1.config = new Config();
//        tournament1.config.setCreatorId("Creator1");
//
//        Tournament tournament2 = new Tournament();
//        tournament2.config = new Config();
//        tournament2.config.setCreatorId("Creator2");
//
//        PersistenceTournaments.addTournamentToJSON(tournament1);
//        PersistenceTournaments.addTournamentToJSON(tournament2);
//
//        Gson gson = new Gson();
//        Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {}.getType();
//
//        String json = gson.toJson(PersistenceTournaments.currentTournaments);
//        try (Reader reader = new StringReader(json)) {
//            ArrayList<Tournament> allTournaments = gson.fromJson(reader, tournamentListType);
//
//            // Set the currentTournaments list
//            PersistenceTournaments.currentTournaments = allTournaments;
//
//            ArrayList<Tournament> result = PersistenceTournaments.findAllTournamentsFromCreatorID("Creator1");
//
//            assertEquals(1, result.size());
//            assertEquals("Creator1", result.get(0).config.getCreatorId());
//        }
//    }
//}