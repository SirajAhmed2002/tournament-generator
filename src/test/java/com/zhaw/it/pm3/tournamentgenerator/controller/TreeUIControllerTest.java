package com.zhaw.it.pm3.tournamentgenerator.controller;
import com.zhaw.it.pm3.tournamentgenerator.domain.Match;
import com.zhaw.it.pm3.tournamentgenerator.domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.domain.TournamentTree;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import javafx.application.Platform;
import javafx.scene.layout.Pane;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.assertNotNull;

public class TreeUIControllerTest {

    private TreeUIController treeUIController;

    @BeforeAll
    public static void initToolkit() throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(1);
        Platform.startup(latch::countDown);
        latch.await();
    }

    @BeforeEach
    public void setUp() {
        treeUIController = new TreeUIController();
        treeUIController.setTournamentPane(new Pane());
    }

    @Test
    public void testSetTournament() {
        Tournament mockTournament = createMockTournament();
        treeUIController.setTournament(mockTournament);

        assertNotNull(treeUIController.getTournamentPane().getChildren());
    }

    private Tournament createMockTournament() {
        Tournament mockTournament = new Tournament();
        TournamentTree mockTree = new TournamentTree();

        Team team1 = new Team("Team 1");
        Team team2 = new Team("Team 2");
        Team team3 = new Team("Team 3");
        Team team4 = new Team("Team 4");

        Match match1 = new Match(team1, team2);
        Match match2 = new Match(team3, team4);
        Match finalMatch = new Match();

        match1.setNextMatch(finalMatch);
        match2.setNextMatch(finalMatch);

        ArrayList<Match> firstRound = new ArrayList<>();
        firstRound.add(match1);
        firstRound.add(match2);

        ArrayList<Match> finalRound = new ArrayList<>();
        finalRound.add(finalMatch);

        ArrayList<ArrayList<Match>> rounds = new ArrayList<>();
        rounds.add(firstRound);
        rounds.add(finalRound);

        mockTree.setMatches(rounds);
        mockTournament.setTournamentTree(mockTree);

        return mockTournament;
    }
}