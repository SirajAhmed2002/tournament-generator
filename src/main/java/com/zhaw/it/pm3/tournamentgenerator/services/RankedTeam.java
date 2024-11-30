package com.zhaw.it.pm3.tournamentgenerator.services;

public class RankedTeam {
    private int rank;
    private String teamName;
    private int points;

    public RankedTeam(int rank, String teamName, int points) {
        this.rank = rank;
        this.teamName = teamName;
        this.points = points;
    }

    public int getRank() {
        return rank;
    }

    public String getTeamName() {
        return teamName;
    }

    public int getPoints() {
        return points;
    }
}
