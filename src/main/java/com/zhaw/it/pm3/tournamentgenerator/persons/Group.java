package com.zhaw.it.pm3.tournamentgenerator.persons;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Group {
    private String name;
    private ObservableList<Player> players;

    public Group(String name) {
        this.name = name;
        this.players = FXCollections.observableArrayList();
    }

    public String getName() {
        return name;
    }

    public ObservableList<Player> getPlayers() {
        return players;
    }
}
