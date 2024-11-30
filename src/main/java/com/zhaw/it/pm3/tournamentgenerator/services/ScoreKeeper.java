package com.zhaw.it.pm3.tournamentgenerator.services;

import com.zhaw.it.pm3.tournamentgenerator.persons.Team;

import java.util.ArrayList;
import java.util.HashMap;

public class ScoreKeeper {

    public static ArrayList<Team> allTeams = new ArrayList<>(); //= PersistenceTournaments.selectedTournament.getTournamentTree().getTeams();
    public static HashMap<Team, Integer> ranking = new HashMap<>();

    public ScoreKeeper() {
    }

    public static void sortAndRank() {
        insertionSortTeamsByScore();
        rankTeamsByScore();
    }

    public static HashMap<Team, Integer> getTop3Teams() {
        HashMap<Team, Integer> top3Teams = new HashMap<>();
        int currentRank = 1;

        for (Team team : ranking.keySet()) {
            if (ranking.get(team) <= 3) {
                top3Teams.put(team, ranking.get(team));
            } else {
                break;
            }
        }
        return top3Teams;
    }

    private static void insertionSortTeamsByScore() {
        for (int currentUnsortedIndex = 1; currentUnsortedIndex < allTeams.size(); currentUnsortedIndex++) {
            Team toInsertTeam = allTeams.get(currentUnsortedIndex);
            int currentSortedIndex;
            for (currentSortedIndex = currentUnsortedIndex; (currentSortedIndex > 0) && (allTeams.get(currentSortedIndex - 1).getPoints() < toInsertTeam.getPoints()); currentSortedIndex--) {
                allTeams.set(currentSortedIndex, allTeams.get(currentSortedIndex - 1));
            }
            allTeams.set(currentSortedIndex, toInsertTeam);
        }
    }

    private static void rankTeamsByScore() {
        ranking.clear();
        int rankNumber = 1;
        boolean isSameRank = false;
        ranking.put(allTeams.get(0), rankNumber);
        for (int index = 1; index < allTeams.size(); index++) {
            while ((index < allTeams.size() - 1) && (allTeams.get(index - 1).getPoints() == allTeams.get(index).getPoints())) {
                ranking.put(allTeams.get(index++), rankNumber);
                isSameRank = true;
            }
            if(isSameRank){
                rankNumber++;
                isSameRank = false;
            }
            ranking.put(allTeams.get(index), rankNumber++);
        }
    }


}
