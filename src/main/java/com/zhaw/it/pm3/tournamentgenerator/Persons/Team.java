package com.zhaw.it.pm3.tournamentgenerator.Persons;

import java.util.ArrayList;

public class Team {

    private String name;

    private int points;

    private ArrayList<Player> players = new ArrayList<>();

    public Team(String name) {
        this.name = name;
        this.points = 0;
    }

    public String getName() {
        return name;
    }

    public ArrayList<Player> getTeamMembers() {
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

    public int getTeamSize() {
        return players.size();
    }

    public Player getTeamMember(Player player) {
        return players.stream().filter(tempPlayer -> tempPlayer.getName().equals(player.getName())).findFirst().orElse(null);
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
