package com.zhaw.it.pm3.tournamentgenerator.persistence;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.zhaw.it.pm3.tournamentgenerator.configurations.Config;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.TournamentMode;
import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import com.zhaw.it.pm3.tournamentgenerator.util.ObservableListTypeAdapter;
import com.zhaw.it.pm3.tournamentgenerator.util.TeamDeserializer;
import com.zhaw.it.pm3.tournamentgenerator.util.TournamentModeDeserializer;
import com.zhaw.it.pm3.tournamentgenerator.util.TournamentModeSerializer;
import javafx.collections.ObservableList;

import java.io.*;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;


public class PersistenceTournaments {
    private static String filePathJSON = "src/main/resources/tournament.json";
    private static Gson gson = new Gson();

    public static ArrayList<Config> loadConfigs() throws FileNotFoundException {
        File file = new File(filePathJSON);
        if (!file.exists()) {
            return new ArrayList<>();
        }
        Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(TournamentMode.class, new TournamentModeSerializer()).registerTypeAdapter(new TypeToken<ObservableList<Player>>() {
        }.getType(), new ObservableListTypeAdapter()).registerTypeAdapter(TournamentMode.class, new TournamentModeDeserializer()).registerTypeAdapter(Team.class, new TeamDeserializer()).create();

        try (FileReader reader = new FileReader(file)) {
            Type userListType = new TypeToken<List<Config>>() {
            }.getType();
            ArrayList<Config> configs = gson.fromJson(reader, userListType);
            return configs != null ? configs : new ArrayList<>();
        } catch (IOException e) {
            e.printStackTrace();
            return new ArrayList<>();
        }
    }

    public static void saveConfig(ArrayList<Config> config) {
        Gson gson = new GsonBuilder().setPrettyPrinting().registerTypeAdapter(TournamentMode.class, new TournamentModeSerializer()).registerTypeAdapter(new TypeToken<ObservableList<Player>>() {
        }.getType(), new ObservableListTypeAdapter()).registerTypeAdapter(TournamentMode.class, new TournamentModeDeserializer()).registerTypeAdapter(Team.class, new TeamDeserializer()).create();
        try (FileWriter writer = new FileWriter(filePathJSON)) {
            gson.toJson(config, writer);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void addConfig(Config config) throws FileNotFoundException {
        ArrayList<Config> configs = loadConfigs();
        configs.add(config);
        saveConfig(configs);
    }
}