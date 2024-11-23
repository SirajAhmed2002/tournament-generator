package com.zhaw.it.pm3.tournamentgenerator.persons;


import com.zhaw.it.pm3.tournamentgenerator.persons.Person;
import com.zhaw.it.pm3.tournamentgenerator.persons.UserRights;

public class Administrator extends Person {

    public Administrator(String name) {
        super(name);
        userRights = UserRights.ADMIN;
    }

}