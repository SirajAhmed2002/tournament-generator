package com.zhaw.it.pm3.tournamentgenerator.Persons;

public class Player extends Person{

    private int points;
    private int age;
    private final UserRights userRights = UserRights.READ;

    public Player(String name){
        super(name);
        this.points = 0;
    }

    public UserRights getUserRights(){
        return userRights;
    }

    public int getPoints(){
        return points;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public void setPoints(int points){
        this.points = points;
    }

    public void addPoint(int points){
        this.points += points;
    }
}