package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;

public class LoadTournamentController {

    @FXML
    private TableColumn<?, ?> columnID;

    @FXML
    private TableColumn<?, ?> columnMode;

    @FXML
    private TableColumn<?, ?> columnName;

    @FXML
    private Button loadJSONFileButton;

    @FXML
    private Button returnButton;

    @FXML
    private Button searchFileButton;

    @FXML
    private TableView<?> tableViewTournament;

    @FXML
    private TextField textfieldFile;

    @FXML
    void loadJSONFile(ActionEvent event) {

    }

    @FXML
    void returnToMenu(ActionEvent event) {

    }

    @FXML
    void searchFile(ActionEvent event) {

    }

}
