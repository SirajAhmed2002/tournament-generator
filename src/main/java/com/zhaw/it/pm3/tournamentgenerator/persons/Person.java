package com.zhaw.it.pm3.tournamentgenerator.persons;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public abstract class Person {
    private String name;
    private Long Id;

    protected UserRights userRights;
    private ObservableList<Player> players;


    public Person(String name) {
        this.name = name;
        this.players = FXCollections.observableArrayList();
        this.Id = System.currentTimeMillis();
    }


    public UserRights getUserRights() {
        return userRights;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Long getId() {
        return this.Id;
    }

    public void setId(Long id) {
        this.Id = id;
    }

    public String toString() {
        return name;
    }

    public ObservableList<Player> getPlayers() {
        return players;
    }
}

