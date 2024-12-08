package com.zhaw.it.pm3.tournamentgenerator.persistence;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.domain.Tournament;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;

public class PersistenceTournaments {
    static String filePathJSON = "src/main/resources/tournament.json";
    private static ArrayList<Tournament> currentTournaments = new ArrayList<>();
    public static ArrayList<Tournament> creatorIDtournaments = new ArrayList<>();
    public static Tournament selectedTournament;

    public static void writeTournamentsToJSON() {
        try (Writer writer = new FileWriter(filePathJSON)) {
            Gson gson = new Gson();
            gson.toJson(currentTournaments, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void addTournamentToJSON(Tournament tournament) {
        currentTournaments.add(tournament);
        writeTournamentsToJSON();
    }

    public static void clearTournamentsFromJSON() {
        currentTournaments.clear();
        writeTournamentsToJSON();
    }

    public static void deleteTournamentFromJSON(Tournament tournament) {
        currentTournaments.remove(tournament);
        writeTournamentsToJSON();
    }

    public static void overwriteTournaments(String filepath) {
        try (Reader reader = new FileReader(filepath)) {
            Gson gson = new Gson();
            Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {
            }.getType();
            currentTournaments = gson.fromJson(reader, tournamentListType);
            writeTournamentsToJSON();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static boolean validateAdminCredentials(String username, String password) {
        try (Reader reader = new FileReader(filePathJSON)) {
            Gson gson = new Gson();
            Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {
            }.getType();
            ArrayList<Tournament> allTournaments = gson.fromJson(reader, tournamentListType);
            for (Tournament tournament : allTournaments) {
                String storedUsername = tournament.getConfig().getCreatorId();
                String storedPassword = tournament.getConfig().getPassword();
                if (username.equals(storedUsername) && password.equals(storedPassword)) {
                    selectedTournament = tournament;
                    return true;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return false;
    }


    public static ArrayList<Tournament> findAllTournamentsFromCreatorID(String creatorID) {
        ArrayList<Tournament> creatorIDtournaments = new ArrayList<>();
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filePathJSON)) {
            Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {
            }.getType();
            ArrayList<Tournament> allTournaments = gson.fromJson(reader, tournamentListType);
            for (Tournament tournament : allTournaments) {
                if (tournament.getConfig().getCreatorId() != null && tournament.getConfig().getCreatorId().compareTo(creatorID) == 0) {
                    creatorIDtournaments.add(tournament);
                }
            }
            return creatorIDtournaments;
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        return creatorIDtournaments;
    }

    public static ArrayList<Tournament> findAllTournamentBySameTournamentName(String tournamentName) {
        ArrayList<Tournament> sameTournamentNameTournaments = new ArrayList<>();
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filePathJSON)) {
            Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {
            }.getType();
            ArrayList<Tournament> allTournaments = gson.fromJson(reader, tournamentListType);
            for (Tournament tournament : allTournaments) {
                if (tournament.getConfig().getTournamentName() != null && tournament.getConfig().getTournamentName().equals(tournamentName)) {
                    sameTournamentNameTournaments.add(tournament);
                }
            }
        } catch (IOException e) {
            System.err.println("File not found: " + e.getMessage());
        }
        return sameTournamentNameTournaments;
    }

    public static ArrayList<Tournament> findAllTournamentsFromSameTournamentMode(TournamentMode tournamentMode) {
        ArrayList<Tournament> sameTournamentModeTournaments = new ArrayList<>();
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filePathJSON)) {
            Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {
            }.getType();
            ArrayList<Tournament> allTournaments = gson.fromJson(reader, tournamentListType);
            for (Tournament tournament : allTournaments) {
                if (tournament.getConfig().getTournamentMode() != null && tournament.getConfig().getTournamentMode().equals(tournamentMode)) {
                    sameTournamentModeTournaments.add(tournament);
                }
            }
            return sameTournamentModeTournaments;
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        return sameTournamentModeTournaments;
    }

    public static ArrayList<Tournament> findAllTournamentsFromSameGame(String game) {
        ArrayList<Tournament> sameGameTournaments = new ArrayList<>();
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filePathJSON)) {
            Type tournamentListType = new TypeToken<ArrayList<Tournament>>() {
            }.getType();
            ArrayList<Tournament> allTournaments = gson.fromJson(reader, tournamentListType);
            for (Tournament tournament : allTournaments) {
                if (tournament.getConfig().getGame() != null && tournament.getConfig().getGame().equals(game)) {
                    sameGameTournaments.add(tournament);
                }
            }
            return sameGameTournaments;
        } catch (IOException e) {
            System.out.println("File not found: " + e.getMessage());
        }
        return sameGameTournaments;
    }

    public static void main(String[] args) {
        ArrayList<Team> teams = new ArrayList<>();
        teams.add(new Team("Team 1"));
        teams.add(new Team("Team 2"));
        teams.add(new Team("Team 3"));

        Tournament tournament1 = new Tournament();
        tournament1.getConfig().setTournamentName("Tournament1");
        tournament1.getConfig().setCreatorId("Creator1");
        tournament1.getConfig().setPassword("password1");

        Tournament tournament2 = new Tournament();
        tournament2.getConfig().setTournamentName("Tournament2");
        tournament2.getConfig().setCreatorId("Creator2");
        tournament2.getConfig().setPassword("password2");

        Tournament tournament3 = new Tournament();
        tournament3.getConfig().setTournamentName("Tournament3");
        tournament3.getConfig().setCreatorId("Creator3");
        tournament3.getConfig().setPassword("password3");

        Tournament tournament4 = new Tournament();
        tournament3.getConfig().setTournamentName("Tournament4");
        tournament3.getConfig().setCreatorId("Creator1");
        tournament3.getConfig().setPassword("password1");

        currentTournaments.add(tournament1);
        currentTournaments.add(tournament2);
        currentTournaments.add(tournament3);
        currentTournaments.add(tournament4);

        writeTournamentsToJSON();

        ArrayList<Tournament> tournaments = findAllTournamentBySameTournamentName("Tournament1");

        for (Tournament tournament : tournaments) {
            System.out.println(tournament.getConfig().getTournamentName());
        }
    }
}
