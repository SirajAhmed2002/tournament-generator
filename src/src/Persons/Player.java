package Persons;

import Persons.Person;

public class Player extends Person implements Participant {

    private int points;

    public Player(String name) {
        super(name);
        this.points = 0;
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
