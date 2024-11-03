package com.zhaw.it.pm3.tournamentgenerator.Persons;

public class Person {
    private String name;

    private final UserRights userRights = UserRights.READ;

    public Person(String name) {
        this.name = name;
    }

    public UserRights getUserRights() {
        return userRights;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String toString() {
        return name;
    }
}

