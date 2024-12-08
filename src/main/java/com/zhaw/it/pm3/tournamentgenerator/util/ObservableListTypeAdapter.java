package com.zhaw.it.pm3.tournamentgenerator.util;

import com.google.gson.TypeAdapter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.zhaw.it.pm3.tournamentgenerator.persons.Player;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.io.IOException;
import java.util.List;

public class ObservableListTypeAdapter extends TypeAdapter<ObservableList<Player>> {
    private final Gson gson = new Gson();
    private final TypeToken<List<Player>> listTypeToken = new TypeToken<List<Player>>() {};

    @Override
    public void write(JsonWriter out, ObservableList<Player> value) throws IOException {
        if (value == null) {
            out.nullValue();
            return;
        }
        // Convert ObservableList to a normal List for serialization
        List<Player> list = List.copyOf(value);
        gson.toJson(list, listTypeToken.getType(), out);
    }

    @Override
    public ObservableList<Player> read(JsonReader in) throws IOException {
        // Deserialize JSON array into a regular List first
        List<Player> list = gson.fromJson(in, listTypeToken.getType());
        // Convert to ObservableList
        return FXCollections.observableArrayList(list);
    }
}

