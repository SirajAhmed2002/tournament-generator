package com.zhaw.it.pm3.tournamentgenerator.persons;


public class Administrator extends Person {
    private String SenderEmail;
    private String SenderPassword;

    public Administrator(String name) {
        super(name);
        userRights = UserRights.ADMIN;
    }

    public Administrator(String name, String SenderEmail, String SenderPassword) {
        super(name);
        this.SenderEmail = SenderEmail;
        this.SenderPassword = SenderPassword;
        userRights = UserRights.ADMIN;
    }

}