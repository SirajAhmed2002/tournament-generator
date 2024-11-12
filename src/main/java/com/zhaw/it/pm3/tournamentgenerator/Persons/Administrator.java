package com.zhaw.it.pm3.tournamentgenerator.Persons;



public class Administrator extends Person{

    public Administrator(String name) {
        super(name);
        userRights = UserRights.ADMIN;
    }

}