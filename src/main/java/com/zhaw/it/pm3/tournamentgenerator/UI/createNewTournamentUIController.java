package com.zhaw.it.pm3.tournamentgenerator.UI;

import com.zhaw.it.pm3.tournamentgenerator.Domain.Tournament;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import java.awt.event.ActionEvent;

public class createNewTournamentUIController {
    
    @FXML
    public ComboBox tournamentTypeComboBox;
    public TextField teamCountTextField;
    public Button addPlayerButton;
    @FXML
    private ComboBox gameComboBox;
    
    
    Tournament tournament = new Tournament();
    
}