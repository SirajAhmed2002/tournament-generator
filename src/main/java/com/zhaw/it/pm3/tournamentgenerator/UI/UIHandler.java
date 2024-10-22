package com.zhaw.it.pm3.tournamentgenerator.UI;

import com.zhaw.it.pm3.tournamentgenerator.controller.StartPageController;
import javafx.application.Application;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

public class UIHandler extends Application {
    @FXML
    private Stage stage;

    public UIHandler() {
    }

    @Override
    public void start(Stage primaryStage) throws Exception {

        mainWindow(primaryStage);

    }

    private void mainWindow(Stage stage) {
        try{
            FXMLLoader loader = new FXMLLoader(getClass().getResource("startPage.fxml"));
            Pane rootNode = loader.load();

            StartPageController startController = loader.getController();

            Scene scene = new Scene(rootNode);
            stage.setScene(scene);
            stage.show();

        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    /*public void displayError(String message) {
        Platform.runLater(() -> {
            System.err.println("Error: " + message);
        });
    }

    public void displayMessage(String message) {
        Platform.runLater(() -> {
            System.out.println(message);
        });
    }

    public String chooseSaveGame(List<String> listSavedGames) {
        return "";
    }

    public Difficulty chooseDifficulty() {
        return chooseDifficultyPageController.getChosenDifficulty();
    }

    public void setGame(Game game) {

    }


    public Board updateBoard(Cell cell) {
        return null;
    }


    public void setHintBoard(Board hintBoard) {

    }

    public Mode chooseMode() {
        return null;
    }*/
}
