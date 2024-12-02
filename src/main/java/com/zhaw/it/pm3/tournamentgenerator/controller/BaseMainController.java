package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.ButtonType;
import javafx.scene.control.TextArea;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Optional;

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
    protected static void openNextPage(FXMLLoader loader, ActionEvent actionEvent, Pane pageRoot) {
            Stage stage = (Stage) ((Node) actionEvent.getSource()).getScene().getWindow();
            stage.getScene().setRoot(pageRoot);
            stage.setHeight(pageRoot.getPrefHeight());
            stage.setWidth(pageRoot.getPrefWidth());
            stage.show();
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

    boolean showConfirmationDialog() {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION);
        alert.setTitle("Confirmation");
        alert.setHeaderText(null);
        alert.setContentText("Are you sure?");

        Optional<ButtonType> result = alert.showAndWait();
        return result.isPresent() && result.get() == ButtonType.OK;
    }

    protected void showErrorDialog(String header, String content){
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(header);
        alert.setContentText(content);
        alert.showAndWait();
    }

}
