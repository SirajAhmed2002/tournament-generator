package com.zhaw.it.pm3.tournamentgenerator.controller;

import com.zhaw.it.pm3.tournamentgenerator.persons.Team;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

public class EditTeamNameController {
    @FXML
    private TextField teamNameField;

    private Team team;

    public void setTeam(Team team) {
        this.team = team;
        teamNameField.setText(team.getName());
    }

    @FXML
    private void saveTeamName() {
        String newName = teamNameField.getText();
        if (newName != null && !newName.isEmpty()) {
            team.setName(newName);
            ((Stage) teamNameField.getScene().getWindow()).close();
        } else {
            // Show alert if needed
        }
    }

    @FXML
    private void cancel() {
        ((Stage) teamNameField.getScene().getWindow()).close();
    }
}
