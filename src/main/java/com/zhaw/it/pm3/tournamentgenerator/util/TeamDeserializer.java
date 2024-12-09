package com.zhaw.it.pm3.tournamentgenerator.util;

import com.google.gson.*;
import com.google.gson.reflect.TypeToken;
import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class TeamDeserializer implements JsonDeserializer<Team> {

    @Override
    public Team deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        JsonObject jsonObject = json.getAsJsonObject();

        String name = jsonObject.get("name").getAsString();
        int points = jsonObject.get("points").getAsInt();

        // Deserialize players as ArrayList and convert to ObservableList
        ArrayList<Player> playersList = context.deserialize(jsonObject.get("players"), new TypeToken<ArrayList<Player>>() {}.getType());
        ObservableList<Player> playersObservableList = FXCollections.observableArrayList(playersList);

        // Create Team object and set fields
        Team team = new Team(name);
        team.setPoints(points);
        team.setPlayers(playersObservableList);

        return team;
    }
}
