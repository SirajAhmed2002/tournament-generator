package com.zhaw.it.pm3.tournamentgenerator.Persistence;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class PersistenceParticipant {

    static String filePathCSV = "src/main/resources/participantList.csv";
    static String filePathJSON = "src/main/resources/participantList.json";
    private static int countID = 1;

    private static ArrayList<String> getLinesFromCSV() {
        try {
            File file = new File(filePathCSV);
            FileReader fileReader = new FileReader(file);
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            String line = "";
            ArrayList<String> lines = new ArrayList<>();
            while ((line = bufferedReader.readLine()) != null) {
                lines.add(line);
            }
            lines.remove(0);
            return lines;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    private static void convertAndWriteCSVtoJSON(ArrayList<String> lines) {
        ArrayList<Player> players = new ArrayList<>();
        for (String line : lines) {
            try {
                String[] parts = line.split(";");
                if (parts.length < 3) {
                    System.out.println("Fehler: Zeile hat nicht genügend Spalten - " + line);
                    continue;
                }

                String id = parts[0];
                String name = parts[1];
                int score = Integer.parseInt(parts[2].trim());

                Player player = new Player(name, Integer.toString(countID));
                player.setPoints(score);
                players.add(player);
                countID++;
            } catch (NumberFormatException e) {
                System.out.println("Fehler beim Konvertieren des Scores in Zeile: " + line + " - " + e.getMessage());
            } catch (Exception e) {
                System.out.println("Allgemeiner Fehler in Zeile: " + line + " - " + e.getMessage());
            }

        }

        try (Writer writer = new FileWriter(filePathJSON)) {
            Gson gson = new Gson();
            gson.toJson(players, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static Player getPlayerFromJSON(String name) {
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filePathJSON)) {
            Type playerListType = new TypeToken<ArrayList<Player>>() {
            }.getType();
            List<Player> players = gson.fromJson(reader, playerListType);
            for (Player player : players) {
                if (player.getName().compareTo(name) == 0) {
                    return player;
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }

    public static void updatePlayerInJSON(String playerName, int newScore) {
        ArrayList<Player> players = readPlayersFromJSON();
        boolean playerFound = false;
        for (Player player : players) {
            if (player.getName().equals(playerName)) {
                player.setPoints(newScore);
                playerFound = true;
                break;
            }
        }

        if (!playerFound) {
            System.out.println("Spieler nicht gefunden: " + playerName);
            return;
        }

        writePlayersToJSON(players);
        System.out.println("Spieler erfolgreich aktualisiert.");
    }

    private static ArrayList<Player> readPlayersFromJSON() {
        Gson gson = new Gson();
        try (Reader reader = new FileReader(filePathJSON)) {
            Type playerListType = new TypeToken<ArrayList<Player>>() {
            }.getType();
            return gson.fromJson(reader, playerListType);
        } catch (IOException e) {
            e.printStackTrace();
        }
        return null;
    }


    private static void writePlayersToJSON(ArrayList<Player> players) {
        try (Writer writer = new FileWriter(filePathJSON)) {
            Gson gson = new Gson();
            gson.toJson(players, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) {
        ArrayList<String> lines = getLinesFromCSV();
        if (lines != null) {
            convertAndWriteCSVtoJSON(lines);
        }

        System.out.println("Get Points: " + getPlayerFromJSON("Stella Muster").getPoints());
        updatePlayerInJSON("Stella Muster", 100);
        System.out.println("Get Points: " + getPlayerFromJSON("Stella Muster").getPoints());
    }
}

