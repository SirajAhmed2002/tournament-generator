package persistenceTests;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.Persistence.PersistenceTournaments;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.Reader;
import java.io.Writer;
import java.lang.reflect.Type;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.*;

class PersistenceTournamentsTest {

    @Mock
    private Gson gson;

    @Mock
    private FileReader fileReader;

    @Mock
    private FileWriter fileWriter;

    private PersistenceTournaments persistenceTournaments;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        persistenceTournaments = new PersistenceTournaments();
    }

    @Test
    void testWriteTournamentsToJSON() throws Exception {
        ArrayList<Tournament> tournaments = new ArrayList<>();
        tournaments.add(new Tournament());
        tournaments.add(new Tournament());

        try (Writer writer = fileWriter) {
            doNothing().when(gson).toJson(tournaments, writer);
            PersistenceTournaments.writeTournamentsToJSON();
            verify(gson, times(1)).toJson(tournaments, writer);
        }
    }

    @Test
    void testGetTournamentFromJSON() throws Exception {
        String tournamentName = "Tournament1";
        ArrayList<Tournament> tournaments = new ArrayList<>();
        Tournament tournament = new Tournament();
        tournament.config.setTournamentName(tournamentName);
        tournaments.add(tournament);

        try (Reader reader = fileReader) {
            Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {}.getType();
            when(gson.fromJson(reader, tournamentListType)).thenReturn(tournaments);

            Tournament result = PersistenceTournaments.findAllTournamentBySameTournamentName(tournamentName).getFirst();
            assertNotNull(result);
            assertEquals(tournamentName, result.config.getTournamentName());
        }
    }

    // Add more tests for other methods as needed


}