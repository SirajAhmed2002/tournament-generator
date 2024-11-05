package com.zhaw.it.pm3.tournamentgenerator;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;


public class Main extends Application {
    public static void main(String[] args) {
        launch(args);
    }


    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/com.zhaw.it.pm3.tournamentgenerator/menuUI.fxml"));
        Parent mainMenuUIParent = loader.load();
        Scene mainMenuUIScene = new Scene(mainMenuUIParent);

        // Get the current stage and set the new scene
        stage.setScene(mainMenuUIScene);
        stage.show();
    }
}