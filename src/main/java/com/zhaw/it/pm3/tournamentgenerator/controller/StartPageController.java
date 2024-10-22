package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.application.Platform;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Controller for the start page
 */

public class StartPageController extends BaseMainController {


    /**
     * Opens the solve page and closes the current page
     * @param actionEvent the clicking of the button that triggers the method
     */

    public void openSolvePage(ActionEvent actionEvent) {
        openNextPage("/ch/zhaw/it/pm2/sudoku/solvePage.fxml", actionEvent);
        closeCurrentPage(actionEvent);
    }

    public void openNewGamePage(ActionEvent actionEvent) {
        openNextPage("/ch/zhaw/it/pm2/sudoku/sudokuPage.fxml", actionEvent);
    }

    /**
     * Opens the choose difficulty page and closes the current page
     * @param actionEvent the clicking of the button that triggers the method
     */

    public void openChooseDifficultyPage(ActionEvent actionEvent) {
        openNextPage("/ch/zhaw/it/pm2/sudoku/chooseDifficultyPage.fxml", actionEvent);
        closeCurrentPage(actionEvent);
    }

    /**
     * Opens the help page for the start page
     * @param actionEvent the clicking of the button that triggers the method
     */

    public void openHelpStartPage(ActionEvent actionEvent) {
        openHelpPage("/ch/zhaw/it/pm2/sudoku/startHelpPage.fxml", actionEvent);
    }

    /**
     * Closes the application
     * @param actionEvent the clicking of the button that triggers the method
     */

    public void closeApp(ActionEvent actionEvent) {
        Platform.exit();
        System.exit(0);
    }

}
