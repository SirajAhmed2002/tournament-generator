package com.zhaw.it.pm3.tournamentgenerator.Domain;

public class TournamentNode {
    private String name;
    private Match match;
    private TournamentNode previousNode1, previousNode2;
    private TournamentNode nextNode1, nextNode2;

    public TournamentNode(String name, Match match) {
        this.name = name;
        this.match = match;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Match getMatch() {
        return match;
    }

    public void setMatch(Match match) {
        this.match = match;
    }

    public TournamentNode getPreviousNode1() {
        return previousNode1;
    }

    public void setPreviousNode1(TournamentNode previousNode1) {
        this.previousNode1 = previousNode1;
    }

    public TournamentNode getPreviousNode2() {
        return previousNode2;
    }

    public void setPreviousNode2(TournamentNode previousNode2) {
        this.previousNode2 = previousNode2;
    }

    public TournamentNode getNextNode1() {
        return nextNode1;
    }

    public void setNextNode1(TournamentNode nextNode1) {
        this.nextNode1 = nextNode1;
    }

    public TournamentNode getNextNode2() {
        return nextNode2;
    }

    public void setNextNode2(TournamentNode nextNode2) {
        this.nextNode2 = nextNode2;
    }


}
