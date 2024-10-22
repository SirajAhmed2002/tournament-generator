package com.zhaw.it.pm3.tournamentgenerator.Services;

public class Database {
    public Database() {
    }

    public void saveScore(String name, int score) {
        System.out.println("Saving score to database: " + name + " " + score);
    }
}
