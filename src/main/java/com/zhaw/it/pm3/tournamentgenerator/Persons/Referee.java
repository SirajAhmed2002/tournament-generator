package com.zhaw.it.pm3.tournamentgenerator.Persons;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Match;

public class Referee extends Person {


    public Referee(String name) {
        super(name);
    }

    public void observeMatch(Match match) {
        match.setReferee(this);
    }

}
