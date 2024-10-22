package com.zhaw.it.pm3.tournamentgenerator.Persons;

public class Player implements Participant {

    private int points;
    private String name;

    public Player(String name) {
        this.name = name;
        this.points = 0;
    }


    @Override
    public String getName() {
        return name;
    }

    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }

    public void addPoint(int points){
        this.points += points;
    }
}