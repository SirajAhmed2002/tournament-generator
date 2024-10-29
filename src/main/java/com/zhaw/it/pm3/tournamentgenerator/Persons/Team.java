package com.zhaw.it.pm3.tournamentgenerator.Persons;

import main.java.com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
import java.util.ArrayList;

public class Team implements Participant {

    private String name;

    private int points;

    private ArrayList<Player> players;

    public Team(String name, ArrayList<Player> players) {
        this.name = name;
        this.players = players;
        this.points = 0;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPlayers(ArrayList<Player> players) {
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

    public String toString() {
        return "Team{" +
                "name='" + name + '\'' +
                ", points=" + points +
                ", players=" + players +
                '}';
    }

}
