package com.zhaw.it.pm3.tournamentgenerator.util;

import com.zhaw.it.pm3.tournamentgenerator.domain.DataModel;
import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.Collections;

public class RandomTeamGenerator {

    /**
     * Generates random teams based on the specified number of teams
     * and assigns all available players randomly to those teams.
     *
     * @param numberOfTeams The number of teams to generate.
     */
    public static void generateTeams(int numberOfTeams) {
        DataModel dataModel = DataModel.getInstance();
        ObservableList<Player> players = FXCollections.observableArrayList(dataModel.getPlayers());
        ObservableList<Team> teams = dataModel.getTeams();

        if (players.isEmpty() || numberOfTeams <= 0) {
            // No players to assign or invalid number of teams
            return;
        }

        // Clear existing teams
        teams.clear();

        // Shuffle the list of players
        Collections.shuffle(players);

        // Initialize teams
        for (int i = 1; i <= numberOfTeams; i++) {
            Team team = new Team("Team " + i);
            teams.add(team);
        }

        // Assign players to teams in a round-robin fashion
        int teamIndex = 0;
        for (Player player : players) {
            teams.get(teamIndex).getPlayers().add(player);
            teamIndex = (teamIndex + 1) % numberOfTeams;
        }

        // Clear available players since they've been assigned to teams
        dataModel.getPlayers().clear();
    }
}
