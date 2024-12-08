package com.zhaw.it.pm3.tournamentgenerator.persons;

import com.zhaw.it.pm3.tournamentgenerator.persons.Person;
import com.zhaw.it.pm3.tournamentgenerator.persons.UserRights;


public class Administrator extends Person {
    private String SenderEmail;
    private String SenderPassword;


    private String password;

    public Administrator(String name) {
        super(name);
        userRights = UserRights.ADMIN;
    }

    public String getSenderEmail() {
        return SenderEmail;
    }

    public void setSenderEmail(String SenderEmail) {
        this.SenderEmail = SenderEmail;
    }

    public String getSenderPassword() {
        return SenderPassword;
    }

    public void setSenderPassword(String SenderPassword) {
        this.SenderPassword = SenderPassword;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

}