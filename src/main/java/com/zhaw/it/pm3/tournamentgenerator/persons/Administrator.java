package com.zhaw.it.pm3.tournamentgenerator.persons;
import com.zhaw.it.pm3.tournamentgenerator.persons.Person;
import com.zhaw.it.pm3.tournamentgenerator.persons.UserRights;


public class Administrator extends Person {
    private String SenderEmail;
    private String SenderPassword;


    private String password;

    public Administrator(String name){
        super(name);
        userRights = UserRights.ADMIN;
    }

    public Administrator(String name, String SenderEmail, String SenderPassword) {
        super(name);
        this.SenderEmail = SenderEmail;
        this.SenderPassword = SenderPassword;
        userRights = UserRights.ADMIN;
    }

    public String getPassword(){
        return password;
    }

    public void setPassword(String password){
        this.password = password;
    }

}