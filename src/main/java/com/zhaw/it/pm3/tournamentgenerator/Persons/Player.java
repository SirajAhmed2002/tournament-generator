package main.java.com.zhaw.it.pm3.tournamentgenerator.Persons;

public class Player implements com.zhaw.it.pm3.tournamentgenerator.Persons.Participant {
    private String name;
    private int points;

    public Player(String name) {
        this.name = name;
        this.points = 0; // Default points
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getPoints() {
        return points;
    }

    public void setPoints(int points) {
        this.points = points;
    }
}