package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public abstract class BaseMainController {

    @FXML
    private TextArea errorTextArea;

    public BaseMainController(){
        errorTextArea = new TextArea();
    }

    public void updateErrorMessage(String errorMessage){
        errorTextArea.setText(errorMessage);
    }


    @FXML
    protected void openNextPage(String fxmlFilePath, ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFilePath));
            Pane pageRoot = loader.load();

            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.getScene().setRoot(pageRoot);
            stage.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected void openHelpPage(String fxmlFilePath, ActionEvent actionEvent) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fxmlFilePath));
            Pane helpPageRoot = loader.load();

            Scene helpPageScene = new Scene(helpPageRoot);

            Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();

            Stage helpPageStage = new Stage();
            helpPageStage.setScene(helpPageScene);


            helpPageStage.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    @FXML
    protected void closeCurrentPage(ActionEvent actionEvent) {
        Stage currentStage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
        currentStage.close();
    }

}
