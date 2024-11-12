package com.zhaw.it.pm3.tournamentgenerator.Persons;

public class Player extends Person{

    private int pointsScored;
    private int age;

    public Player(String name){
        super(name);
        this.pointsScored = 0;
        userRights = UserRights.READ;
    }

    public int getPointsScored(){
        return pointsScored;
    }

    public void setAge(int age){
        this.age = age;
    }

    public int getAge(){
        return age;
    }

    public void setPointsScored(int pointsScored){
        this.pointsScored = pointsScored;
    }

    public void addPoint(int points){
        this.pointsScored += points;
    }
}