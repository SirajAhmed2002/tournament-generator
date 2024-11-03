package com.zhaw.it.pm3.tournamentgenerator.Persons;

public class Player implements Participant{

    private int points;
    private String name;
    private String id;
    private final UserRights userRights = UserRights.READ;

    public Player(String name, String id){
        this.name = name;
        this.id = id;
        this.points = 0;
    }


    @Override
    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public UserRights getUserRights(){
        return userRights;
    }

    public int getPoints(){
        return points;
    }

    public String getId(){
        return id;
    }

    public void setPoints(int points){
        this.points = points;
    }

    public void addPoint(int points){
        this.points += points;
    }
}