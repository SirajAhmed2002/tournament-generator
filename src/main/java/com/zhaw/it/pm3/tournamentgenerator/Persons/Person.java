package com.zhaw.it.pm3.tournamentgenerator.Persons;

public abstract class Person {
    protected String name;
    protected Long Id;

    protected UserRights userRights;

    public Person(String name) {
        this.name = name;
        this.Id = System.currentTimeMillis();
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

    public Long getId() {
        return this.Id;
    }

    public void setId(Long id) {
        this.Id = id;
    }

    public String toString() {
        return name;
    }
}

