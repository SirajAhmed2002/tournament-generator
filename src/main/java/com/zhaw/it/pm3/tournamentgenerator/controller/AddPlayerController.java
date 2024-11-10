package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.Persons.Player;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class AddPlayerController{

    @FXML
    private TextField playerName;

    @FXML
    private TextField playerAge;

    public void setPlayer(Player player) {
        playerName.setText(player.getName());
        playerAge.setText(String.valueOf(player.getAge()));
    }
}
