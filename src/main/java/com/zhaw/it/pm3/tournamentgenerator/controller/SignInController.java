package com.zhaw.it.pm3.tournamentgenerator.controller;

import javafx.animation.PauseTransition;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.util.Duration;


public class SignInController extends BaseMainController {

    @FXML
    private TextField usernameTextField;

    @FXML
    private PasswordField userPasswordField;

    @FXML
    private TextField senderEmailTextField;

    @FXML
    private TextField AppPasswordField;

    @FXML
    private Label errorLabel;

    @FXML
    private Button cancelButton;

    public static boolean isLoginSuccessful = false;

    public static String currentAdminName;

    private MainMenuUIController mainMenuUIController;


    public void setSignInController(MainMenuUIController controller) {
        this.mainMenuUIController = controller;
    }



    @FXML
    private void confirmUser(ActionEvent event){
        String username = usernameTextField.getText();
        String password = userPasswordField.getText();
        String senderEmail = senderEmailTextField.getText();
        String AppPassword = AppPasswordField.getText();

        if ((username == null || username.isEmpty()) || (password == null || password.isEmpty())) {
            errorLabel.setText("Please enter a valid username and password");
            errorLabel.setVisible(true);
        } else if(senderEmail.isEmpty() && AppPassword.isEmpty()){ // if both fields are empty
            if (showConfirmationDialog()) {
                mainMenuUIController.enableLoadTournamentButton();
                cancelButton.setDisable(true);
                errorLabel.setStyle("-fx-text-fill: green");
                errorLabel.setText("Sign In successful");
                errorLabel.setVisible(true);

                currentAdminName = username;
                PauseTransition pause = new PauseTransition(Duration.seconds(3));
                pause.setOnFinished(e -> ((Stage) ((Node) event.getSource()).getScene().getWindow()).close());
                pause.play();
            }
        } else if (senderEmail.isEmpty() && !AppPassword.isEmpty()) {
            errorLabel.setText("Please enter a valid sender email");
            errorLabel.setVisible(true);
        } else if (!senderEmail.isEmpty() && AppPassword.isEmpty()) {
            errorLabel.setText("Please enter a valid App Password");
            errorLabel.setVisible(true);
        } else {
            if (showConfirmationDialog()) {
                mainMenuUIController.enableLoadTournamentButton();
                cancelButton.setDisable(true);
                errorLabel.setStyle("-fx-text-fill: green");
                errorLabel.setText("Sign In successful");
                errorLabel.setVisible(true);

                currentAdminName = username;
                //TODO: Implement the admin email and password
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
