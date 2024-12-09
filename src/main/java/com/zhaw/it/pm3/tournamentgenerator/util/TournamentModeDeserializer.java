package com.zhaw.it.pm3.tournamentgenerator.util;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.RoundRobin;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.SingleElimination;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.Swiss;
import com.zhaw.it.pm3.tournamentgenerator.configurations.TournamentModes.TournamentMode;

import java.lang.reflect.Type;

public class TournamentModeDeserializer implements JsonDeserializer<TournamentMode> {

    @Override
    public TournamentMode deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) throws JsonParseException {
        String mode = json.getAsString();

        return switch (mode) {
            case "Single Elimination" -> new SingleElimination();
            case "Round Robin" -> new RoundRobin();
            case "Swiss" -> new Swiss();
            default -> throw new JsonParseException("Unknown tournament mode: " + mode);
        };
    }
}
