package com.zhaw.it.pm3.tournamentgenerator.Persistence;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.zhaw.it.pm3.tournamentgenerator.Configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Team;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class PersistenceTournaments {
    static String filePathJSON = "src/main/resources/tournament.json";
    public static ArrayList<Tournament> tournaments = new ArrayList<>();

    private static Tournament getTournamentFromJSON(String tournamentName) {
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filePathJSON)) {
            Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {}.getType();
            ArrayList<Tournament> tournaments = gson.fromJson(reader, tournamentListType);
            for (Tournament tournament : tournaments) {
                if (tournament.getName().compareTo(tournamentName) == 0) {
                    return tournament;
                }
            }
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        return null;
    }

    private static void writeTournamentsToJSON(ArrayList<Tournament> tournaments) {
        try (Writer writer = new FileWriter(filePathJSON)) {
            Gson gson = new Gson();
            gson.toJson(tournaments, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        ArrayList<Team> teams = new ArrayList<>();
        teams.add(new Team("Team 1"));
        teams.add(new Team("Team 2"));
        teams.add(new Team("Team 3"));
        TournamentMode tournamentMode = new TournamentMode(){};

        Tournament tournament1 = new Tournament();

        Tournament tournament2 = new Tournament();

        tournaments.add(tournament1);
        tournaments.add(tournament2);

        writeTournamentsToJSON(tournaments);

        Tournament tournament = getTournamentFromJSON("Tournament2");

        System.out.println(tournament.getName());
    }
}
