package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;

import java.util.Optional;


public class SignInController extends BaseMainController {

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField userPasswordField;

    @FXML
    private Label errorLabel;

    @FXML
    private Button cancelButton;

    public boolean isLoginSuccessful = false;

    private MainMenuUIController mainMenuUIController;


    public void setSignInController(MainMenuUIController controller) {
        this.mainMenuUIController = controller;
    }



    @FXML
    private void confirmUser(ActionEvent event){
        String username = usernameTextField.getText();
        String password = userPasswordField.getText();

        if ((username == null || username.isEmpty()) || (password == null || password.isEmpty())) {
            errorLabel.setText("Please enter a valid username and password");
            errorLabel.setVisible(true);
        } else {
            if (showConfirmationDialog()) {
                mainMenuUIController.enableTournamentConfigButton();
                cancelButton.setDisable(true);
                errorLabel.setStyle("-fx-text-fill: green");
                errorLabel.setText("Sign In successful");
                errorLabel.setVisible(true);

                PauseTransition pause = new PauseTransition(Duration.seconds(3));
                pause.setOnFinished(e -> ((Stage) ((Node) event.getSource()).getScene().getWindow()).close());
                pause.play();
            }
        }
    }

    @FXML
    private void backToMainMenu(ActionEvent event) {
        ((Stage) ((Node) event.getSource()).getScene().getWindow()).close();
    }
}
