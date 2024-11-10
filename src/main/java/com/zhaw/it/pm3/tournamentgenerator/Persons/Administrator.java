package com.zhaw.it.pm3.tournamentgenerator.Persons;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;


public class Administrator extends Person{

    public Administrator(String name) {
        super(name);
        userRights = UserRights.ADMIN;
    }

}