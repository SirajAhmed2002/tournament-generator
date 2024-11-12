package com.zhaw.it.pm3.tournamentgenerator.persons;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class Team {

    private int points;
    private String name;
    private ObservableList<Player> players;

    public Team(String name) {
        this.name = name;
        this.players = FXCollections.observableArrayList();
    }

    public String getName() {
        return name;
    }

    public ObservableList<Player> getPlayers() {
        return players;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPlayers(ObservableList<Player> players) {
        this.players = players;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }

    public void removePlayer(Player player) {
        players.remove(player);
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void addPoints(int points) {
        this.points += points;
    }

    public int getTeamSize() {
        return players.size();
    }

    public String getTeamCapacity() {
        return players.size() + "/5";
    }

    public String toString() {
        return "Team{" +
                "name='" + name + '\'' +
                ", points=" + points +
                ", players=" + players +
                '}';
    }
}
